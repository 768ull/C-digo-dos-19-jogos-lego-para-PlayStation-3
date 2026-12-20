#!/usr/bin/env python3
"""Package exact, game-specific LEGO character icons into the Android APK.

Only named portraits from an asset pack belonging to the same LEGO game are
matched. No fuzzy cross-game lookup or generic character fallback is allowed.
"""
from __future__ import annotations

import argparse
import hashlib
import json
import re
import unicodedata
import urllib.error
import urllib.request
import zipfile
from collections import defaultdict
from io import BytesIO
from pathlib import Path

from PIL import Image, ImageOps

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "app" / "src" / "main" / "assets"
MANIFEST_PATH = ASSETS / "character_art_manifest.json"
MAPPING_VERSION = 1

PACKS = {
    "batman1": {
        "url": "https://www.spriters-resource.com/media/assets/483/502729.zip?updated=1765723891",
        "page": "https://www.spriters-resource.com/pc_computer/legobatman/asset/502729/",
        "title": "LEGO Batman: The Videogame",
    },
    "batman2": {
        "url": "https://www.spriters-resource.com/media/assets/470/488728.zip?updated=1760914839",
        "page": "https://www.spriters-resource.com/pc_computer/legobatman2dcsuperheroes/asset/488728/",
        "title": "LEGO Batman 2: DC Super Heroes",
    },
    "avengers": {
        "url": "https://www.spriters-resource.com/media/assets/483/502972.zip?updated=1765818943",
        "page": "https://www.spriters-resource.com/pc_computer/legomarvelsavengers/asset/502972/",
        "title": "LEGO Marvel's Avengers",
    },
}

GAME_PACK = {
    "lego-batman-1": "batman1",
    "x360-lego-batman-1": "batman1",
    "lego-batman-2": "batman2",
    "x360-lego-batman-2": "batman2",
    "lego-avengers": "avengers",
    "x360-lego-avengers": "avengers",
}

# Explicit aliases for names whose display name differs from the asset filename.
# Each alias remains scoped to one exact game's asset archive.
ALIASES = {
    "batman1": {
        "freezegirl": ["freezeeskimogirl"],
        "jokergoon": ["jgoon"],
        "penguingoon": ["pgoon"],
        "militarypoliceman": ["militarypolice"],
        "thejokertropical": ["jokerhawaiian"],
        "yeti": ["freezeyeti"],
    },
    "batman2": {
        "clowngoon": ["jokergoonclown"],
        "mimegoon": ["jokergoonmime"],
    },
    "avengers": {
        "ironmanmark33silvercenturion": ["ironmanmarkcenturion"],
        "amadeus": ["amadeuscho"],
    },
}

DATABASES = ("games_data.json", "games_data_xbox360.json")


def normalise(value: str) -> str:
    value = unicodedata.normalize("NFKD", value)
    value = "".join(ch for ch in value if not unicodedata.combining(ch))
    return re.sub(r"[^a-z0-9]+", "", value.lower())


def source_file_key(member: str) -> tuple[str, int]:
    """Return an exact icon key and variant priority from a named PNG file."""
    stem = Path(member).stem
    priority = 99
    texture = re.search(r"_pc_texture_(\d+)$", stem, flags=re.IGNORECASE)
    if texture:
        priority = int(texture.group(1))
        stem = stem[:texture.start()]
    else:
        for suffix in ("_DX11", "_NXG"):
            if stem.upper().endswith(suffix):
                stem = stem[:-len(suffix)]
                priority = 0
                break
    if stem.upper().startswith("ICON_"):
        stem = stem[5:]
    return normalise(stem), priority


def download_pack(pack_id: str, source: dict) -> zipfile.ZipFile:
    request = urllib.request.Request(
        source["url"],
        headers={
            "User-Agent": "Mozilla/5.0 (compatible; LEGO-Games-Cheat-Codes/1.6.3)",
            "Referer": source["page"],
            "Accept": "application/zip,application/octet-stream,*/*",
        },
    )
    last_error = None
    for attempt in range(1, 4):
        try:
            with urllib.request.urlopen(request, timeout=60) as response:
                payload = response.read()
            if len(payload) < 1024 or not zipfile.is_zipfile(BytesIO(payload)):
                raise ValueError(
                    f"{pack_id}: source did not return a valid ZIP archive "
                    f"({len(payload)} bytes)"
                )
            print(f"Downloaded {pack_id}: {len(payload):,} bytes")
            return zipfile.ZipFile(BytesIO(payload))
        except urllib.error.HTTPError as error:
            last_error = error
            print(f"Download attempt {attempt}/3 failed for {pack_id}: HTTP {error.code}")
            # The source explicitly denied this request. Repeating it will not
            # bypass the site's access policy, so stop and let --allow-unavailable
            # record the missing pack without making the app build fail.
            if error.code in (401, 403, 404):
                break
        except Exception as error:  # retry temporary CDN/network errors
            last_error = error
            print(f"Download attempt {attempt}/3 failed for {pack_id}: {error}")
    raise SystemExit(f"Could not download verified {pack_id} character pack: {last_error}")


def existing_manifest_is_complete() -> bool:
    if not MANIFEST_PATH.is_file():
        return False
    try:
        manifest = json.loads(MANIFEST_PATH.read_text(encoding="utf-8"))
        if manifest.get("mappingVersion") != MAPPING_VERSION or not manifest.get("complete", False):
            return False
        for figure in manifest.get("figures", []):
            if not (ASSETS / figure["asset"]).is_file():
                return False
        return True
    except Exception:
        return False


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument(
        "--allow-unavailable",
        action="store_true",
        help="Keep the app buildable when a public artwork source is inaccessible; never substitute other images.",
    )
    args = parser.parse_args()

    ASSETS.mkdir(parents=True, exist_ok=True)
    if existing_manifest_is_complete():
        manifest = json.loads(MANIFEST_PATH.read_text(encoding="utf-8"))
        print(
            "Verified previously bundled original character figures: "
            f"{len(manifest.get('figures', []))}; no network download needed."
        )
        return

    databases = {
        name: json.loads((ASSETS / name).read_text(encoding="utf-8"))
        for name in DATABASES
    }

    # Download each game's own icon archive once. It is never used as a
    # fallback for a different game, even when a character name is identical.
    extracted: dict[str, dict[str, list[tuple[int, str, bytes]]]] = {}
    source_records = {}
    blocked_packs = {}
    for pack_id, source in PACKS.items():
        by_key: dict[str, list[tuple[int, str, bytes]]] = defaultdict(list)
        try:
            with download_pack(pack_id, source) as archive:
                for member in archive.namelist():
                    if member.endswith("/") or Path(member).suffix.lower() != ".png":
                        continue
                    key, priority = source_file_key(member)
                    if not key:
                        continue
                    payload = archive.read(member)
                    by_key[key].append((priority, member, payload))
        except SystemExit as error:
            if not args.allow_unavailable:
                raise
            blocked_packs[pack_id] = str(error)
            extracted[pack_id] = by_key
            source_records[pack_id] = {
                "title": source["title"],
                "page": source["page"],
                "archiveUrl": source["url"].split("?")[0],
                "status": "unavailable",
                "error": str(error),
            }
            print(
                f"WARNING: {pack_id} artwork unavailable. No substitute images "
                f"will be used. Reason: {error}"
            )
            continue
        for variants in by_key.values():
            variants.sort(key=lambda row: (row[0], row[1].lower()))
        extracted[pack_id] = by_key
        source_records[pack_id] = {
            "title": source["title"],
            "page": source["page"],
            "archiveUrl": source["url"].split("?")[0],
            "status": "downloaded",
        }
        print(f"{pack_id}: indexed {sum(len(v) for v in by_key.values())} named PNG files")

    figures = []
    totals: dict[str, dict[str, int]] = defaultdict(lambda: {"listed": 0, "matched": 0})
    for database_name, database in databases.items():
        changed = False
        for game in database["games"]:
            pack_id = GAME_PACK.get(game["id"])
            for item in game["items"]:
                if item[0] != "personagens":
                    continue
                totals[game["id"]]["listed"] += 1
                # The fifth field is a path relative to Android's assets folder.
                # Reset it before resolving so stale mappings cannot survive edits.
                if len(item) > 4:
                    item[:] = item[:4]
                    changed = True
                if not pack_id:
                    continue

                character_name = item[1]
                name_key = normalise(character_name)
                alias_keys = ALIASES.get(pack_id, {}).get(name_key, [])
                candidates = alias_keys or [name_key]
                selected = None
                for candidate in candidates:
                    matches = extracted[pack_id].get(candidate, [])
                    if matches:
                        selected = matches[0]
                        break
                if selected is None:
                    continue

                _, archive_member, raw_image = selected
                safe_slug = normalise(character_name) or "character"
                suffix = hashlib.sha1(
                    f"{pack_id}::{name_key}".encode("utf-8")
                ).hexdigest()[:8]
                relative = f"characters/{pack_id}/{safe_slug}_{suffix}.webp"
                destination = ASSETS / relative
                destination.parent.mkdir(parents=True, exist_ok=True)

                if not destination.is_file():
                    try:
                        with Image.open(BytesIO(raw_image)) as source_image:
                            source_image.load()
                            image = ImageOps.exif_transpose(source_image).convert("RGBA")
                        if image.width < 16 or image.height < 16:
                            raise ValueError(f"icon too small: {image.size}")
                        image.thumbnail((512, 512), Image.Resampling.LANCZOS)
                        image.save(destination, format="WEBP", quality=94, method=6)
                        with Image.open(destination) as check:
                            check.verify()
                        with Image.open(destination) as check:
                            if check.format != "WEBP" or check.width < 16 or check.height < 16:
                                raise ValueError(f"invalid WEBP output: {check.format} {check.size}")
                    except Exception as error:
                        raise SystemExit(f"Could not package {game['title']} / {character_name}: {error}")

                item.append(relative)
                changed = True
                totals[game["id"]]["matched"] += 1
                figures.append({
                    "gameId": game["id"],
                    "gameTitle": game["title"],
                    "character": character_name,
                    "asset": relative,
                    "sourceGame": PACKS[pack_id]["title"],
                    "sourcePage": PACKS[pack_id]["page"],
                    "archiveMember": archive_member,
                })

        if changed:
            (ASSETS / database_name).write_text(
                json.dumps(database, ensure_ascii=False, indent=2) + "\n",
                encoding="utf-8",
            )

    listed_total = sum(entry["listed"] for entry in totals.values())
    matched_total = sum(entry["matched"] for entry in totals.values())
    complete = not blocked_packs and listed_total > 0 and matched_total == listed_total

    manifest = {
        "mappingVersion": MAPPING_VERSION,
        "complete": complete,
        "status": "complete" if complete else "incomplete",
        "blockedPacks": blocked_packs,
        "listedCharacterEntries": listed_total,
        "matchedCharacterEntries": matched_total,
        "policy": "Exact game-scoped filename match only; no cross-game or generic fallback.",
        "sources": source_records,
        "figures": figures,
        "coverage": dict(totals),
    }
    MANIFEST_PATH.write_text(
        json.dumps(manifest, ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8",
    )

    for game_id, result in sorted(totals.items()):
        print(f"{game_id}: {result['matched']}/{result['listed']} exact original portraits")
    print(f"Packaged {len(figures)} game-specific portraits into {ASSETS / 'characters'}")
    if complete:
        print("COMPLETE: every character entry in both catalogs has a confirmed, exact-game portrait.")
    else:
        print(
            f"INCOMPLETE: {matched_total}/{listed_total} character entries have exact-game portraits. "
            "The Android preview remains available, but entries without source art show the explicit empty state."
        )


if __name__ == "__main__":
    main()
