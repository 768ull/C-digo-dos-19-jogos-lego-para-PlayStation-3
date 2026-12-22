package com.legops3.codigos

// Hamburger drawer filter activates only after a separate, deliberate tap.

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import android.view.ViewTreeObserver
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import coil3.compose.AsyncImage
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.ViewCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

private data class AppInfoRelease(
    val version: String,
    val date: String,
    val title: String,
    val changes: List<String>,
    val replaced: List<String>,
    val notes: List<String>
)

private fun appInfoStringList(json: JSONObject, key: String): List<String> {
    val array = json.optJSONArray(key) ?: return emptyList()
    return buildList {
        for (index in 0 until array.length()) {
            val value = array.optString(index).trim()
            if (value.isNotEmpty()) add(value)
        }
    }
}

private fun loadAppInfoReleases(context: Context): List<AppInfoRelease> = runCatching {
    val root = context.assets.open("app_info_changelog.json")
        .bufferedReader(Charsets.UTF_8)
        .use { JSONObject(it.readText()) }
    val releases = root.optJSONArray("releases") ?: return@runCatching emptyList()

    buildList {
        for (index in 0 until releases.length()) {
            val release = releases.optJSONObject(index) ?: continue
            add(
                AppInfoRelease(
                    version = release.optString("version", "—"),
                    date = release.optString("date", ""),
                    title = release.optString("title", ""),
                    changes = appInfoStringList(release, "changes"),
                    replaced = appInfoStringList(release, "replaced"),
                    notes = appInfoStringList(release, "notes")
                )
            )
        }
    }
}.getOrElse { emptyList() }

data class CategoryInfo(
    val id: String,
    val label: String,
    val emoji: String
)

private val DIGITABLE_CODE_REGEX = Regex("^[A-Z0-9]{4,10}$", RegexOption.IGNORE_CASE)

data class CodeItem(
    val category: String,
    val name: String,
    val code: String,
    val description: String,
    val characterAsset: String = ""
) {
    // Prepared once when the offline database is parsed.
    val isInformationOnly: Boolean = category == "informacoes"
    // Community-submitted entries without independent confirmation remain visible,
    // but never enter counters, code actions or the random challenge pool.
    val isUnverifiedEntry: Boolean = category == "pendentes_confirmacao"
    val isButtonSequence: Boolean = category == "combinacoes" || category.startsWith("bionicle_")
    val isDigitavel: Boolean = !isInformationOnly && !isUnverifiedEntry &&
        (DIGITABLE_CODE_REGEX.matches(code.trim()) || isButtonSequence)
    // Only real passwords and button sequences can be copied or saved.
    // Progression/Power Brick unlockables remain visible but are not treated as codes.
    val hasCodeActions: Boolean = isDigitavel
    val normalizedSearchText: String = "$name $code $description".lowercase()
}


private fun normalizeRandomCodeAnswer(value: String): String =
    value.lowercase().filter(Char::isLetterOrDigit)

private fun makeRandomCodeHint(item: CodeItem): String {
    var hint = item.description.trim()
    val candidates = buildList {
        add(item.name)
        add(item.name.substringBefore("(").trim())
        add(item.name.substringAfter("(", "").substringBefore(")").trim())
        addAll(item.name.split(Regex("[^\\p{L}\\p{N}]+")))
    }.filter { it.length >= 4 }.distinct().sortedByDescending(String::length)

    candidates.forEach { token ->
        hint = Regex(Regex.escape(token), RegexOption.IGNORE_CASE).replace(hint, "____")
    }

    hint = hint.replace(Regex("\\s+"), " ").trim()
    val sentenceEnd = listOf(hint.indexOf('.'), hint.indexOf('\n'))
        .filter { it >= 0 }
        .minOrNull()
    if (sentenceEnd != null) hint = hint.substring(0, sentenceEnd).trim()

    return hint.take(118).trim().ifBlank {
        "Este código libera algo especial neste jogo."
    }
}

data class RegionalRelease(
    val region: String,
    val date: String,
    val edition: String = "",
    val sourceName: String = "",
    val sourceUrl: String = ""
)

data class LegoGame(
    val id: String,
    val title: String,
    val year: Int,
    val cover: String,
    val coverFallback: String,
    val coverAsset: String,
    val howTo: String,
    val note: String,
    val releaseDate: String,
    val releaseRegion: String,
    val regionalDates: List<RegionalRelease>,
    val releaseSourceName: String,
    val releaseSourceUrl: String,
    val releaseNote: String,
    val items: List<CodeItem>
) {
    val normalizedTitle: String = title.lowercase()
}

private fun formatReleaseDate(isoDate: String): String {
    val parts = isoDate.split("-")
    return if (parts.size == 3) "${parts[2]}/${parts[1]}/${parts[0]}" else isoDate
}

private data class GameGuideEntry(
    val id: String,
    val title: String,
    val codeLocation: String,
    val codeLength: String,
    val codeNote: String,
    val codeSource: String,
    val brickName: String,
    val brickType: String,
    val brickLocation: String,
    val brickSource: String
)

private val GAME_GUIDE_ENTRIES = listOf(
    GameGuideEntry(
        "lsw-tcs", "LEGO Star Wars: The Complete Saga",
        "Mos Eisley Cantina: vá até o balcão do bar e escolha Enter Code. Não é um campo no menu de pausa.",
        "6 caracteres",
        "Personagens liberados por código ainda precisam ser comprados com Studs no balcão. Extras comprados/obtidos são ativados no menu Extras da pausa.",
        "https://cheatarcade.com/lego-star-wars-the-complete-saga-cheats",
        "Red Power Bricks", "Fases",
        "Há um Red Power Brick escondido em cada fase da campanha. Encontre-o durante a fase e depois compre/ative o extra no bar da Cantina.",
        "https://cdn.akamai.steamstatic.com/steam/apps/32440/manuals/EN.pdf"
    ),
    GameGuideEntry(
        "lego-indy-1", "LEGO Indiana Jones: The Original Adventures",
        "Barnett College: entre no corredor principal e abra a porta do meio à esquerda para a Classroom. Fique sobre o círculo verde diante do quadro-negro e interaja com o quadro.",
        "6 caracteres",
        "O quadro-negro da sala de aula é o ponto de entrada; não procure a opção no menu de pausa.",
        "https://strategywiki.org/wiki/LEGO_Indiana_Jones:_The_Original_Adventures/Cheat_codes",
        "Parcelas (equivalente aos Red Bricks)", "Fases + entrega no hub",
        "Há uma parcela escondida em cada um dos 18 níveis das três trilogias. Pegue-a e coloque-a na caixa de correio correspondente da própria fase. Depois volte ao Mail Room de Barnett College para pagar e ativar o extra.",
        "https://brickraiders.net/LegoIndy1/extras.html"
    ),
    GameGuideEntry(
        "lego-batman-1", "LEGO Batman: The Videogame",
        "Heróis: use o computador da Batcaverna e escolha Enter Code. Vilões: use o computador hackeado do Arkham Asylum. Os dois computadores aceitam os mesmos códigos.",
        "6 caracteres",
        "Neste jogo a digitação é feita nos computadores dos hubs; não existe Enter Code no menu de pausa.",
        "https://cheatarcade.com/lego-batman-the-videogame-cheats",
        "Red Power Bricks", "Fases",
        "Há um Power Brick escondido em cada fase. Nas fases dos heróis, alguns liberam melhorias de traje; nas fases dos vilões, liberam extras. Procure durante a fase e use os extras no hub.",
        "https://www.videogamesblogger.com/2012/11/17/lego-lord-of-the-rings-red-bricks-locations-guide.htm"
    ),
    GameGuideEntry(
        "lego-rock-band", "LEGO Rock Band",
        "Este jogo não possui uma caixa de códigos alfanuméricos de batota; os desbloqueios são obtidos jogando o modo World Tour.",
        "Sem código digitável",
        "Convidados especiais, veículos e conteúdos são liberados ao ganhar estrelas, completar shows e progredir na Turnê Mundial.",
        "https://gamefaqs.gamespot.com/ps3/958602-lego-rock-band/cheats",
        "Não há sistema Red Power Brick", "Não se aplica",
        "LEGO Rock Band usa progressão do World Tour e desafios para liberar conteúdo; não apresenta a coleção tradicional de Red Power Bricks desta série.",
        "https://gamefaqs.gamespot.com/ps3/958602-lego-rock-band/cheats"
    ),
    GameGuideEntry(
        "lego-indy-2", "LEGO Indiana Jones 2: The Adventure Continues",
        "Pause o jogo, abra Extras e selecione Enter Code. Digite a sequência e confirme.",
        "6 caracteres",
        "Os códigos ficam no menu Extras da pausa; não há uma sala única de digitação como no primeiro Indiana Jones.",
        "https://gamefaqs.gamespot.com/ps3/960443-lego-indiana-jones-2-the-adventure-continues/cheats",
        "Tijolos coloridos (vermelhos, verdes e azuis)", "Mundo aberto / hubs",
        "Cada um dos seis mapas-hub tem 30 tijolos: 10 vermelhos, 10 verdes e 10 azuis. Ao reunir os 10 de uma cor, um pacote de Extra cai do céu no próprio hub; aproxime-se e compre-o com Studs.",
        "https://www.ps4trophiesgaming.com/video/lego-the-hobbit-all-32-red-bricks-locations-x2-x4-x6-x8-x10-studs-invincibility-more/"
    ),
    GameGuideEntry(
        "lego-hp-1-4", "LEGO Harry Potter: Years 1–4",
        "Diagon Alley: entre em Wiseacre's Wizarding Supplies e suba ao piso superior. Fale com o vendedor para abrir a tela de códigos.",
        "6 caracteres",
        "Não confunda a loja Wiseacre's (códigos) com Eeylops Owl Emporium (compra dos extras liberados pelos pacotes).",
        "https://cheatarcade.com/lego-harry-potter-years-1-4-cheats",
        "Pacotes / Red Bricks", "Hogwarts e áreas de exploração",
        "São 20 pacotes escondidos no mundo explorável de Hogwarts; nenhum fica nas fases lineares. Pegue cada pacote, leve-o até Hedwig no poleiro/correio mais próximo e depois compre o Extra no Owlery, no segundo piso de Eeylops Owl Emporium. Quatro Extras estão disponíveis desde o início.",
        "https://www.gamepressure.com/legoharrypotteryears1-4/items/zf1163d"
    ),
    GameGuideEntry(
        "lsw-3", "LEGO Star Wars III: The Clone Wars",
        "Pause o jogo, vá a Extras e escolha Enter Secret Code. A sequência é digitada nessa tela.",
        "6 caracteres",
        "Depois de inserir códigos de extras, volte ao menu Extras para ativá-los.",
        "https://strategywiki.org/wiki/LEGO_Star_Wars_III:_The_Clone_Wars/Secret_Codes",
        "Red Power Bricks", "Salas dos navios-hub",
        "São 18 Red Bricks no total: 12 no Resolute e 6 na Invisible Hand. Ficam escondidos em salas interiores desses dois navios-hub; explore corredores, hangares, ponte e salas laterais. Vários exigem habilidades específicas de personagem.",
        "https://www.trueachievements.com/game/lego-star-wars-3/walkthrough/8"
    ),
    GameGuideEntry(
        "lego-potc", "LEGO Pirates of the Caribbean: The Video Game",
        "No menu principal, procure Cheat Mode/Unlock ou Options > Codes, conforme a edição.",
        "6 caracteres",
        "Códigos de personagens não liberam Red Hats; os chapéus são coletáveis separados no porto.",
        "https://gamefaqs.gamespot.com/ps3/612245-lego-pirates-of-the-caribbean-the-video-game/cheats",
        "Red Hats (chapéus vermelhos)", "Porto / mundo aberto",
        "Os 20 Red Hats ficam escondidos no Port/Hub, fora das fases principais. O guia externo organiza cada chapéu por área do porto; encontre-os e compre-os para ativar os extras.",
        "https://www.playstationtrophies.org/game/lego-pirates-of-the-caribbean/guide/"
    ),
    GameGuideEntry(
        "lego-hp-5-7", "LEGO Harry Potter: Years 5–7",
        "Pause o jogo, abra Extras e selecione Enter Code. Esta é a rota normal para os códigos de seis caracteres.",
        "6 caracteres",
        "A placa Jack-in-the-box na Weasleys' Wizard Wheezes, em Diagon Alley, aparece em um procedimento específico de suporte para recuperar um colecionável/100%; não substitui o menu normal de códigos.",
        "https://cheatarcade.com/lego-harry-potter-years-5-7-cheats",
        "Red Bricks", "Hogwarts, Hogsmeade e áreas de exploração",
        "São 20 Red Bricks no mundo explorável de Hogwarts e áreas próximas; nenhum fica nas fases lineares. As localizações incluem Weasley Courtyard, Divination, Library, Great Hall, Hogsmeade, King's Cross, Astronomy Tower e The Grounds. Quatro Extras (Comedy Specs, Advanced Guide, Disguise e Carrot Wands) estão disponíveis desde o início.",
        "https://www.supercheats.com/guides/lego-harry-potter-years-5-7/red-bricks"
    ),
    GameGuideEntry(
        "lego-batman-2", "LEGO Batman 2: DC Super Heroes",
        "Pause o jogo, escolha Extras e depois Enter Code. O computador da Batcaverna pertence a versões portáteis.",
        "6 caracteres",
        "Não siga instruções de DS/PS Vita que mandam usar o Batcomputador: nesta edição, a rota é Pause > Extras.",
        "https://www.supercheats.com/playstation3/legobatman2dcsuperheroes.htm",
        "Red Power Bricks", "Mundo aberto de Gotham City",
        "O jogo tem 20 extras chamados Red Bricks: 15 podem ser liberados por códigos em Extras; 5 são coletáveis no mundo aberto de Gotham City. Eles ficam na Batcaverna, Amusement Mile, Metro Central, Arkham Asylum e Wayne Tower e podem exigir personagens específicos.",
        "https://legobatmanwiki.com/lego-batman-2/"
    ),
    GameGuideEntry(
        "lego-lotr", "LEGO The Lord of the Rings",
        "Pause o jogo, abra Extras e selecione Enter Code. Confirme a sequência de seis caracteres.",
        "6 caracteres",
        "A opção de códigos fica dentro de Extras no menu de pausa.",
        "https://steamcommunity.com/sharedfiles/filedetails/?id=121750747",
        "Red Power Bricks", "Misto: regiões de Middle-earth e áreas de história",
        "São 20 Red Bricks, todos no mundo aberto de Middle-earth e nenhum nas fases. Alguns ficam em regiões como Edoras, Rivendell, Bree, Lothlórien e Weathertop; outros são recompensas de Fetch Quests (missões secundárias) ou exigem habilidades/itens específicos.",
        "https://www.videogamesblogger.com/2012/11/17/lego-lord-of-the-rings-red-bricks-locations-guide.htm"
    ),
    GameGuideEntry(
        "lego-marvel-sh", "LEGO Marvel Super Heroes",
        "Pause > Extras > Enter Code. Alternativamente, vá à sala do Deadpool no Helicarrier e use o terminal de códigos.",
        "6 caracteres",
        "As duas rotas são válidas: menu de pausa ou sala do Deadpool no Helicarrier.",
        "https://cheatarcade.com/lego-marvel-super-heroes-cheats",
        "Deadpool Bricks", "Missões secundárias e fases específicas",
        "Há 11 Deadpool Bricks, um em cada uma das 11 missões bônus/secretas que aparecem no mapa de Manhattan depois da história. Muitos exigem Free Play. Depois, volte à sala de Deadpool no Helicarrier para comprá-los e ativá-los.",
        "https://www.gamepressure.com/legomarvelsuperheroes/deadpool-bonus-missions-walkthrough/z45ae9"
    ),
    GameGuideEntry(
        "lego-movie", "The LEGO Movie Videogame",
        "Há dois locais: códigos comuns de 6 caracteres em Pause > Extras > Enter Code; códigos promocionais de conteúdo com 8 caracteres na caixa grande à esquerda da delegacia, no hub Bricksburg.",
        "6 caracteres (Extras) ou 8 caracteres (caixa de Bricksburg)",
        "A imagem mostra o formato normal de seis caracteres. Para códigos de conjuntos promocionais, use a caixa de Bricksburg e digite oito caracteres.",
        "https://cheatarcade.com/lego-movie-videogame-cheats",
        "Red Power Bricks", "Hubs / mundos abertos",
        "Os 20 Red Bricks ficam nos hubs Bricksburg, Old West, Cloud Cuckoo Land e Octan Tower. O guia consultado lista todos nos mundos exploráveis, e não nas fases lineares.",
        "https://legogames.fandom.com/wiki/Power_Brick"
    ),
    GameGuideEntry(
        "lego-hobbit", "LEGO The Hobbit",
        "Pause o jogo, abra Extras e selecione Enter Code. Digite o código e confirme.",
        "6 caracteres",
        "O FAQ da Feral confirma a rota Pause > Extras > Enter Code.",
        "https://www.feralinteractive.com/en/faqs/legohobbit/latest/steam/",
        "Red Power Bricks", "Regiões exploráveis da Terra-média",
        "São 32 Red Bricks nas regiões exploráveis da Terra-média (Hobbiton, Bree, Erebor, Lake-town, Mirkwood, Rivendell, High Fells e outras). Alguns exigem missões secundárias próximas ou itens/armas de Mithril; o guia mostra a localização individual de cada um.",
        "https://www.ps4trophiesgaming.com/video/lego-the-hobbit-all-32-red-bricks-locations-x2-x4-x6-x8-x10-studs-invincibility-more/"
    ),
    GameGuideEntry(
        "lego-batman-3", "LEGO Batman 3: Beyond Gotham",
        "Pause > Extras > Enter Code. Também há máquinas nas salas de troféus da Batcaverna e da Watchtower; a máquina da Watchtower fica disponível após o nível 4.",
        "6 caracteres",
        "Use o menu de pausa como rota mais direta; a sala de troféus é uma alternativa dentro dos hubs.",
        "https://legobatmanwiki.com/lego-batman-3/cheat-codes/",
        "Red Power Bricks", "Fases + salas de troféus",
        "São 20 no total: 16 ficam escondidos nas 16 fases (incluindo o nível bônus) e só podem ser encontrados em Free Play; os outros quatro são comprados nos terminais das salas de troféus da Batcaverna e da Watchtower.",
        "https://www.xboxachievements.com/game/lego-batman-3-beyond-gotham-xbox-one/guide/"
    ),
    GameGuideEntry(
        "lego-jw", "LEGO Jurassic World",
        "Pause o jogo, abra Extras e escolha Enter Code.",
        "6 caracteres",
        "Não confunda Red Bricks com Amber Bricks: os códigos entram em Extras; os Amber Bricks são coletáveis diferentes.",
        "https://www.freetins.com/cheats/lego-jurassic-world/",
        "Red Bricks", "Hubs / parques abertos",
        "Os 20 Red Bricks ficam nas áreas dos quatro hubs: Visitor Center, Hunting Plains, Isla Sorna e Jurassic World. Amber Bricks são outra coleção: há um em cada fase de história; não os confunda com Red Bricks.",
        "https://primagames.com/eguides/lego-jurassic-world-eguide/console/checklists/red-bricks"
    ),
    GameGuideEntry(
        "lego-dimensions", "LEGO Dimensions",
        "Pause o jogo, selecione Extras e depois Input Code.",
        "6 caracteres",
        "A rota de entrada é Pause > Extras > Input Code.",
        "https://www.supercheats.com/playstation3/lego-dimensions/6051/codes/",
        "Power Bricks", "Adventure Worlds",
        "Há um Red Brick em cada Adventure World (mundo aberto temático). Normalmente é preciso localizar um pequeno robô protegido por escudo e vencê-lo numa corrida/perseguição; depois compre o Extra no computador/Extras. O guia lista cada mundo e a atividade.",
        "https://www.truetrophies.com/game/LEGO-Dimensions/walkthrough/3"
    ),
    GameGuideEntry(
        "lego-avengers", "LEGO Marvel's Avengers",
        "Pause o jogo, abra Extras e selecione Enter Code.",
        "6 caracteres",
        "O desbloqueio de códigos é separado da coleta de Red Bricks.",
        "https://cheatarcade.com/lego-marvels-avengers-cheats",
        "Red Bricks", "Fases + pedidos do Collector",
        "Há 18 Red Bricks: 15 são obtidos nas fases principais em Free Play. Em cada uma, encontre o Collector, recupere o item que ele pede e entregue-o. Os outros 3 ficam disponíveis imediatamente na sala do Collector no Helicarrier; todos são comprados/ativados nessa sala.",
        "https://www.supercheats.com/lego-marvel-avengers/walkthrough/red-bricks"
    ),
    GameGuideEntry(
        "lego-sw-tfa", "LEGO Star Wars: The Force Awakens",
        "Pause o jogo, abra Extras, selecione Enter Code e digite a sequência.",
        "6 caracteres",
        "Os códigos precisam ser inseridos novamente após reiniciar o jogo, segundo o guia consultado.",
        "https://cheatarcade.com/lego-star-wars-force-awakens-cheats",
        "Red Power Bricks", "Fases da história / Free Play",
        "São 18 tijolos para encontrar nas fases. Volte às fases em Free Play com personagens e habilidades adequadas para alcançar áreas que não ficam acessíveis na primeira visita.",
        "https://www.nintendo-insider.com/lego-star-wars-the-force-awakens-red-bricks-guide/"
    )
)

private val PS3_GUIDE_ENTRIES = GAME_GUIDE_ENTRIES + GameGuideEntry(
    "lsw-2-ps2-classic", "LEGO Star Wars II: The Original Trilogy (PS2 Classic)",
    "Cantina Mos Eisley: aproxime-se do balcão, escolha Enter Code (?) e digite uma das 70 senhas de seis caracteres. A edição PS2 compartilha a mesma lista de Cantina da versão nativa Xbox 360. Esta ficha é a edição original PS2 executada por PS2 Classics no PS3.",
    "70 senhas de seis caracteres",
    "A lista inclui 36 personagens, 5 veículos e 27 Extras (19 de gameplay e 8 cosméticos); são 68 itens e 70 senhas por causa das duas alternativas de Minikit Detector e Score x10. Personagens e veículos liberados por senha ainda precisam ser comprados com Studs. Itens marcados com '—' não têm código.",
    "https://www.dicasedetonados.com/ps2/lego-star-wars-ii-the-original-trilogy/dicas-codigos-manhas/",
    "Red Power Bricks", "Fases",
    "Os Power Bricks também podem ser encontrados nas fases da campanha. Não confunda os coletáveis com as senhas alfanuméricas da Cantina.",
    "https://www.dicasedetonados.com/ps2/lego-star-wars-ii-the-original-trilogy/dicas-codigos-manhas/"
)

private val XBOX_GUIDE_ENTRIES = GAME_GUIDE_ENTRIES.map { entry ->
    val xbox = when (entry.id) {
        "lsw-tcs" -> Triple("Na Cantina Mos Eisley, vá ao balcão e selecione Enter Code.", "6 caracteres", "A fonte multiplataforma confirma a mesma lista para Xbox 360, PS3, PC e Wii.")
        "lego-indy-1" -> Triple("Barnett College > sala de Matemática > digite os códigos na lousa (blackboard).", "6 caracteres", "Lista Xbox 360 específica de 59 códigos de personagens; personagens liberados precisam ser comprados com Studs.")
        "lego-batman-1" -> Triple("Heróis: computador da Batcaverna > Enter Code. Vilões: computador hackeado no Arkham Asylum.", "6 caracteres", "A lista de códigos consultada é compartilhada entre PC e Xbox 360. A contagem atual ainda precisa reconciliar duas entradas.")
        "lego-rock-band" -> Triple("Não há campo tradicional de códigos alfanuméricos. Os desbloqueios vêm do World Tour e dos desafios.", "Sem códigos", "Os itens são progressão, não senhas digitáveis.")
        "lego-indy-2" -> Triple("Pause > Extras > Enter Code.", "6 caracteres", "A fonte multiplataforma lista a mesma coleção para PC, PS3 e Xbox 360.")
        "lego-hp-1-4" -> Triple("Beco Diagonal > Wiseacre's Wizarding Supplies > andar superior > fale com o vendedor.", "6 caracteres", "Use a lista Xbox desta interface; ela inclui Gold Bricks, vantagens e feitiços.")
        "lsw-3" -> Triple("Pause > Extras > Enter Secret Code.", "6 caracteres", "A lista de códigos de console doméstico inclui Xbox 360, PS3 e Wii.")
        "lego-potc" -> Triple("Menu principal > Options > Codes. Algumas versões também apresentam a opção no menu de pausa.", "6 caracteres", "A fonte confirma os mesmos 20 códigos de personagens para Xbox 360, PS3, PC, Wii, PSP e DS/3DS.")
        "lego-hp-5-7" -> Triple("Pause > Extras > Enter Code. A sequência especial Immobulus é inserida na loja Weasleys' Joke Shop conforme o guia Xbox.", "6 caracteres", "Há variantes Xbox diferentes das senhas da lista PS3/PC. Use esta biblioteca.")
        "lego-batman-2" -> Triple("Pause > Extras > Enter Code.", "6 caracteres", "Lista específica da edição Xbox 360.")
        "lego-lotr" -> Triple("Pause o jogo, abra o menu Extras e insira o código correspondente.", "6 caracteres", "Lista Xbox 360 específica com 35 códigos de personagens, extras e vantagens.")
        "lego-marvel-sh" -> Triple("Pause > Extras > Enter Code. Alternativamente, use o terminal da sala do Deadpool no Helicarrier.", "6 caracteres", "Lista exclusiva consultada para Xbox 360, com personagens, veículos e extras.")
        "lego-movie" -> Triple("Códigos de 6 caracteres: Pause > Extras > Enter Code. Códigos promocionais de 8 caracteres: caixa grande à esquerda da delegacia em Bricksburg.", "6 ou 8 caracteres", "Os códigos de conjuntos promocionais usam o ponto de entrada do hub, não o campo normal.")
        "lego-hobbit" -> Triple("Pause > Extras > Enter Code.", "6 caracteres", "Lista obtida na página específica de Xbox 360.")
        "lego-batman-3" -> Triple("Pause > Extras > Enter Code. Depois do nível 4, também há uma máquina na Trophy Room da Watchtower.", "6 caracteres", "A fonte confirma 25 códigos para Xbox 360, PS3 e PC.")
        "lego-jw" -> Triple("Pause > Extras > Enter Code.", "6 caracteres", "Use a lista específica de Xbox 360. Red Bricks e Amber Bricks são coleções diferentes.")
        "lego-dimensions" -> Triple("Pause > Extras > Input Code.", "6 caracteres", "Somente as seis sequências manuais Xbox 360 confirmadas estão incluídas.")
        "lego-avengers" -> Triple("Pressione Start e entre em Cheat Menu / Enter Code.", "6 caracteres", "Lista específica de Xbox 360.")
        "lego-sw-tfa" -> Triple("Pressione Start e escolha Enter Code.", "6 caracteres", "No Xbox 360, FN-2187 sem capacete usa BA3MV3; não use a variante PS3.")
        else -> Triple(entry.codeLocation, entry.codeLength, entry.codeNote)
    }
    entry.copy(
        id = "x360-${entry.id}",
        codeLocation = xbox.first,
        codeLength = xbox.second,
        codeNote = xbox.third,
        codeSource = when (entry.id) {
            "lego-indy-1" -> "https://www.absolutcheats.com/xbox360/lego-indiana-jones-the-original-adventures-cheats"
            "lego-lotr" -> "https://www.absolutcheats.com/xbox360/lego-the-lord-of-the-rings-cheats"
            else -> entry.codeSource
        }
    )
} + listOf(
    GameGuideEntry(
        "x360-bionicle-heroes", "BIONICLE Heroes",
        "Antes de iniciar uma missão, vá à loja, pause a partida e insira a combinação de botões. A primeira concede 500.000 Studs; as outras dão invencibilidade apenas em regiões específicas.",
        "8 combinações de botões",
        "Não são senhas alfanuméricas. A invencibilidade é limitada à missão/região descrita em cada entrada.",
        "https://www.gamerevolution.com/guides/39873-bionicle-heroes-xbox360-cheats",
        "Não usa o sistema tradicional de Red Power Bricks", "Não se aplica",
        "As entradas confirmadas são combinações de botões do controle, não tijolos vermelhos digitáveis.",
        "https://www.gamerevolution.com/guides/39873-bionicle-heroes-xbox360-cheats"
    ),
    GameGuideEntry(
        "x360-lsw-2", "LEGO Star Wars II: The Original Trilogy",
        "Cantina Mos Eisley: aproxime-se do balcão, escolha Enter Code (?) e digite uma das mesmas 70 senhas de seis caracteres da edição PS2. A sequência do Menu Debug é inserida no controle, fora da Cantina.",
        "70 senhas da Cantina + 1 sequência de botões",
        "A lista da Cantina é idêntica à PS2: 36 personagens, 5 veículos e 27 Extras (29 senhas para 27 itens). O segredo YBBAAAXXXXYYYYY abre o Menu Debug somente na primeira tiragem física do disco Xbox 360 sem atualização; não funciona por retrocompatibilidade. Personagens e veículos liberados por senha ainda precisam ser comprados com Studs.",
        "https://www.supercheats.com/xbox360/lego-star-wars-ii-the-original-trilogy.htm",
        "Red Power Bricks", "Fases",
        "Os Power Bricks também podem ser encontrados nas fases da campanha. Não confunda os coletáveis com as senhas alfanuméricas da Cantina.",
        "https://www.supercheats.com/xbox360/lego-star-wars-ii-the-original-trilogy.htm"
    )
)

private fun GameGuideEntryById(id: String): GameGuideEntry? =
    GAME_GUIDE_ENTRIES.firstOrNull { it.id == id }

@Composable
private fun SafeGuideImage(
    resourceId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit
) {
    val context = LocalContext.current
    val imageBitmap: ImageBitmap? = remember(context, resourceId) {
        runCatching<ImageBitmap?> {
            BitmapFactory.decodeResource(context.resources, resourceId)?.asImageBitmap()
        }.getOrNull()
    }

    if (imageBitmap != null) {
        Image(
            bitmap = imageBitmap,
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale
        )
    } else {
        Box(
            modifier = modifier
                .background(Color(0xFF0F172A), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Imagem indisponível",
                color = Color(0xFF94A3B8),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun ResourceBackButton(onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp)
    ) {
        Text(
            "🧰 Recursos",
            color = Color(0xFFFCD34D),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GameGuideDialog(
    selectedTab: Int,
    onTabChange: (Int) -> Unit,
    isXbox360Ui: Boolean,
    onBackToResources: () -> Unit,
    onDismiss: () -> Unit
) {
    val uriHandler = LocalUriHandler.current
    val dialogBackground = Color(0xFF020617)
    val panel = Color(0xFF0F172A)
    val card = Color(0xFF111C30)
    val border = Color(0xFF334155)
    val accent = Color(0xFFFCD34D)
    val link = Color(0xFF93C5FD)
    val entries = if (isXbox360Ui) XBOX_GUIDE_ENTRIES else PS3_GUIDE_ENTRIES
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)) {
        Surface(
            modifier = Modifier.fillMaxWidth().fillMaxHeight(0.90f),
            color = dialogBackground,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, border)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier.fillMaxWidth().background(panel)
                        .padding(start = 16.dp, end = 8.dp, top = 10.dp, bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            if (isXbox360Ui) "GUIA DOS 21 JOGOS • XBOX 360" else "GUIA DOS 20 JOGOS • PS3",
                            color = accent, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp
                        )
                        Text("Onde inserir códigos e encontrar coletáveis", color = Color(0xFFCBD5E1), fontSize = 10.sp)
                    }
                    ResourceBackButton(onClick = onBackToResources)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar guia", tint = Color.White)
                    }
                }
                TabRow(selectedTabIndex = selectedTab, containerColor = panel, contentColor = accent) {
                    Tab(selected = selectedTab == 0, onClick = { onTabChange(0) },
                        text = { Text("Inserir códigos", fontSize = 12.sp, fontWeight = FontWeight.Bold) })
                    Tab(selected = selectedTab == 1, onClick = { onTabChange(1) },
                        text = { Text(if (isXbox360Ui) "Coletáveis" else "Tijolos vermelhos", fontSize = 12.sp, fontWeight = FontWeight.Bold) })
                }

                if (selectedTab == 0) {
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        item(key = "code-guide-intro-${isXbox360Ui}") {
                            Surface(color = panel, shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, border)) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    SafeGuideImage(
                                        resourceId = R.drawable.code_input_guide,
                                        contentDescription = "Simulação do campo de inserção de códigos LEGO",
                                        modifier = Modifier.fillMaxWidth().height(174.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                    Text(
                                        if (isXbox360Ui)
                                            "A maioria das senhas Xbox 360 tem 6 caracteres. The LEGO Movie usa também códigos promocionais de 8 caracteres. BIONICLE Heroes usa combinações de botões do controle, não senhas alfanuméricas. LEGO Indiana Jones 1 tem 59 códigos de personagens e LEGO The Lord of the Rings tem 35 códigos Xbox 360 nesta biblioteca."
                                        else
                                            "A maioria dos códigos tem 6 caracteres. The LEGO Movie usa também códigos promocionais de 8 caracteres. LEGO Star Wars II nesta lista é a edição original de PS2 executada por PS2 Classics no PS3; não é um lançamento nativo de PS3.",
                                        color = Color(0xFFCBD5E1), fontSize = 11.sp, lineHeight = 16.sp
                                    )
                                    Text("A imagem é uma simulação explicativa; o local de entrada muda de jogo para jogo.", color = Color(0xFF94A3B8), fontSize = 10.sp)
                                }
                            }
                        }
                        items(entries, key = { "code-${it.id}" }) { entry ->
                            Surface(color = panel, shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, border), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(entry.title, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                                    Text(if (isXbox360Ui) "ONDE INSERIR NO XBOX 360" else "ONDE INSERIR NO PS3", color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    Text(entry.codeLocation, color = Color(0xFFCBD5E1), fontSize = 11.sp, lineHeight = 16.sp)
                                    Surface(color = card, shape = RoundedCornerShape(8.dp)) {
                                        Text("Formato: ${entry.codeLength}", color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
                                    }
                                    Text(entry.codeNote, color = Color(0xFF94A3B8), fontSize = 10.sp, lineHeight = 15.sp)
                                    Text("Abrir fonte de consulta ↗", color = link, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                                        modifier = Modifier.clickable { runCatching { uriHandler.openUri(entry.codeSource) } })
                                }
                            }
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        item(key = "brick-guide-intro-${isXbox360Ui}") {
                            Surface(color = panel, shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, border)) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    SafeGuideImage(
                                        resourceId = R.drawable.red_power_brick,
                                        contentDescription = "Red Power Brick LEGO",
                                        modifier = Modifier.fillMaxWidth().height(128.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                    Text(
                                        "Os nomes variam entre jogos: Parcel em Indiana Jones 1, Red Hat em Pirates of the Caribbean e Deadpool Brick em Marvel Super Heroes. As localizações são próprias de cada jogo; a plataforma selecionada muda as instruções de códigos, não o mapa básico dos coletáveis.",
                                        color = Color(0xFFCBD5E1), fontSize = 11.sp, lineHeight = 16.sp
                                    )
                                    Text("Referência de Power Bricks / Red Power Bricks ↗", color = link, fontSize = 10.sp,
                                        modifier = Modifier.clickable { uriHandler.openUri("https://legogames.fandom.com/wiki/Power_Brick") })
                                }
                            }
                        }
                        items(entries, key = { "brick-${it.id}" }) { entry ->
                            Surface(color = panel, shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, border), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(entry.title, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Surface(color = card, shape = RoundedCornerShape(8.dp)) {
                                            Text(entry.brickType, color = accent, fontSize = 9.sp, fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                        }
                                        Text(entry.brickName, color = Color(0xFF94A3B8), fontSize = 10.sp)
                                    }
                                    Text(entry.brickLocation, color = Color(0xFFCBD5E1), fontSize = 11.sp, lineHeight = 16.sp)
                                    Text("Abrir guia de localizações ↗", color = link, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                                        modifier = Modifier.clickable { runCatching { uriHandler.openUri(entry.brickSource) } })
                                }
                            }
                        }
                        item(key = "brick-guide-note-${isXbox360Ui}") {
                            Text(
                                "O guia externo apresenta mapas, imagens e a localização individual dos coletáveis. Os jogos que não usam o sistema tradicional de Red Power Bricks estão identificados nas suas fichas.",
                                color = Color(0xFF94A3B8), fontSize = 10.sp, lineHeight = 15.sp,
                                modifier = Modifier.padding(bottom = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Expande o fundo até as bordas físicas, inclusive atrás do recorte da câmera.
        // O conteúdo interativo continua abaixo da área segura via WindowInsets.
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.decorView.setBackgroundColor(android.graphics.Color.rgb(2, 6, 23))
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.attributes = window.attributes.apply {
                layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_DEFAULT
            }
        }
        hideSystemBars()

        val activityContext = this

        setContent {
            val platformPrefs = remember {
                activityContext.getSharedPreferences("lego_ps3_native_prefs", Context.MODE_PRIVATE)
            }
            var isXbox360Interface by remember {
                mutableStateOf(platformPrefs.getString("interfacePlatformV3", "ps3") == "xbox360")
            }
            var offlineData by remember {
                mutableStateOf<Pair<Pair<List<CategoryInfo>, List<LegoGame>>, Pair<List<CategoryInfo>, List<LegoGame>>>?>(null)
            }
            var loadError by remember { mutableStateOf<String?>(null) }

            LaunchedEffect(isXbox360Interface) {
                val platformValue = if (isXbox360Interface) "xbox360" else "ps3"
                withContext(Dispatchers.IO) {
                    platformPrefs.edit().putString("interfacePlatformV3", platformValue).apply()
                }
            }

            LaunchedEffect(Unit) {
                runCatching {
                    withContext(Dispatchers.IO) {
                        loadOfflineData(activityContext, "games_data.json") to
                            loadOfflineData(activityContext, "games_data_xbox360.json")
                    }
                }.onSuccess { offlineData = it }
                    .onFailure { loadError = it.localizedMessage ?: "Falha ao carregar os bancos offline." }
            }

            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Color(0xFF020617),
                    surface = Color(0xFF0F172A),
                    primary = Color(0xFFFBBF24),
                    secondary = Color(0xFFFCD34D),
                    onPrimary = Color(0xFF020617),
                    onBackground = Color(0xFFF1F5F9),
                    onSurface = Color(0xFFF1F5F9)
                )
            ) {
                // Keep the same drawer and screen composition during platform changes.
                // Recreating this subtree caused the open hamburger panel and selectors to jump.
                val platformDrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val platformSelectorProgress by animateFloatAsState(
                    targetValue = if (isXbox360Interface) 1f else 0f,
                    animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing),
                    label = "root-platform-selector-progress"
                )
                val allCatalogs = offlineData
                val activeCatalog = if (isXbox360Interface) allCatalogs?.second else allCatalogs?.first
                if (activeCatalog != null) {
                    LegoCodesApp(
                        categories = activeCatalog.first,
                        games = activeCatalog.second,
                        isXbox360Ui = isXbox360Interface,
                        drawerState = platformDrawerState,
                        platformTransitionProgress = platformSelectorProgress,
                        onPlatformChange = { isXbox360Interface = it }
                    )
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize().background(
                            Color(0xFF020617)
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (loadError != null) {
                            Text(
                                "Não foi possível abrir os dados offline.",
                                color = Color(0xFFFCA5A5),
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemBars()
    }

    private fun hideSystemBars() {
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        controller.hide(WindowInsetsCompat.Type.systemBars())
    }

    private fun loadOfflineData(context: Context, assetName: String = "games_data.json"): Pair<List<CategoryInfo>, List<LegoGame>> {
        val raw = context.assets.open(assetName).bufferedReader().use { it.readText() }
        val root = JSONObject(raw)

        val catsJson = root.getJSONArray("categories")
        val categories = buildList {
            for (i in 0 until catsJson.length()) {
                val c = catsJson.getJSONObject(i)
                add(CategoryInfo(c.getString("id"), c.getString("label"), c.getString("emoji")))
            }
        }

        val gamesJson = root.getJSONArray("games")
        val games = buildList {
            for (i in 0 until gamesJson.length()) {
                val g = gamesJson.getJSONObject(i)
                val releaseInfo = g.optJSONObject("releaseInfo") ?: JSONObject()
                val regionalJson = releaseInfo.optJSONArray("regionalDates")
                val regionalDates = buildList {
                    if (regionalJson != null) {
                        for (k in 0 until regionalJson.length()) {
                            val regional = regionalJson.getJSONObject(k)
                            add(
                                RegionalRelease(
                                    region = regional.getString("region"),
                                    date = regional.getString("date"),
                                    edition = regional.optString("edition", ""),
                                    sourceName = regional.optString("sourceName", ""),
                                    sourceUrl = regional.optString("sourceUrl", "")
                                )
                            )
                        }
                    }
                }
                val itemsJson = g.getJSONArray("items")
                val items = buildList {
                    for (j in 0 until itemsJson.length()) {
                        val arr = itemsJson.getJSONArray(j)
                        add(
                            CodeItem(
                                category = arr.getString(0),
                                name = arr.getString(1),
                                code = arr.getString(2),
                                description = arr.getString(3),
                                characterAsset = arr.optString(4, "")
                            )
                        )
                    }
                }
                add(
                    LegoGame(
                        id = g.getString("id"),
                        title = g.getString("title"),
                        year = g.getInt("year"),
                        cover = g.optString("cover", ""),
                        coverFallback = g.optString("coverFallback", ""),
                        coverAsset = g.optString("coverAsset", ""),
                        howTo = g.getString("howTo"),
                        note = g.optString("note", ""),
                        releaseDate = releaseInfo.optString("originalDate", ""),
                        releaseRegion = releaseInfo.optString("originalRegion", ""),
                        regionalDates = regionalDates.sortedBy { it.date },
                        releaseSourceName = releaseInfo.optString("sourceName", ""),
                        releaseSourceUrl = releaseInfo.optString("sourceUrl", ""),
                        releaseNote = releaseInfo.optString("note", ""),
                        items = items
                    )
                )
            }
        }
        return categories to games.sortedWith(compareBy<LegoGame> { it.year }.thenBy { it.releaseDate })
    }
}

@Composable
private fun GameUnlockSummaryCard(
    game: LegoGame,
    isXbox360Ui: Boolean,
    accent: Color,
    accentBright: Color
) {
    val isRockBand = game.id == "lego-rock-band" || game.id == "x360-lego-rock-band"
    val isBionicle = game.id == "x360-bionicle-heroes"
    val isStarWars2 = game.id == "lsw-2-ps2-classic" || game.id == "x360-lsw-2"

    val digitCodes = game.items
        .filter { it.isDigitavel && !it.isButtonSequence }
        .map { it.code.trim().uppercase() }
        .filter { it.isNotEmpty() }
        .distinct()
    val buttonCombinations = game.items
        .filter { it.isButtonSequence }
        .map { it.code.trim().uppercase() }
        .filter { it.isNotEmpty() }
        .distinct()
    val rewardCount = game.items.count { !it.isInformationOnly && !it.isUnverifiedEntry }
    val noCodeCount = game.items.count { !it.isDigitavel && !it.isInformationOnly && !it.isUnverifiedEntry }
    val invincibilityCombos = game.items.count { it.category.startsWith("bionicle_inv_") }
    val studBonusCombos = game.items.count { it.category == "bionicle_studs" }

    val characters = game.items.count { it.category == "personagens" }
    val landVehicles = game.items.count { it.category == "veiculos" }
    val flyingVehicles = game.items.count { it.category == "voadores" }
    val boats = game.items.count { it.category == "barcos" }
    val advantages = game.items.count { it.category == "vantagens" }
    val extras = game.items.count { it.category == "extras" }
    val goldBricks = game.items.count { it.category == "blocos_dourados" }
    val vehicleCount = landVehicles + flyingVehicles + boats

    val breakdown = buildList {
        if (characters > 0) add("$characters personagens")
        if (vehicleCount > 0) {
            val vehicleDetail = buildList {
                if (landVehicles > 0) add("$landVehicles terrestres")
                if (flyingVehicles > 0) add("$flyingVehicles voadores")
                if (boats > 0) add("$boats barcos")
            }.joinToString(", ")
            add("$vehicleCount veículos ($vehicleDetail)")
        }
        if (advantages > 0) add("$advantages vantagens")
        if (extras > 0) add("$extras Extras")
        if (goldBricks > 0) add("$goldBricks Blocos Dourados")
        if (buttonCombinations.isNotEmpty() && !isBionicle) {
            add("${buttonCombinations.size} combinações de botões")
        }
    }

    val categoryCount = listOf(
        characters, vehicleCount, advantages, extras, goldBricks,
        if (isBionicle) invincibilityCombos + studBonusCombos else buttonCombinations.size
    ).count { it > 0 }

    var detailsExpanded by remember(game.id) { mutableStateOf(false) }
    val hasLongDetails = game.note.length > 125

    val firstValue = when {
        isRockBand -> "0"
        isBionicle -> buttonCombinations.size.toString()
        isStarWars2 -> "70"
        else -> digitCodes.size.toString()
    }
    val firstLabel = when {
        isRockBand -> "CÓDIGOS"
        isBionicle -> "COMBINAÇÕES"
        isStarWars2 -> "SENHAS"
        else -> "CÓDIGOS ÚNICOS"
    }
    val secondValue = if (isStarWars2) "68" else rewardCount.toString()
    val secondLabel = if (isRockBand) "DESBLOQUEIOS" else "REGISTROS"
    val thirdValue = when {
        isRockBand -> "WORLD TOUR"
        isBionicle -> "$invincibilityCombos ÁREAS"
        isStarWars2 -> "4"
        else -> categoryCount.toString()
    }
    val thirdLabel = when {
        isRockBand -> "PROGRESSÃO"
        isBionicle -> "INVENCIBILIDADE"
        else -> "TIPOS DE ITEM"
    }

    Surface(
        color = Color(0xFF101B2D),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    when {
                        isRockBand -> "DESBLOQUEIOS POR PROGRESSÃO"
                        isBionicle -> "COMBINAÇÕES DO CONTROLE"
                        isStarWars2 -> "GUIA DE CÓDIGOS"
                        else -> "RESUMO DE CÓDIGOS E DESBLOQUEIOS"
                    },
                    color = accentBright,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    color = accent.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Text(
                        when {
                            isStarWars2 && !isXbox360Ui -> "PS2 CLASSICS"
                            isXbox360Ui -> "XBOX 360"
                            else -> "PS3"
                        },
                        color = accentBright,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                listOf(
                    Triple(firstValue, firstLabel, true),
                    Triple(secondValue, secondLabel, false),
                    Triple(thirdValue, thirdLabel, false)
                ).forEach { (value, label, primary) ->
                    Surface(
                        color = if (primary) accent.copy(alpha = 0.15f) else Color(0xFF17263B),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 7.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                value,
                                color = if (primary) accentBright else Color(0xFFE2E8F0),
                                fontSize = if (value.length > 7) 9.sp else 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                label,
                                color = if (primary) accentBright else Color(0xFF94A3B8),
                                fontSize = 7.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            when {
                isStarWars2 -> {
                    Text(
                        "4 tipos: personagens • veículos • vantagens • Extras",
                        color = Color(0xFFCBD5E1),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "36 personagens • 5 veículos • 27 Extras",
                        color = Color(0xFFCBD5E1),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "19 de jogabilidade • 8 cosméticos",
                        color = Color(0xFF94A3B8),
                        fontSize = 9.sp
                    )
                    Text(
                        "Lista da Cantina compartilhada entre PS2 e Xbox 360",
                        color = accentBright,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                isBionicle -> {
                    Text(
                        "$studBonusCombos sequência de 500.000 Studs • $invincibilityCombos sequências de invencibilidade limitadas às áreas indicadas",
                        color = Color(0xFFCBD5E1),
                        fontSize = 10.sp,
                        lineHeight = 14.sp
                    )
                }
                else -> {
                    if (breakdown.isNotEmpty()) {
                        Text(
                            breakdown.joinToString("  •  "),
                            color = Color(0xFFCBD5E1),
                            fontSize = 10.sp,
                            lineHeight = 14.sp
                        )
                    }
                    if (noCodeCount > 0) {
                        Text(
                            "$noCodeCount registros sem código",
                            color = Color(0xFF94A3B8),
                            fontSize = 9.sp
                        )
                    }
                }
            }

            HorizontalDivider(color = Color(0x55334155))

            Text(
                if (isRockBand) "COMO DESBLOQUEAR" else "COMO USAR",
                color = accentBright,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                game.howTo,
                color = Color(0xFFE2E8F0),
                fontSize = 10.sp,
                lineHeight = 14.sp,
                maxLines = if (detailsExpanded) Int.MAX_VALUE else 4,
                overflow = TextOverflow.Ellipsis
            )

            if (game.note.isNotBlank()) {
                Text(
                    if (isRockBand) "OBSERVAÇÃO" else "DETALHES",
                    color = accentBright,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    game.note,
                    color = Color(0xFF94A3B8),
                    fontSize = 9.sp,
                    lineHeight = 13.sp,
                    maxLines = if (detailsExpanded) Int.MAX_VALUE else 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (hasLongDetails || game.howTo.length > 170) {
                TextButton(
                    onClick = { detailsExpanded = !detailsExpanded },
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                ) {
                    Text(
                        if (detailsExpanded) "Mostrar menos" else "Ver detalhes",
                        color = accentBright,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
@Composable
private fun PlayStation3Wordmark(
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    // Three subtly offset copies create a heavier, bolder wordmark while
    // preserving the original PlayStation 3 artwork and proportions.
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        listOf(
            androidx.compose.ui.unit.IntOffset(-1, 0),
            androidx.compose.ui.unit.IntOffset(1, 0),
            androidx.compose.ui.unit.IntOffset(0, -1),
            androidx.compose.ui.unit.IntOffset(0, 1),
            androidx.compose.ui.unit.IntOffset.Zero
        ).forEach { offset ->
            Image(
                painter = painterResource(id = R.drawable.playstation_3_wordmark),
                contentDescription = if (offset == androidx.compose.ui.unit.IntOffset.Zero) contentDescription else null,
                modifier = Modifier
                    .matchParentSize()
                    .offset(x = offset.x.dp / 3, y = offset.y.dp / 3),
                contentScale = ContentScale.Fit,
                colorFilter = ColorFilter.tint(Color(0xFFF1F5F9))
            )
        }
    }
}

@Composable
private fun Ps3ConsoleArtwork(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.ps3_fat_prepared),
        contentDescription = "Console PlayStation 3 Fat",
        modifier = modifier,
        contentScale = ContentScale.Fit
    )
}
@Composable
private fun CodesInventorySummary(
    categories: List<CategoryInfo>,
    games: List<LegoGame>,
    accentColor: Color,
    isXbox360Ui: Boolean
) {
    val platformLabel = if (isXbox360Ui) "Xbox 360" else "PlayStation 3"
    val summarySurfaceColor = Color(0xFF0F172A)
    val summaryBorderColor = Color(0x66FBBF24)
    val summaryDividerColor = Color(0xFF334155)
    val allItems = remember(games) { games.flatMap { it.items } }
    val codeEntries = remember(allItems) { allItems.filter { it.isDigitavel } }
    val specialEntries = remember(allItems) { allItems.filter { !it.isDigitavel && !it.isInformationOnly && !it.isUnverifiedEntry } }
    val uniqueSequencesAcrossGames = remember(games) {
        games.sumOf { game ->
            game.items.asSequence()
                .filter { it.isDigitavel }
                .map { it.code.trim().uppercase() }
                .distinct()
                .count()
        }
    }
    val categoryTotals = remember(allItems) { allItems.groupingBy { it.category }.eachCount() }
    val totalRepeatedUnlockEntries = remember(codeEntries, uniqueSequencesAcrossGames) {
        codeEntries.size - uniqueSequencesAcrossGames
    }
    val gameStats = remember(games) {
        games.map { game ->
            val gameCodes = game.items.filter { it.isDigitavel }
            Triple(
                gameCodes.size,
                gameCodes.map { it.code.trim().uppercase() }.distinct().size,
                game.items.count { !it.isDigitavel && !it.isInformationOnly && !it.isUnverifiedEntry }
            )
        }
    }

    Surface(
        color = summarySurfaceColor,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, summaryBorderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                "RESUMO DOS ${games.size} JOGOS • ${platformLabel.uppercase()}",
                color = accentColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        codeEntries.size.toString(),
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(if (isXbox360Ui) "códigos" else "entradas com código", color = Color(0xFF94A3B8), fontSize = 10.sp)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        uniqueSequencesAcrossGames.toString(),
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text("sequências únicas por jogo", color = Color(0xFF94A3B8), fontSize = 10.sp)
                }
            }
            Text(
                "${allItems.size} registros no banco • ${specialEntries.size} desbloqueios sem código",
                color = Color(0xFFCBD5E1),
                fontSize = 11.sp
            )

            HorizontalDivider(color = summaryDividerColor)
            Text("TOTAL POR CATEGORIA", color = accentColor, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            categories.forEach { category ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${category.emoji} ${category.label}",
                        color = Color(0xFFE2E8F0),
                        fontSize = 12.sp
                    )
                    Text(
                        (categoryTotals[category.id] ?: 0).toString(),
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            HorizontalDivider(color = summaryDividerColor)
            Text("TOTAL POR JOGO", color = accentColor, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            games.forEachIndexed { index, game ->
                val stats = gameStats[index]
                val gameCodeCount = stats.first
                val uniqueGameSequences = stats.second
                val gameSpecials = stats.third
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${(index + 1).toString().padStart(2, '0')}.",
                        color = Color(0xFF64748B),
                        fontSize = 10.sp
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            game.title,
                            color = Color(0xFFE2E8F0),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (gameSpecials > 0) {
                            Text(
                                "$gameSpecials desbloqueios especiais",
                                color = Color(0xFF94A3B8),
                                fontSize = 9.sp
                            )
                        }
                    }
                    Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            "${gameCodeCount} códigos",
                            color = accentColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        if (uniqueGameSequences < gameCodeCount) {
                            Text(
                                "${uniqueGameSequences} sequências únicas",
                                color = Color(0xFF94A3B8),
                                fontSize = 9.sp
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = summaryDividerColor)
            Text(
                "As contagens incluem códigos principais e variantes encontrados em fontes diferentes. Variantes do mesmo efeito são listadas separadamente; uma sequência que libera mais de um item conta como uma sequência única.",
                color = Color(0xFF94A3B8),
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
            Text(
                "$totalRepeatedUnlockEntries entradas compartilham sequência com outro item no mesmo jogo. Os códigos alternativos ainda precisam de teste no console $platformLabel.",
                color = Color(0xFF94A3B8),
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
        }
    }
}

@OptIn(FlowPreview::class)
@Composable
fun LegoCodesApp(
    categories: List<CategoryInfo>,
    games: List<LegoGame>,
    isXbox360Ui: Boolean,
    drawerState: DrawerState,
    platformTransitionProgress: Float,
    onPlatformChange: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val prefs = remember { context.getSharedPreferences("lego_ps3_native_prefs", Context.MODE_PRIVATE) }
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val drawerWidth = (LocalConfiguration.current.screenWidthDp.dp * 0.94f).coerceAtMost(440.dp)

    val platformBackground = Color(0xFF020617)
    val platformSurface = Color(0xFF0F172A)
    val platformCard = Color(0xFF111C30)
    val platformBorder = Color(0xFF334155)
    val platformAccent = Color(0xFFFBBF24)
    val platformAccentBright = Color(0xFFFCD34D)
    val platformLink = Color(0xFF93C5FD)
    val drawerAppTitle = "🎮 LEGO Games: Cheat Codes"

    val appVersionInfo = remember(context) {
        runCatching {
            val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            val name = packageInfo.versionName?.takeIf { it.isNotBlank() } ?: "—"
            val code = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                packageInfo.longVersionCode
            } else {
                packageInfo.versionCode.toLong()
            }
            "$name • código $code"
        }.getOrDefault("1.6.4 • código 48")
    }

    // The About screen always reads the repository-managed changelog bundled in APK assets.
    val appInfoReleases = remember(context) { loadAppInfoReleases(context) }

    var selectedGameId by remember(isXbox360Ui) {
        mutableStateOf(prefs.getString("selectedGameId_${if (isXbox360Ui) "xbox360" else "ps3"}", games.firstOrNull()?.id ?: "all") ?: "all")
    }
    var searchScope by remember(isXbox360Ui) {
        mutableStateOf(prefs.getString("searchScope_${if (isXbox360Ui) "xbox360" else "ps3"}", "game") ?: "game")
    }
    var activeCategory by remember(isXbox360Ui) {
        mutableStateOf(prefs.getString("activeCategory_${if (isXbox360Ui) "xbox360" else "ps3"}", "all") ?: "all")
    }
    var searchQuery by remember(isXbox360Ui) {
        mutableStateOf(prefs.getString("searchQuery_${if (isXbox360Ui) "xbox360" else "ps3"}", "") ?: "")
    }
    var menuFilter by remember(isXbox360Ui) {
        mutableStateOf(prefs.getString("menuFilter_${if (isXbox360Ui) "xbox360" else "ps3"}", "") ?: "")
    }
    // Bounds are used to distinguish taps inside a search field from taps elsewhere.
    var mainSearchBounds by remember { mutableStateOf<Rect?>(null) }
    var menuSearchBounds by remember { mutableStateOf<Rect?>(null) }
    val latestMainSearchBounds = rememberUpdatedState(mainSearchBounds)
    val latestMenuSearchBounds = rememberUpdatedState(menuSearchBounds)
    // The drawer filter stays non-focusable until the user deliberately taps it.
    var menuFilterActive by remember { mutableStateOf(false) }
    LaunchedEffect(isXbox360Ui) {
        if (menuFilterActive) {
            menuFilterActive = false
            focusManager.clearFocus(force = true)
            keyboardController?.hide()
        }
    }
    val latestMenuFilterActive = rememberUpdatedState(menuFilterActive)
    val menuFilterFocusRequester = remember { FocusRequester() }
    var selectedCoverGame by remember { mutableStateOf<LegoGame?>(null) }
    var showGuide by remember { mutableStateOf(false) }
    var showSavedCodes by remember { mutableStateOf(false) }
    var showReleaseDates by remember { mutableStateOf(false) }
    var showCodeSafetyWarning by remember { mutableStateOf(false) }
    var showRandomCodes by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var showAppInfo by remember { mutableStateOf(false) }
    var resourcesPageOpen by remember { mutableStateOf(false) }
    var drawerSelectorStartPx by remember { mutableIntStateOf(0) }
    var drawerSelectorWidthPx by remember { mutableIntStateOf(0) }
    var randomCodePick by remember { mutableStateOf<Pair<LegoGame, CodeItem>?>(null) }
    val randomCodePlatformSuffix = if (isXbox360Ui) "xbox360" else "ps3"
    val randomCodeUsedKey = "randomCodesUsed_" + randomCodePlatformSuffix
    var releaseDialogGameId by remember { mutableStateOf<String?>(null) }
    var guideTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(prefs, isXbox360Ui) {
        val platformStateSuffix = if (isXbox360Ui) "xbox360" else "ps3"
        snapshotFlow {
            listOf(selectedGameId, searchScope, activeCategory, searchQuery, menuFilter)
        }
            .distinctUntilChanged()
            .debounce(350)
            .collect { values ->
                prefs.edit()
                    .putString("selectedGameId_$platformStateSuffix", values[0])
                    .putString("searchScope_$platformStateSuffix", values[1])
                    .putString("activeCategory_$platformStateSuffix", values[2])
                    .putString("searchQuery_$platformStateSuffix", values[3])
                    .putString("menuFilter_$platformStateSuffix", values[4])
                    .apply()
            }
    }

    val usedCodes = remember {
        mutableStateMapOf<String, Boolean>().apply {
            prefs.getStringSet("usedCodes", emptySet())?.forEach { put(it, true) }
        }
    }

    // Saved and used codes are two independent lists.
    val savedCodes = remember {
        mutableStateMapOf<String, Boolean>().apply {
            prefs.getStringSet("savedCodes", emptySet())?.forEach { put(it, true) }
        }
    }

    fun toggleUsed(key: String) {
        if (usedCodes[key] == true) usedCodes.remove(key) else usedCodes[key] = true
        val snapshot = usedCodes.keys.toSet()
        scope.launch(Dispatchers.IO) {
            prefs.edit().putStringSet("usedCodes", snapshot).apply()
        }
    }

    fun toggleSaved(key: String) {
        if (savedCodes[key] == true) savedCodes.remove(key) else savedCodes[key] = true
        val snapshot = savedCodes.keys.toSet()
        scope.launch(Dispatchers.IO) {
            prefs.edit().putStringSet("savedCodes", snapshot).apply()
        }
    }

    val totalReleaseEntries = remember(games) { games.sumOf { it.regionalDates.size } }
    val totalReleaseRegions = remember(games) {
        games.flatMap { it.regionalDates }
            .map { it.region.replace(Regex("\\s*\\([^)]*\\)$"), "") }
            .distinct()
            .size
    }

    val totalCodes = remember(games) {
        games.sumOf { game -> game.items.count { it.isDigitavel } }
    }
    // Always include every game from the active platform, regardless of the screen filters.
    // Only actual passwords and button sequences are eligible; progression-only unlocks are excluded.
    val randomCodePool = remember(games) {
        games.flatMap { game ->
            game.items.filter { it.hasCodeActions }.map { item -> game to item }
        }
    }
    fun randomCodeEntryId(entry: Pair<LegoGame, CodeItem>): String {
        val (game, item) = entry
        return game.id + "::" + item.code.trim().uppercase() + "::" + item.name.trim().lowercase()
    }
    fun drawRandomCode() {
        if (randomCodePool.isEmpty()) {
            randomCodePick = null
            return
        }
        val usedIds = prefs.getStringSet(randomCodeUsedKey, emptySet()).orEmpty()
        val remaining = randomCodePool.filterNot { randomCodeEntryId(it) in usedIds }
        val startsNewCycle = remaining.isEmpty()
        val next = (if (startsNewCycle) randomCodePool else remaining).randomOrNull()
        if (next == null) {
            randomCodePick = null
            return
        }
        val updatedUsed = (if (startsNewCycle) emptySet() else usedIds) + randomCodeEntryId(next)
        prefs.edit().putStringSet(randomCodeUsedKey, updatedUsed).apply()
        randomCodePick = next
    }
    fun returnToResources(closeCurrentDialog: () -> Unit) {
        closeCurrentDialog()
        scope.launch {
            withFrameNanos { }
            withFrameNanos { }
            resourcesPageOpen = true
            drawerState.open()
        }
    }

    val usedCount = remember(usedCodes.size, games) {
        var count = 0
        games.forEach { game ->
            game.items.filter { it.isDigitavel }.forEach { item ->
                if (usedCodes["${game.id}::${item.code}::${item.name}"] == true) count++
            }
        }
        count
    }
    val usedPct = if (totalCodes > 0) (usedCount * 100) / totalCodes else 0

    // A drawer-opening gesture must finish before its search can receive a new tap.
    var menuFilterReady by remember { mutableStateOf(false) }
    var drawerPointerPressed by remember { mutableStateOf(false) }
    LaunchedEffect(drawerState.currentValue, drawerState.targetValue) {
        menuFilterReady = false
        menuFilterActive = false
        focusManager.clearFocus(force = true)
        keyboardController?.hide()

        if (
            drawerState.currentValue == DrawerValue.Open &&
            drawerState.targetValue == DrawerValue.Open
        ) {
            // Wait for the hamburger tap or edge-swipe finger to lift; a timer alone
            // can expire while that same finger is still touching the screen.
            snapshotFlow { drawerPointerPressed }.first { pressed -> !pressed }
            withFrameNanos { }
            if (
                drawerState.currentValue == DrawerValue.Open &&
                drawerState.targetValue == DrawerValue.Open
            ) {
                menuFilterReady = true
            }
        }
    }

    LaunchedEffect(menuFilterActive, drawerState.currentValue, drawerState.targetValue) {
        if (
            menuFilterActive &&
            drawerState.currentValue == DrawerValue.Open &&
            drawerState.targetValue == DrawerValue.Open
        ) {
            withFrameNanos { }
            menuFilterFocusRequester.requestFocus()
            keyboardController?.show()
        }
    }

    // If Android hides the keyboard (including the system Back button), also
    // remove focus so the blinking cursor/highlight cannot remain active.
    val imeVisible = WindowInsets.isImeVisible
    LaunchedEffect(imeVisible) {
        if (!imeVisible) {
            focusManager.clearFocus(force = true)
            if (menuFilterActive) menuFilterActive = false
        }
    }
    val listState = rememberLazyListState(
        initialFirstVisibleItemIndex = prefs.getInt("mainListIndex", 0).coerceAtLeast(0),
        initialFirstVisibleItemScrollOffset = prefs.getInt("mainListOffset", 0).coerceAtLeast(0)
    )

    LaunchedEffect(listState) {
        snapshotFlow {
            listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset
        }
            .distinctUntilChanged()
            .debounce(350)
            .collect { (index, offset) ->
                prefs.edit()
                    .putInt("mainListIndex", index)
                    .putInt("mainListOffset", offset)
                    .apply()
            }
    }

    ModalNavigationDrawer(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent(PointerEventPass.Initial)
                        val newlyPressed = event.changes.firstOrNull { it.pressed && !it.previousPressed }
                        if (newlyPressed != null) {
                            val tapPosition = newlyPressed.position
                            val tappedMainSearch = latestMainSearchBounds.value?.contains(tapPosition) == true
                            val tappedMenuSearch = latestMenuFilterActive.value &&
                                latestMenuSearchBounds.value?.contains(tapPosition) == true

                            if (!tappedMainSearch && !tappedMenuSearch) {
                                focusManager.clearFocus(force = true)
                                keyboardController?.hide()
                                if (menuFilterActive) menuFilterActive = false
                            }
                        }

                        val pressed = event.changes.any { it.pressed }
                        if (drawerPointerPressed != pressed) {
                            drawerPointerPressed = pressed
                        }
                    }
                }
            },
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                // A faixa reservada para a câmera fica no azul escuro de disfarce.
                drawerContainerColor = platformBackground,
                modifier = Modifier
                    .width(drawerWidth)
                    .fillMaxHeight()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(platformBackground)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .background(platformSurface)
                    ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (resourcesPageOpen || showSettings) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    TextButton(
                                        onClick = {
                                            resourcesPageOpen = false
                                            showSettings = false
                                        },
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp)
                                    ) {
                                        Text("⬅️ Voltar", color = platformAccentBright, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Text(
                                        if (resourcesPageOpen) "🧰 Recursos" else "⚙️ Configurações",
                                        color = Color.White,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            } else {
                                Text(
                                    text = drawerAppTitle,
                                    color = platformAccent,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    onTextLayout = { layout ->
                                        val firstLetter = layout.getBoundingBox(drawerAppTitle.indexOf("LEGO"))
                                        val lastLetter = layout.getBoundingBox(drawerAppTitle.lastIndex)
                                        drawerSelectorStartPx = firstLetter.left.toInt()
                                        drawerSelectorWidthPx =
                                            (lastLetter.right - firstLetter.left).toInt().coerceAtLeast(1)
                                    }
                                )
                            }
                            IconButton(
                                onClick = { scope.launch { drawerState.close() } },
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(platformBackground)
                                    .border(1.dp, platformBorder, RoundedCornerShape(10.dp))
                            ) {
                                Icon(Icons.Default.Menu, contentDescription = "Fechar menu lateral", tint = platformAccent)
                            }
                        }
                        // O seletor aparece somente na página principal do menu;
                        // a página Recursos mantém apenas sua navegação interna.
                        if (!resourcesPageOpen && !showSettings && drawerSelectorWidthPx > 0) {
                            PlatformSwipeSelector(
                                isXbox360 = isXbox360Ui,
                                thumbProgress = platformTransitionProgress,
                                onPlatformChange = onPlatformChange,
                                trackWidth = with(LocalDensity.current) {
                                    drawerSelectorWidthPx.toDp()
                                }.coerceAtLeast(1.dp),
                                modifier = Modifier.padding(
                                    start = with(LocalDensity.current) {
                                        drawerSelectorStartPx.toDp()
                                    }
                                )
                            )
                        }
                    }

                    HorizontalDivider(color = platformCard)

                    if (!resourcesPageOpen && !showSettings) {
                    Surface(
                        color = platformBackground,
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(
                            if (menuFilterActive) 1.5.dp else 1.dp,
                            if (menuFilterActive) platformAccent else platformBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp)
                            .onGloballyPositioned { menuSearchBounds = it.boundsInRoot() }
                            .then(
                                if (!menuFilterActive && menuFilterReady &&
                                    drawerState.currentValue == DrawerValue.Open &&
                                    drawerState.targetValue == DrawerValue.Open
                                ) Modifier.clickable { menuFilterActive = true }
                                else Modifier
                            )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .padding(horizontal = 14.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Keep the search icon in the same fixed slot before and after focus.
                            Text("🔍", fontSize = 18.sp)
                            Box(modifier = Modifier.weight(1f)) {
                                if (menuFilter.isEmpty()) {
                                    Text(
                                        "Filtrar jogo no menu...",
                                        fontSize = 13.sp,
                                        color = Color(0xFF64748B),
                                        maxLines = 1
                                    )
                                }
                                if (menuFilterActive) {
                                    androidx.compose.foundation.text.BasicTextField(
                                        value = menuFilter,
                                        onValueChange = { menuFilter = it },
                                        singleLine = true,
                                        textStyle = androidx.compose.ui.text.TextStyle(
                                            color = Color.White,
                                            fontSize = 13.sp
                                        ),
                                        cursorBrush = SolidColor(Color(0xFFFACC15)),
                                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .focusRequester(menuFilterFocusRequester)
                                    )
                                }
                            }
                        }
                    }

                    }
                    HorizontalDivider(color = platformCard)

                    val filteredGames = remember(menuFilter, games) {
                        val q = menuFilter.trim().lowercase()
                        games.filter { q.isEmpty() || it.title.lowercase().contains(q) || it.year.toString().contains(q) }
                    }

                    if (!resourcesPageOpen && !showSettings) {
                        // Recursos abre uma página interna do próprio menu, sem expandir a lista de jogos.
                        Surface(
                            onClick = {
                                menuFilterActive = false
                                focusManager.clearFocus(force = true)
                                keyboardController?.hide()
                                resourcesPageOpen = true
                            },
                            color = platformCard,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, platformBorder),
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text("🧰", fontSize = 19.sp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Recursos", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
                                    Text(
                                        "Ferramentas, listas e informações do aplicativo",
                                        color = Color(0xFF94A3B8), fontSize = 10.sp
                                    )
                                }
                                Text("➡️", fontSize = 18.sp)
                            }
                        }

                        // A lista de jogos ocupa o restante do menu na página principal.
                        LazyColumn(
                            modifier = Modifier.weight(1f).padding(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            if (filteredGames.isEmpty()) {
                                item(key = "menu-no-results") {
                                    Text(
                                        "Nenhum jogo encontrado.",
                                        color = Color(0xFF94A3B8),
                                        fontSize = 12.sp,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 18.dp)
                                    )
                                }
                            }

                            if (menuFilter.isBlank()) {
                                item {
                                    val isAll = selectedGameId == "all" || searchScope == "all"
                                    Surface(
                                        onClick = {
                                            selectedGameId = "all"
                                            searchScope = "all"
                                            prefs.edit().putString("selectedGameId", "all").putString("searchScope", "all").apply()
                                            scope.launch { drawerState.close() }
                                        },
                                        color = if (isAll) { Color(0x33FBBF24) } else { Color(0x801E293B) },
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, if (isAll) platformAccent else platformBorder),
                                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text("📚 Todos os Jogos", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                                                Text("Ordem cronológica (2007–2016)", color = if (isAll) platformAccentBright else Color(0xFF94A3B8), fontSize = 11.sp)
                                            }
                                            Badge(containerColor = if (isAll) platformAccent else platformCard) {
                                                Text("$totalCodes", color = if (isAll) platformBackground else Color(0xFFCBD5E1), fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                }
                            }

                            items(filteredGames, key = { it.id }) { game ->
                                val idx = games.indexOfFirst { it.id == game.id } + 1
                                val isSelected = game.id == selectedGameId && searchScope == "game"
                                val gameCodeCount = game.items.count { it.isDigitavel }
                                val countText = if (gameCodeCount == 0) "Info" else gameCodeCount.toString()
                                Surface(
                                    onClick = {
                                        selectedGameId = game.id
                                        searchScope = "game"
                                        prefs.edit().putString("selectedGameId", game.id).putString("searchScope", "game").apply()
                                        scope.launch { drawerState.close() }
                                    },
                                    color = if (isSelected) Color(0x26FBBF24) else Color.Transparent,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, if (isSelected) Color(0x80FBBF24) else Color.Transparent),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                            Text(
                                                text = "#${idx.toString().padStart(2, '0')} • ${game.year}",
                                                color = if (isSelected) platformAccentBright else Color(0xFF64748B),
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = game.title,
                                                color = if (isXbox360Ui) Color(0xFF39FF14) else Color(0xFF60A5FA),
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                        Surface(
                                            color = if (isSelected) platformAccent else platformCard,
                                            shape = RoundedCornerShape(999.dp)
                                        ) {
                                            Text(
                                                text = countText,
                                                color = if (isSelected) platformBackground else Color(0xFF94A3B8),
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    } else if (resourcesPageOpen) {
                        // Os atalhos de Recursos permanecem dentro do próprio menu hambúrguer.
                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            item {
                                Surface(
                                    onClick = {
                                        resourcesPageOpen = false
                                        scope.launch {
                                            drawerState.close()
                                            showSavedCodes = true
                                        }
                                    },
                                    color = platformSurface,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, platformBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                                    ) {
                                        Text("🔖", fontSize = 18.sp)
                                        Text(
                                            "Salvos e Usados",
                                            color = Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Badge(containerColor = platformAccent) {
                                            Text(
                                                "${savedCodes.size}S • ${usedCodes.size}U",
                                                color = platformBackground,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 9.sp
                                            )
                                        }
                                    }
                                }
                            }
                            item {
                                Surface(
                                    onClick = {
                                        resourcesPageOpen = false
                                        drawRandomCode()
                                        scope.launch {
                                            drawerState.close()
                                            showRandomCodes = true
                                        }
                                    },
                                    color = platformSurface,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, platformBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                                    ) {
                                        Text("🎲", fontSize = 18.sp)
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                "Códigos Aleatórios",
                                                color = Color.White,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                if (selectedGameId == "all" || searchScope == "all")
                                                    "Sortear em todos os jogos desta plataforma"
                                                else "Sortear no jogo selecionado",
                                                color = Color(0xFF94A3B8),
                                                fontSize = 10.sp
                                            )
                                        }
                                        Badge(containerColor = platformAccent) {
                                            Text(
                                                randomCodePool.size.toString(),
                                                color = platformBackground,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                            item {
                                Surface(
                                    onClick = {
                                        resourcesPageOpen = false
                                        scope.launch {
                                            drawerState.close()
                                            releaseDialogGameId = null
                                            showReleaseDates = true
                                        }
                                    },
                                    color = platformSurface,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, platformBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                                    ) {
                                        Text("📅", fontSize = 18.sp)
                                        Text(
                                            "Datas de lançamento",
                                            color = Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Badge(containerColor = platformAccent) {
                                            Text(
                                                totalReleaseEntries.toString(),
                                                color = platformBackground,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                            item {
                                Surface(
                                    onClick = {
                                        resourcesPageOpen = false
                                        scope.launch {
                                            drawerState.close()
                                            guideTab = 0
                                            showGuide = true
                                        }
                                    },
                                    color = platformSurface,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, platformBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                                    ) {
                                        Text("📘", fontSize = 18.sp)
                                        Text(
                                            "Guia",
                                            color = Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            item {
                                Surface(
                                    onClick = {
                                        resourcesPageOpen = false
                                        scope.launch {
                                            drawerState.close()
                                            showCodeSafetyWarning = true
                                        }
                                    },
                                    color = platformSurface,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, platformBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                                    ) {
                                        Text("⚠️", fontSize = 18.sp)
                                        Text(
                                            if (isXbox360Ui) "Aviso sobre códigos e conquistas"
                                            else "Aviso sobre códigos e troféus",
                                            color = Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        // Configurações também fica dentro do painel lateral, deixando o app visível ao fundo.
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState())
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                onClick = {
                                    scope.launch {
                                        drawerState.close()
                                        showSettings = false
                                        showAppInfo = true
                                    }
                                },
                                color = platformCard,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, platformBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text("ℹ️", fontSize = 22.sp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Informações do aplicativo", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                        Text("Versão, novidades e histórico de alterações", color = Color(0xFF94A3B8), fontSize = 11.sp)
                                    }
                                    Text("›", color = platformAccentBright, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    // O progresso fica no rodapé apenas da lista principal do menu.
                    if (!resourcesPageOpen && !showSettings) {
                        Surface(
                            color = platformCard,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, platformBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "📊 $usedCount/$totalCodes usados",
                                        color = Color(0xFFFCD34D),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.weight(1f))
                                    Text(
                                        "$usedPct%",
                                        color = Color(0xFFFCD34D),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(5.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(platformBackground)
                                ) {
                                    if (usedPct > 0) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxHeight()
                                                .fillMaxWidth(usedPct / 100f)
                                                .background(platformAccent)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (!resourcesPageOpen && !showSettings) {
                        HorizontalDivider(color = platformCard)
                        Surface(
                            onClick = {
                                menuFilterActive = false
                                focusManager.clearFocus(force = true)
                                keyboardController?.hide()
                                showSettings = true
                            },
                            // Mesmo tom azul-acinzentado escuro do estado pressionado dos botões.
                            color = Color(0xFF1E293B),
                            modifier = Modifier
                                .fillMaxWidth()
                                .windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 64.dp)
                                    .padding(horizontal = 22.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Text("⚙️", fontSize = 22.sp)
                                Text(
                                    "Configurações",
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                    }
                }
            }
        }
    ) {
        Scaffold(
            // ModalNavigationDrawer owns the scrim and its gestures; a second
            // gesture interceptor here allowed held/dragged touches to reach the home screen.
            containerColor = platformBackground,
            topBar = {
                Surface(
                    // A área acima da barra fica igual ao fundo do campo de busca.
                    color = platformBackground,
                    border = BorderStroke(1.dp, platformCard)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .background(platformSurface.copy(alpha = 0.95f))
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            IconButton(
                                onClick = {
                                    focusManager.clearFocus(force = true)
                                    keyboardController?.hide()
                                    scope.launch { drawerState.open() }
                                },
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(platformBackground)
                                    .border(1.dp, platformBorder, RoundedCornerShape(10.dp))
                            ) {
                                Icon(Icons.Default.Menu, contentDescription = "Abrir menu", tint = platformAccent)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "LEGO Games: Cheat Codes",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = if (isXbox360Ui) "21 jogos • 100% Offline • Banco Xbox" else "20 jogos • 100% Offline • Banco PS3",
                                    color = Color(0xFF94A3B8),
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            val q = searchQuery.trim().lowercase()
            val isAllMode = searchScope == "all" || selectedGameId == "all"
            val currentGame = games.find { it.id == selectedGameId } ?: games.first()

            val queryMatchedGames = remember(isAllMode, currentGame, q, games) {
                val baseList = if (isAllMode) games else listOf(currentGame)
                baseList.map { g ->
                    val filtered = g.items.filter { item ->
                        q.isEmpty() ||
                            item.normalizedSearchText.contains(q) ||
                            (isAllMode && (g.normalizedTitle.contains(q) || g.year.toString().contains(q)))
                    }
                    g to filtered
                }
            }
            // The original app keeps category counts based on the search term,
            // even while one category chip is selected.
            val categoryCounts = remember(queryMatchedGames) {
                queryMatchedGames.flatMap { it.second }
                    .groupingBy { it.category }
                    .eachCount()
            }
            val totalMatchedItems = categoryCounts.values.sum()
            val visibleGames = remember(queryMatchedGames, activeCategory, isAllMode) {
                queryMatchedGames.mapNotNull { (game, matchedItems) ->
                    val filtered = if (activeCategory == "all") {
                        matchedItems
                    } else {
                        matchedItems.filter { it.category == activeCategory }
                    }
                    if (filtered.isEmpty() && isAllMode) null else game to filtered
                }
            }
            val visibleCategoryGroups = remember(visibleGames, categories) {
                visibleGames.map { (game, itemsForGame) ->
                    game to categories.mapNotNull { category ->
                        val categoryItems = itemsForGame.filter { it.category == category.id }
                        if (categoryItems.isEmpty()) null else category to categoryItems
                    }
                }
            }
            val totalVisibleRecords = remember(visibleGames) { visibleGames.sumOf { it.second.size } }
            val totalVisibleItems = remember(visibleGames) {
                visibleGames.sumOf { (_, items) -> items.count { it.isDigitavel } }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp)
            ) {
                item(key = "platform-selector") {
                    PlatformSwipeSelector(
                        isXbox360 = isXbox360Ui,
                        thumbProgress = platformTransitionProgress,
                        onPlatformChange = onPlatformChange,
                        trackWidth = 280.dp,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                item(key = "code-usage-progress") {
                    Surface(
                        color = platformCard,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, platformBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "📊 $usedCount/$totalCodes usados",
                                    color = Color(0xFFFCD34D),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    "$usedPct%",
                                    color = Color(0xFFFCD34D),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(platformBackground)
                            ) {
                                if (usedPct > 0) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxHeight()
                                            .fillMaxWidth(usedPct / 100f)
                                            .background(platformAccent)
                                    )
                                }
                            }
                        }
                    }
                }

                // As plataformas mantêm seus bancos e rótulos próprios, mas compartilham a identidade visual escura azul/dourada da interface PS3.
                item(key = "brand-hero") {
                    Surface(
                        color = platformSurface,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color(0x66FBBF24)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (isXbox360Ui) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.lego_logo),
                                        contentDescription = "Logo LEGO",
                                        modifier = Modifier.size(52.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                    Spacer(Modifier.width(10.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            "XBOX",
                                            color = Color.White,
                                            fontSize = 27.sp,
                                            fontWeight = FontWeight.Black,
                                            letterSpacing = 2.sp
                                        )
                                        Text(
                                            "360",
                                            color = Color.White,
                                            fontSize = 34.sp,
                                            fontWeight = FontWeight.Black,
                                            letterSpacing = 0.5.sp
                                        )
                                    }
                                }
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.lego_logo),
                                        contentDescription = "Logo LEGO",
                                        modifier = Modifier.size(52.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    PlayStation3Wordmark(
                                        contentDescription = "Logotipo escrito PlayStation 3",
                                        modifier = Modifier
                                            .width(130.dp)
                                            .height(28.dp)
                                    )
                                }


                            }

                            Surface(
                                color = platformBackground,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (isXbox360Ui) {
                                    Image(
                                        painter = painterResource(id = R.drawable.xbox_360_console),
                                        contentDescription = "Console Xbox 360 branco",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(156.dp)
                                            .padding(6.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                } else {
                                    Ps3ConsoleArtwork(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(156.dp)
                                            .padding(6.dp)
                                    )
                                }
                            }

                            Text(
                                text = if (isXbox360Ui) "21 JOGOS LEGO PARA XBOX 360" else "20 JOGOS LEGO PARA PLAYSTATION 3",
                                color = platformAccentBright,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                if (isXbox360Ui) {
                                    "Banco de códigos e combinações exclusivo da plataforma Xbox 360. As entradas não confirmadas ficam identificadas como informação, não como senha."
                                } else {
                                    "Banco de códigos e combinações da biblioteca PlayStation 3. As entradas não confirmadas ficam identificadas como informação, não como senha."
                                },
                                color = Color(0xFF94A3B8),
                                fontSize = 9.sp,
                                lineHeight = 13.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                // Search & Scope + Categories
                item {
                    Surface(
                        color = platformSurface,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, platformCard)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                leadingIcon = { Text("🔍", fontSize = 18.sp) },
                                trailingIcon = {
                                    if (searchQuery.isNotEmpty()) {
                                        IconButton(onClick = { searchQuery = "" }) {
                                            Icon(Icons.Default.Close, contentDescription = "Limpar", tint = Color(0xFF94A3B8))
                                        }
                                    }
                                },
                                placeholder = { Text("Buscar personagem, veículo, vantagem ou código...", fontSize = 13.sp, color = Color(0xFF64748B)) },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .onGloballyPositioned { mainSearchBounds = it.boundsInRoot() },
                                shape = RoundedCornerShape(999.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = platformAccent,
                                    unfocusedBorderColor = platformBorder,
                                    focusedContainerColor = platformBackground,
                                    unfocusedContainerColor = platformBackground
                                )
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = !isAllMode,
                                    onClick = {
                                        if (selectedGameId == "all") selectedGameId = games.first().id
                                        searchScope = "game"
                                    },
                                    label = { Text("🎮 Neste jogo", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                                )
                                FilterChip(
                                    selected = isAllMode,
                                    onClick = { searchScope = "all" },
                                    label = { Text("📚 Todos os ${games.size} jogos", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                                )
                            }

                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilterChip(
                                    selected = activeCategory == "all",
                                    onClick = { activeCategory = "all" },
                                    label = {
                                        Text("🧱 Todas ($totalMatchedItems)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                )
                                categories.forEach { cat ->
                                    FilterChip(
                                        selected = activeCategory == cat.id,
                                        onClick = { activeCategory = cat.id },
                                        label = {
                                        Text(
                                            "${cat.emoji} ${cat.label} (${categoryCounts[cat.id] ?: 0})",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    )
                                }
                            }
                        }
                    }
                }

                if (isAllMode) {
                    item(key = "all-games-summary") {
                        Surface(
                            color = platformSurface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, Color(0x66FBBF24)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    "📚 ORDEM CRONOLÓGICA • 2007 → 2016",
                                    color = platformAccent,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    if (isXbox360Ui) "Todos os 21 Jogos LEGO para Xbox 360" else "Todos os 20 Jogos LEGO da biblioteca PS3 (inclui 1 PS2 Classic)",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    "$totalVisibleItems itens exibidos. Role para navegar pelos jogos, instruções e códigos em ordem de lançamento.",
                                    color = Color(0xFFCBD5E1),
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                if (isAllMode) {
                    item(key = "code-inventory-summary") {
                        CodesInventorySummary(categories = categories, games = games, accentColor = platformAccent, isXbox360Ui = isXbox360Ui)
                    }

                }

                item(key = "random-code") {
                    Surface(
                        onClick = {
                            focusManager.clearFocus(force = true)
                            keyboardController?.hide()
                            drawRandomCode()
                            showRandomCodes = true
                        },
                        color = platformCard,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, platformAccent),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 13.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(11.dp)
                        ) {
                            Text("🎲", fontSize = 23.sp)
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    "Códigos Aleatórios",
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    "Sorteie códigos de todos os " + games.size + " jogos desta plataforma, incluindo veículos e combinações.",
                                    color = Color(0xFFCBD5E1),
                                    fontSize = 10.sp,
                                    lineHeight = 14.sp
                                )
                            }
                            Badge(containerColor = platformAccent) {
                                Text(
                                    randomCodePool.size.toString(),
                                    color = platformBackground,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                if (totalVisibleRecords == 0) {
                    item(key = "no-results") {
                        Surface(
                            color = platformSurface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, platformBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (isAllMode) {
                                    "Nenhum código encontrado para essa busca ou categoria."
                                } else {
                                    "Nenhum código nesta categoria ou para o termo pesquisado."
                                },
                                color = Color(0xFF94A3B8),
                                fontSize = 13.sp,
                                modifier = Modifier.padding(24.dp)
                            )
                        }
                    }
                }

                // Game Sections
                visibleCategoryGroups.forEach { (game, categoryGroups) ->
                    item(key = "header-${game.id}", contentType = "game-header") {
                        val idx = games.indexOfFirst { it.id == game.id } + 1
                        Surface(
                            color = platformSurface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, Color(0x66FBBF24))
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    if (game.cover.isNotBlank()) {
                                        LegoCoverImage(
                                            game = game,
                                            modifier = Modifier
                                                .width(82.dp)
                                                .height(116.dp),
                                            onClick = { selectedCoverGame = game }
                                        )
                                    }
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "JOGO #${idx.toString().padStart(2, '0')} • ${game.year}",
                                            color = platformAccent,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Text(
                                            text = game.title,
                                            color = Color.White,
                                            fontSize = 19.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                    Surface(
                                        color = platformCard,
                                        shape = RoundedCornerShape(999.dp),
                                        border = BorderStroke(1.dp, platformBorder)
                                    ) {
                                        val gameCodeCount = if (isAllMode) {
                                            categoryGroups.sumOf { (_, categoryItems) ->
                                                categoryItems.count { it.isDigitavel }
                                            }
                                        } else {
                                            game.items.count { it.isDigitavel }
                                        }
                                        Text(
                                            if (game.items.all { it.isInformationOnly }) "Lista Xbox não confirmada"
                                            else if (gameCodeCount == 0) "Sem códigos digitáveis"
                                            else if (isXbox360Ui) "${gameCodeCount} códigos"
                                            else "${gameCodeCount} códigos",
                                            color = platformAccentBright,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                                if (game.releaseDate.isNotBlank()) {
                                    Surface(
                                        color = platformBackground,
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.dp, platformBorder),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(start = 10.dp, end = 5.dp, top = 5.dp, bottom = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    if (game.id == "lsw-2-ps2-classic") "📅 Lançamento original da versão PS2"
                                             else if (isXbox360Ui) "📅 Lançamento original no Xbox 360"
                                             else "📅 Lançamento original no PS3",
                                                    color = platformAccentBright,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    "${formatReleaseDate(game.releaseDate)} • ${game.releaseRegion}",
                                                    color = Color(0xFFCBD5E1),
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                            TextButton(
                                                onClick = {
                                                    releaseDialogGameId = game.id
                                                    showReleaseDates = true
                                                },
                                                contentPadding = PaddingValues(horizontal = 7.dp, vertical = 3.dp)
                                            ) {
                                                Text("Outros países", color = platformLink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                }
                                GameUnlockSummaryCard(
                                    game = game,
                                    isXbox360Ui = isXbox360Ui,
                                    accent = platformAccent,
                                    accentBright = platformAccentBright
                                )
                            }
                        }
                    }

                    categoryGroups.forEach { (category, categoryItems) ->
                            item(key = "category-${game.id}-${category.id}", contentType = "category-header") {
                                Surface(
                                    color = platformSurface,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, Color(0x66334155)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color(0x1AFBBF24))
                                            .padding(horizontal = 14.dp, vertical = 11.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(9.dp)
                                        ) {
                                            Text(category.emoji, fontSize = 21.sp)
                                            Text(
                                                category.label,
                                                color = Color.White,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }
                                        Surface(
                                            color = platformCard,
                                            shape = RoundedCornerShape(999.dp),
                                            border = BorderStroke(1.dp, platformBorder)
                                        ) {
                                            Text(
                                                "${categoryItems.size}",
                                                color = platformAccentBright,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            items(
                                categoryItems,
                                key = { "${game.id}::${it.code}::${it.name}" },
                                contentType = { "code-card" }
                            ) { item ->
                                val key = "${game.id}::${item.code}::${item.name}"
                                val isUsed = usedCodes[key] == true

                                Surface(
                                    color = if (isUsed) Color(0x33FBBF24) else platformSurface,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, if (isUsed) Color(0x66FBBF24) else platformCard),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(
                                                modifier = Modifier.weight(1f),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = item.name,
                                                    color = if (isUsed) Color(0xFF94A3B8) else Color.White,
                                                    fontSize = 14.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    textDecoration = if (isUsed) TextDecoration.LineThrough else TextDecoration.None
                                                )
                                                Surface(
                                                    color = platformCard,
                                                    shape = RoundedCornerShape(999.dp),
                                                    border = BorderStroke(1.dp, platformBorder)
                                                ) {
                                                    Text(
                                                        "${category.emoji} ${category.label}",
                                                        color = Color(0xFFCBD5E1),
                                                        fontSize = 10.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                    )
                                                }
                                            }
                                            if (item.isDigitavel) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    modifier = Modifier.clickable { toggleUsed(key) }
                                                ) {
                                                    Checkbox(
                                                        checked = isUsed,
                                                        onCheckedChange = { toggleUsed(key) },
                                                        colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFBBF24))
                                                    )
                                                    Text("Usado", fontSize = 11.sp, color = Color(0xFF94A3B8))
                                                }
                                            }
                                        }

                                        Text(
                                            item.description,
                                            color = Color(0xFFCBD5E1),
                                            fontSize = 12.sp,
                                            lineHeight = 17.sp
                                        )

                                        val saveCodeAction = {
                                            val wasSaved = savedCodes[key] == true
                                            toggleSaved(key)
                                            val message = if (wasSaved) {
                                                "Código removido dos códigos salvos."
                                            } else {
                                                "Código salvo em ${game.title}."
                                            }
                                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                        }
                                        val copyCodeAction = {
                                            val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            cm.setPrimaryClip(ClipData.newPlainText("LEGO Code", item.code))
                                            Toast.makeText(context, "Código ${item.code} copiado!", Toast.LENGTH_SHORT).show()
                                        }
                                        if (item.isButtonSequence) {
                                            Column(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Surface(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    color = platformBackground,
                                                    shape = RoundedCornerShape(8.dp),
                                                    border = BorderStroke(1.dp, platformBorder)
                                                ) {
                                                    Text(
                                                        text = item.code,
                                                        color = platformAccentBright,
                                                        fontFamily = FontFamily.Monospace,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 13.sp,
                                                        lineHeight = 18.sp,
                                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                                    )
                                                }
                                                if (item.hasCodeActions) {
                                                    CodeItemActions(
                                                        isSaved = savedCodes[key] == true,
                                                        accentColor = platformAccentBright,
                                                        buttonColor = platformBackground,
                                                        borderColor = platformBorder,
                                                        onSave = saveCodeAction,
                                                        onCopy = copyCodeAction,
                                                        modifier = Modifier.fillMaxWidth(),
                                                        alignEnd = true
                                                    )
                                                }
                                            }
                                        } else {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Surface(
                                                    color = platformBackground,
                                                    shape = RoundedCornerShape(8.dp),
                                                    border = BorderStroke(1.dp, platformBorder)
                                                ) {
                                                    Text(
                                                        text = when {
                                                        item.isInformationOnly -> "Informação da plataforma • sem senha"
                                                        item.isUnverifiedEntry -> "${item.code} • pendente"
                                                        item.isDigitavel -> item.code
                                                        else -> "Desbloqueio especial • sem código"
                                                    },
                                                        color = if (item.isDigitavel) platformAccentBright else Color(0xFF94A3B8),
                                                        fontFamily = if (item.isDigitavel || item.isUnverifiedEntry) FontFamily.Monospace else FontFamily.Default,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = if (item.isDigitavel || item.isUnverifiedEntry) 13.sp else 10.sp,
                                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                                    )
                                                }
                                                if (item.hasCodeActions) {
                                                    CodeItemActions(
                                                        isSaved = savedCodes[key] == true,
                                                        accentColor = platformAccentBright,
                                                        buttonColor = platformBackground,
                                                        borderColor = platformBorder,
                                                        onSave = saveCodeAction,
                                                        onCopy = copyCodeAction
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                    }
                }
            }
        }
    }

    // Voltar fecha a subseção Configurações e retorna à lista do menu hambúrguer.
    BackHandler(enabled = showSettings) {
        showSettings = false
    }

    if (showAppInfo) {
        Dialog(
            onDismissRequest = { showAppInfo = false },
            properties = DialogProperties(dismissOnBackPress = true, dismissOnClickOutside = false)
        ) {
            Surface(
                color = platformSurface,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, platformBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 440.dp)
                    .heightIn(max = 640.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 640.dp)
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "ℹ️ Informações do aplicativo",
                            color = Color.White,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(
                            onClick = {
                                showAppInfo = false
                                showSettings = true
                                scope.launch { drawerState.open() }
                            },
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp)
                        ) {
                            Text(
                                "⚙️ Configurações",
                                color = platformAccentBright,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        }
                        IconButton(onClick = { showAppInfo = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar informações do aplicativo", tint = Color.White)
                        }
                    }
                    HorizontalDivider(color = platformBorder)

                    Column(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = platformCard,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, platformBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Text(
                                    "🎮 LEGO Games: Cheat Codes",
                                    color = platformAccentBright,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    "Android nativo • 100% offline",
                                    color = Color(0xFFCBD5E1),
                                    fontSize = 11.sp
                                )
                                Text(
                                    "Versão instalada: $appVersionInfo",
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        if (appInfoReleases.isEmpty()) {
                            Text(
                                "O histórico de alterações ainda não foi cadastrado neste projeto.",
                                color = Color(0xFFCBD5E1),
                                fontSize = 11.sp,
                                lineHeight = 16.sp
                            )
                        }

                        appInfoReleases.forEach { release ->
                            Surface(
                                color = platformCard,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, platformBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        "VERSÃO ${release.version}" + if (release.date.isNotBlank()) " • ${release.date}" else "",
                                        color = platformAccentBright,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    if (release.title.isNotBlank()) {
                                        Text(
                                            release.title,
                                            color = Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    if (release.changes.isNotEmpty()) {
                                        Text(
                                            "O QUE MUDOU",
                                            color = platformAccentBright,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        release.changes.forEach { change ->
                                            Text(
                                                "• " + change,
                                                color = Color(0xFFCBD5E1),
                                                fontSize = 11.sp,
                                                lineHeight = 16.sp
                                            )
                                        }
                                    }
                                    if (release.replaced.isNotEmpty()) {
                                        Text(
                                            "O QUE FOI SUBSTITUÍDO",
                                            color = platformAccentBright,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        release.replaced.forEach { replacement ->
                                            Text(
                                                "• " + replacement,
                                                color = Color(0xFFCBD5E1),
                                                fontSize = 11.sp,
                                                lineHeight = 16.sp
                                            )
                                        }
                                    }
                                    if (release.notes.isNotEmpty()) {
                                        Text(
                                            "OBSERVAÇÕES",
                                            color = platformAccentBright,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        release.notes.forEach { note ->
                                            Text(
                                                "• " + note,
                                                color = Color(0xFFCBD5E1),
                                                fontSize = 10.sp,
                                                lineHeight = 15.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        onClick = {
                            val intent = android.content.Intent(
                                android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS
                            ).apply {
                                data = android.net.Uri.fromParts("package", context.packageName, null)
                            }
                            runCatching { context.startActivity(intent) }
                        },
                        color = platformCard,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, platformBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(9.dp)
                        ) {
                            Text("⚙️", fontSize = 17.sp)
                            Text(
                                "Abrir informações do Android",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            Text("↗", color = platformAccentBright, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    if (showRandomCodes) {
        RandomCodeDialog(
            pick = randomCodePick,
            pool = randomCodePool,
            categories = categories,
            isXbox360Ui = isXbox360Ui,
            onDrawAnother = { drawRandomCode() },
            onCopy = { code ->
                val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                cm.setPrimaryClip(ClipData.newPlainText("LEGO Code", code))
                Toast.makeText(context, "Código $code copiado!", Toast.LENGTH_SHORT).show()
            },
            onBackToResources = { returnToResources { showRandomCodes = false } },
            onDismiss = { showRandomCodes = false }
        )
    }

    if (showCodeSafetyWarning) {
        CodeSafetyWarningDialog(
            isXbox360Ui = isXbox360Ui,
            onBackToResources = { returnToResources { showCodeSafetyWarning = false } },
            onDismiss = { showCodeSafetyWarning = false }
        )
    }

    if (showGuide) {
        GameGuideDialog(
            selectedTab = guideTab,
            onTabChange = { guideTab = it },
            isXbox360Ui = isXbox360Ui,
            onBackToResources = { returnToResources { showGuide = false } },
            onDismiss = { showGuide = false }
        )
    }

    if (showSavedCodes) {
        SavedAndUsedCodesDialog(
            games = games,
            categories = categories,
            savedCodeKeys = savedCodes.keys.toSet(),
            usedCodeKeys = usedCodes.keys.toSet(),
            isXbox360Ui = isXbox360Ui,
            onCopy = { code ->
                val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                cm.setPrimaryClip(ClipData.newPlainText("LEGO Code", code))
                Toast.makeText(context, "Código $code copiado!", Toast.LENGTH_SHORT).show()
            },
            onRemoveSaved = { key -> toggleSaved(key) },
            onToggleUsed = { key -> toggleUsed(key) },
            onBackToResources = { returnToResources { showSavedCodes = false } },
            onDismiss = { showSavedCodes = false }
        )
    }

    if (showReleaseDates) {
        ReleaseDatesDialog(
            games = games,
            isXbox360Ui = isXbox360Ui,
            initialExpandedGameId = releaseDialogGameId,
            totalRegions = totalReleaseRegions,
            totalRegionalRecords = totalReleaseEntries,
            onOpenSource = { url ->
                if (url.isNotBlank()) runCatching { uriHandler.openUri(url) }
            },
            onBackToResources = {
                returnToResources {
                    showReleaseDates = false
                    releaseDialogGameId = null
                }
            },
            onDismiss = {
                showReleaseDates = false
                releaseDialogGameId = null
            }
        )
    }

    selectedCoverGame?.let { game ->
        Dialog(onDismissRequest = { selectedCoverGame = null }, properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)) {
            Surface(
                color = platformSurface,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, Color(0x66FBBF24)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = game.title,
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { selectedCoverGame = null }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar capa", tint = Color.White)
                        }
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFF020617))
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        LegoCoverImage(
                            game = game,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(
                                    (LocalConfiguration.current.screenHeightDp * 0.62f)
                                        .dp
                                        .coerceIn(360.dp, 520.dp)
                                ),
                            contentScale = ContentScale.Fit
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isXbox360Ui) {
                                Image(
                                    painter = painterResource(id = R.drawable.xbox_360_wordmark),
                                    contentDescription = "Logotipo oficial Xbox 360 da Microsoft",
                                    modifier = Modifier
                                        .width(204.dp)
                                        .height(42.dp),
                                    contentScale = ContentScale.Fit
                                )
                            } else {
                                PlayStation3Wordmark(
                                    contentDescription = "Logotipo oficial PlayStation 3",
                                    modifier = Modifier
                                        .width(178.dp)
                                        .height(42.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun CodeItemActions(
    isSaved: Boolean,
    accentColor: Color,
    buttonColor: Color,
    borderColor: Color,
    onSave: () -> Unit,
    onCopy: () -> Unit,
    modifier: Modifier = Modifier,
    alignEnd: Boolean = false
) {
    Row(
        modifier = modifier,
        horizontalArrangement = if (alignEnd) Arrangement.End else Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onSave,
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonColor,
                contentColor = Color(0xFFFCD34D)
            ),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, borderColor),
            contentPadding = PaddingValues(horizontal = 9.dp, vertical = 6.dp)
        ) {
            Text(
                if (isSaved) "✓ Salvo" else "🔖 Salvar",
                color = Color(0xFFFCD34D),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Button(
            onClick = onCopy,
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonColor,
                contentColor = Color(0xFFFCD34D)
            ),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, borderColor),
            contentPadding = PaddingValues(horizontal = 9.dp, vertical = 6.dp)
        ) {
            Text("📋", fontSize = 12.sp)
            Spacer(Modifier.width(4.dp))
            Text("Copiar", color = Color(0xFFFCD34D), fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun RandomCodeDialog(
    pick: Pair<LegoGame, CodeItem>?,
    pool: List<Pair<LegoGame, CodeItem>>,
    categories: List<CategoryInfo>,
    isXbox360Ui: Boolean,
    onDrawAnother: () -> Unit,
    onCopy: (String) -> Unit,
    onBackToResources: () -> Unit,
    onDismiss: () -> Unit
) {
    val panel = Color(0xFF0F172A)
    val accent = Color(0xFFFCD34D)
    val border = Color(0xFF334155)
    var showAllCodes by remember { mutableStateOf(false) }
    var answerFieldFocused by remember { mutableStateOf(false) }
    var enteredAnswer by remember(pick) { mutableStateOf("") }
    var answerWasChecked by remember(pick) { mutableStateOf(false) }
    var answerWasRevealed by remember(pick) { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val dialogWindow = (LocalView.current.parent as? DialogWindowProvider)?.window
    var answerFieldBounds by remember { mutableStateOf<Rect?>(null) }
    val latestAnswerFieldBounds = rememberUpdatedState(answerFieldBounds)

    fun clearAnswerFocus() {
        keyboardController?.hide()
        dialogWindow?.let { window ->
            WindowInsetsControllerCompat(window, window.decorView)
                .hide(WindowInsetsCompat.Type.ime())
        }
        focusManager.clearFocus(force = true)
        answerFieldFocused = false
    }

    // Random Codes is hosted by a separate Android Dialog window, unlike the
    // main search fields. Expand the actual window so outside taps reach this root.
    LaunchedEffect(dialogWindow) {
        dialogWindow?.setLayout(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT
        )
        dialogWindow?.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
    }

    DisposableEffect(dialogWindow, focusManager) {
        val decorView = dialogWindow?.decorView
        if (decorView == null) {
            onDispose {}
        } else {
            var imeWasVisible = ViewCompat.getRootWindowInsets(decorView)
                ?.isVisible(WindowInsetsCompat.Type.ime()) == true
            val imeVisibilityListener = ViewTreeObserver.OnGlobalLayoutListener {
                val imeIsVisible = ViewCompat.getRootWindowInsets(decorView)
                    ?.isVisible(WindowInsetsCompat.Type.ime()) == true
                if (imeWasVisible && !imeIsVisible) {
                    focusManager.clearFocus(force = true)
                }
                imeWasVisible = imeIsVisible
            }
            decorView.viewTreeObserver.addOnGlobalLayoutListener(imeVisibilityListener)
            onDispose {
                if (decorView.viewTreeObserver.isAlive) {
                    decorView.viewTreeObserver.removeOnGlobalLayoutListener(imeVisibilityListener)
                }
            }
        }
    }

    // Keep the same IME-dismissal behavior used by the main and drawer search fields.
    val imeVisible = WindowInsets.isImeVisible
    LaunchedEffect(imeVisible) {
        if (!imeVisible && answerFieldFocused) {
            clearAnswerFocus()
        }
    }

    // First Back hides the keyboard and clears focus; a later Back closes the dialog.
    BackHandler {
        if (imeVisible || answerFieldFocused) {
            clearAnswerFocus()
        } else {
            onDismiss()
        }
    }

    val answerIsCorrect = pick?.let {
        enteredAnswer.isNotBlank() &&
            normalizeRandomCodeAnswer(enteredAnswer) == normalizeRandomCodeAnswer(it.second.name)
    } ?: false

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnClickOutside = false,
            dismissOnBackPress = false,
            usePlatformDefaultWidth = false
        )
    ) {
        // This root now spans the phone window, not just the visible card.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            val newlyPressed = event.changes.firstOrNull {
                                it.pressed && !it.previousPressed
                            }
                            if (newlyPressed != null) {
                                // Pointer position and field bounds share this Dialog root.
                                val tappedAnswerField =
                                    latestAnswerFieldBounds.value?.contains(newlyPressed.position) == true
                                if (!tappedAnswerField) {
                                    clearAnswerFocus()
                                }
                            }
                        }
                    }
                }
        ) {
            Surface(
                color = panel,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, accent),
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth(0.92f)
                    .widthIn(max = 560.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 700.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "🎲 CÓDIGOS ALEATÓRIOS",
                        color = accent,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.weight(1f)
                    )
                    ResourceBackButton(onClick = onBackToResources)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar códigos aleatórios", tint = Color.White)
                    }
                }
                Text(
                    if (isXbox360Ui) "Biblioteca completa do Xbox 360 — 21 jogos"
                    else "Biblioteca completa do PlayStation 3 — 20 jogos (inclui o PS2 Classic identificado)",
                    color = Color(0xFF94A3B8),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )

                OutlinedButton(
                    onClick = { showAllCodes = !showAllCodes },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = accent
                    ),
                    border = BorderStroke(1.dp, accent)
                ) {
                    Text(
                        if (showAllCodes) "Voltar ao sorteio" else "Ver todos os códigos (${pool.size})",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (showAllCodes) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 260.dp, max = 540.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(pool.size) { index ->
                            val (game, item) = pool[index]
                            val category = categories.firstOrNull { it.id == item.category }
                            Surface(
                                color = Color(0xFF020617),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, border),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        game.title,
                                        color = Color(0xFF94A3B8),
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                item.name,
                                                color = Color.White,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                (category?.emoji ?: "🔹") + " " + (category?.label ?: item.category),
                                                color = accent,
                                                fontSize = 9.sp
                                            )
                                        }
                                        Text(
                                            item.code,
                                            color = accent,
                                            fontFamily = FontFamily.Monospace,
                                            fontSize = if (item.isButtonSequence) 12.sp else 16.sp,
                                            fontWeight = FontWeight.Black,
                                            textAlign = TextAlign.End
                                        )
                                        IconButton(
                                            onClick = { onCopy(item.code) },
                                            modifier = Modifier.size(36.dp)
                                        ) {
                                            Icon(
                                                Icons.Default.ContentCopy,
                                                contentDescription = "Copiar código ${item.code}",
                                                tint = accent,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (pick == null) {
                    Text(
                        "Não há senhas ou combinações reais disponíveis nesta biblioteca.",
                        color = Color(0xFFE2E8F0),
                        fontSize = 12.sp
                    )
                } else {
                    val (game, item) = pick
                    val category = categories.firstOrNull { it.id == item.category }
                    Text(game.title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Surface(
                        color = Color(0xFF020617),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            item.code,
                            color = accent,
                            fontFamily = FontFamily.Monospace,
                            fontSize = if (item.isButtonSequence) 15.sp else 27.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp, horizontal = 8.dp)
                        )
                    }

                    Text(
                        "Dica: " + makeRandomCodeHint(item),
                        color = Color(0xFFCBD5E1),
                        fontSize = 11.sp,
                        lineHeight = 16.sp
                    )
                    OutlinedTextField(
                        value = enteredAnswer,
                        onValueChange = {
                            enteredAnswer = it
                            answerWasChecked = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .onGloballyPositioned { answerFieldBounds = it.boundsInRoot() }
                            .onFocusChanged { answerFieldFocused = it.isFocused },
                        label = { Text("O que este código desbloqueia?") },
                        shape = RoundedCornerShape(999.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(
                            onDone = { clearAnswerFocus() }
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            cursorColor = accent,
                            focusedBorderColor = accent,
                            unfocusedBorderColor = Color(0xFF64748B),
                            focusedLabelColor = accent,
                            unfocusedLabelColor = Color(0xFFCBD5E1)
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { answerWasChecked = true },
                            enabled = enteredAnswer.isNotBlank(),
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = accent,
                                contentColor = Color(0xFF111827)
                            ),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                        ) {
                            Text("Verificar", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(
                            onClick = { answerWasRevealed = !answerWasRevealed },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = accent),
                            border = BorderStroke(1.dp, accent),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                        ) {
                            Text(
                                if (answerWasRevealed) "Ocultar resposta" else "Mostrar resposta",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    if (answerWasChecked) {
                        Text(
                            if (answerIsCorrect) "Você acertou o código, parabéns!"
                            else "Código incorreto. Tente novamente.",
                            color = if (answerIsCorrect) Color(0xFF93C5FD) else Color(0xFFF87171),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (answerWasRevealed || (answerWasChecked && answerIsCorrect)) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                item.name,
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                (category?.emoji ?: "🔹") + " " + (category?.label ?: item.category),
                                color = accent,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                item.description,
                                color = Color(0xFFE2E8F0),
                                fontSize = 11.sp,
                                lineHeight = 16.sp
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onDrawAnother,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = accent),
                            border = BorderStroke(1.dp, accent),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                        ) {
                            Text("Próximo código", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = { onCopy(item.code) },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF17263B),
                                contentColor = Color(0xFFFCD34D)
                            ),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                        ) {
                            Text("📋", fontSize = 12.sp)
                            Spacer(Modifier.width(4.dp))
                            Text("Copiar código", color = Color(0xFFFCD34D), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
                    Text("Fechar", color = Color(0xFF94A3B8), fontWeight = FontWeight.Bold)
                }
                }
            }
        }
    }
}

@Composable
private fun PlatformSwipeSelector(
    isXbox360: Boolean,
    thumbProgress: Float,
    onPlatformChange: (Boolean) -> Unit,
    trackWidth: Dp,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val dragThreshold = with(density) { 38.dp.toPx() }
    var dragDistance by remember { mutableFloatStateOf(0f) }

    val thumbWidth = trackWidth / 2
    val progress = thumbProgress.coerceIn(0f, 1f)
    val thumbOffset = thumbWidth * progress
    val trackShape = RoundedCornerShape(999.dp)
    val thumbShape = RoundedCornerShape(999.dp)

    // O contêiner externo reserva espaço para o halo. O trilho interno tem
    // recorte próprio, portanto o brilho não é cortado pela borda do seletor.
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(trackWidth)
                .height(52.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val halfWidthPx = size.width / 2f
                val leftPx = halfWidthPx * progress
                val sideInset = 3.dp.toPx()
                val glowWidth = (halfWidthPx - sideInset * 2f).coerceAtLeast(0f)

                drawRoundRect(
                    color = Color(0x24FBBF24),
                    topLeft = Offset(leftPx + sideInset, 0f),
                    size = Size(glowWidth, size.height),
                    cornerRadius = CornerRadius(26.dp.toPx())
                )
                drawRoundRect(
                    color = Color(0x18FBBF24),
                    topLeft = Offset(leftPx + sideInset, 2.dp.toPx()),
                    size = Size(glowWidth, (size.height - 4.dp.toPx()).coerceAtLeast(0f)),
                    cornerRadius = CornerRadius(24.dp.toPx())
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .height(44.dp)
                    .clip(trackShape)
                    .background(Color(0xFF0F172A))
                    .border(1.dp, Color(0xFF334155), trackShape)
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { dragDistance = 0f },
                            onDragEnd = {
                                when {
                                    dragDistance > dragThreshold -> onPlatformChange(true)
                                    dragDistance < -dragThreshold -> onPlatformChange(false)
                                }
                                dragDistance = 0f
                            },
                            onDragCancel = { dragDistance = 0f },
                            onDrag = { change, amount ->
                                change.consume()
                                dragDistance += amount.x
                            }
                        )
                    }
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .offset(x = thumbOffset)
                        .width(thumbWidth)
                        .fillMaxHeight()
                        .padding(3.dp)
                        .clip(thumbShape)
                        .background(Color(0xFF334155))
                        .border(1.dp, Color(0x99FBBF24), thumbShape)
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(Color(0xFF334155))
                )

                Row(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { onPlatformChange(false) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "PS3",
                            color = Color(0xFF3B82F6),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { onPlatformChange(true) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "XBOX 360",
                            color = Color(0xFF22C55E),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }
        }
    }
}
@Composable
private fun ReleaseDatesDialog(
    games: List<LegoGame>,
    isXbox360Ui: Boolean,
    initialExpandedGameId: String?,
    totalRegions: Int,
    totalRegionalRecords: Int,
    onOpenSource: (String) -> Unit,
    onBackToResources: () -> Unit,
    onDismiss: () -> Unit
) {
    val dialogBackground = Color(0xFF0F172A)
    val panelBackground = Color(0xFF1E293B)
    val cardBackground = Color(0xFF111C30)
    val deepBackground = Color(0xFF020617)
    val borderColor = Color(0xFF334155)
    val accentColor = Color(0xFFFCD34D)
    val dateColor = Color(0xFF93C5FD)
    val selectedBorder = Color(0x80FBBF24)
    val orderedGames = remember(games) { games.sortedBy { it.releaseDate } }
    val expandedGames = remember(initialExpandedGameId) {
        mutableStateMapOf<String, Boolean>().apply {
            if (initialExpandedGameId != null) put(initialExpandedGameId, true)
        }
    }
    var selectedRegion by remember { mutableStateOf("Todos") }
    var regionMenuExpanded by remember { mutableStateOf(false) }
    val availableRegions = remember(games) {
        games.flatMap { it.regionalDates }
            .map { it.region.replace(Regex("\\s*\\([^)]*\\)$"), "") }
            .distinct()
            .sorted()
    }
    val visibleGames = remember(orderedGames, selectedRegion) {
        if (selectedRegion == "Todos") orderedGames
        else orderedGames.filter { game ->
            game.regionalDates.any { it.region.replace(Regex("\\s*\\([^)]*\\)$"), "") == selectedRegion }
        }
    }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)) {
        Surface(
            color = dialogBackground,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, borderColor),
            modifier = Modifier.fillMaxWidth().heightIn(max = 720.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(if (isXbox360Ui) "📅 DATAS DE LANÇAMENTO • XBOX 360" else "📅 DATAS DE LANÇAMENTO", color = accentColor, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                        Text(
                            if (isXbox360Ui) "${orderedGames.size} jogos • ${totalRegionalRecords} datas registradas para Xbox 360"
                            else "${orderedGames.size} jogos • ${totalRegions} países/regiões • ${totalRegionalRecords} datas registradas",
                            color = Color(0xFF94A3B8),
                            fontSize = 10.sp
                        )
                    }
                    ResourceBackButton(onClick = onBackToResources)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar datas de lançamento", tint = Color.White)
                    }
                }

                Text(
                    if (isXbox360Ui) "Datas referentes à edição Xbox 360 de cada jogo. Quando a fonte informa uma região específica, ela aparece na ficha; datas podem variar em outros países."
                    else "Ordem cronológica da biblioteca PlayStation 3. A ficha LEGO Star Wars II mostra a data da edição original PS2 Classics, não de um lançamento nativo de PS3.",
                    color = Color(0xFFCBD5E1),
                    fontSize = 10.sp,
                    lineHeight = 14.sp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Filtrar país/região:", color = Color(0xFFCBD5E1), fontSize = 10.sp)
                    Box {
                        TextButton(onClick = { regionMenuExpanded = true }) {
                            Text(selectedRegion, color = accentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text(" ▾", color = accentColor, fontSize = 11.sp)
                        }
                        DropdownMenu(
                            expanded = regionMenuExpanded,
                            onDismissRequest = { regionMenuExpanded = false },
                            modifier = Modifier.heightIn(max = 340.dp).background(panelBackground)
                        ) {
                            (listOf("Todos") + availableRegions).forEach { region ->
                                DropdownMenuItem(
                                    text = { Text(region, color = if (selectedRegion == region) accentColor else Color.White, fontSize = 12.sp) },
                                    onClick = {
                                        selectedRegion = region
                                        regionMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text("${visibleGames.size} jogos", color = Color(0xFF94A3B8), fontSize = 10.sp)
                }

                HorizontalDivider(color = borderColor)

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    visibleGames.forEachIndexed { index, game ->
                        val isExpanded = expandedGames[game.id] ?: false
                        val visibleRegionalDates = if (selectedRegion == "Todos") game.regionalDates else game.regionalDates.filter {
                            it.region.replace(Regex("\\s*\\([^)]*\\)$"), "") == selectedRegion
                        }

                        item(key = "release-game-${game.id}") {
                            Surface(
                                onClick = { expandedGames[game.id] = !isExpanded },
                                color = if (isExpanded) panelBackground else cardBackground,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, if (isExpanded) selectedBorder else borderColor),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        "${(index + 1).toString().padStart(2, '0')}.",
                                        color = accentColor,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(game.title, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        Text(
                                            "${formatReleaseDate(game.releaseDate)} • ${game.releaseRegion}",
                                            color = Color(0xFFCBD5E1),
                                            fontSize = 10.sp
                                        )
                                    }
                                    Surface(color = deepBackground, shape = RoundedCornerShape(999.dp)) {
                                        Text(
                                            game.regionalDates.size.toString(),
                                            color = dateColor,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    Text(if (isExpanded) "−" else "+", color = accentColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        if (isExpanded) {
                            item(key = "release-original-${game.id}") {
                                Text(
                                    when {
                                        isXbox360Ui -> "Lançamento da edição Xbox 360: ${formatReleaseDate(game.releaseDate)} • ${game.releaseRegion}"
                                        game.id == "lsw-2-ps2-classic" -> "Lançamento original da versão PS2: ${formatReleaseDate(game.releaseDate)} • ${game.releaseRegion}"
                                        else -> "Primeiro lançamento registrado para PS3: ${formatReleaseDate(game.releaseDate)} • ${game.releaseRegion}"
                                    },
                                    color = accentColor,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(start = 11.dp, top = 2.dp, bottom = 2.dp)
                                )
                            }

                            items(
                                visibleRegionalDates,
                                key = { release -> "release-${game.id}-${release.region}-${release.date}-${release.edition}" }
                            ) { release ->
                                Surface(
                                    color = deepBackground,
                                    shape = RoundedCornerShape(9.dp),
                                    border = BorderStroke(1.dp, borderColor),
                                    modifier = Modifier.fillMaxWidth().padding(start = 8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(release.region, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                            if (release.edition.isNotBlank()) {
                                                Text(release.edition, color = Color(0xFF94A3B8), fontSize = 9.sp)
                                            }
                                        }
                                        Text(
                                            formatReleaseDate(release.date),
                                            color = dateColor,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                if (release.sourceUrl.isNotBlank()) {
                                    TextButton(
                                        onClick = { onOpenSource(release.sourceUrl) },
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                                    ) {
                                        Text(
                                            "Fonte desta data: ${release.sourceName.ifBlank { "Consulta regional" }} ↗",
                                            color = dateColor,
                                            fontSize = 9.sp
                                        )
                                    }
                                }
                            }

                            if (game.releaseNote.isNotBlank()) {
                                item(key = "release-note-${game.id}") {
                                    Text(
                                        game.releaseNote,
                                        color = Color(0xFF94A3B8),
                                        fontSize = 10.sp,
                                        lineHeight = 14.sp,
                                        modifier = Modifier.padding(start = 10.dp, top = 3.dp)
                                    )
                                }
                            }

                            item(key = "release-source-${game.id}") {
                                TextButton(
                                    onClick = { onOpenSource(game.releaseSourceUrl) },
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        "Consultar fonte: ${game.releaseSourceName} ↗",
                                        color = dateColor,
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        }
                    }
                }

                Text(
                    if (isXbox360Ui) "Cada ficha inclui a fonte consultada. As datas são da edição Xbox 360 e podem variar conforme o país ou a distribuição física/digital."
                    else "Os dados mostram os países/regiões com datas encontradas nas fontes consultadas; não representam necessariamente todos os países do mundo.",
                    color = Color(0xFF64748B),
                    fontSize = 9.sp,
                    lineHeight = 13.sp
                )
            }
        }
    }
}

@Composable
private fun SavedAndUsedCodesDialog(
    games: List<LegoGame>,
    categories: List<CategoryInfo>,
    savedCodeKeys: Set<String>,
    usedCodeKeys: Set<String>,
    isXbox360Ui: Boolean,
    onCopy: (String) -> Unit,
    onRemoveSaved: (String) -> Unit,
    onToggleUsed: (String) -> Unit,
    onBackToResources: () -> Unit,
    onDismiss: () -> Unit
) {
    var showingUsed by remember { mutableStateOf(false) }
    val expandedGames = remember(games, showingUsed) { mutableStateMapOf<String, Boolean>() }
    val totalSaved = savedCodeKeys.size
    val totalUsed = usedCodeKeys.size
    val activeKeys = if (showingUsed) usedCodeKeys else savedCodeKeys
    val activeTotal = activeKeys.size
    val panel = Color(0xFF0F172A)
    val card = Color(0xFF111C30)
    val background = Color(0xFF020617)
    val border = Color(0xFF334155)
    val accent = Color(0xFFFCD34D)

    val tabWidth = 280.dp
    val tabThumbWidth = tabWidth / 2
    val tabThumbOffset by animateDpAsState(
        targetValue = if (showingUsed) tabThumbWidth else 0.dp,
        label = "saved-used-selector-thumb"
    )
    val density = LocalDensity.current
    val dragThreshold = with(density) { 38.dp.toPx() }
    var dragDistance by remember { mutableFloatStateOf(0f) }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)) {
        Surface(
            color = panel,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, border),
            modifier = Modifier.fillMaxWidth().heightIn(max = 680.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            if (isXbox360Ui) "📚 SALVOS E USADOS • XBOX 360" else "📚 SALVOS E USADOS • PS3",
                            color = accent, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            "$totalSaved salvos • $totalUsed usados • separados por jogo",
                            color = Color(0xFF94A3B8), fontSize = 10.sp
                        )
                    }
                    ResourceBackButton(onClick = onBackToResources)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar Salvos e Usados", tint = Color.White)
                    }
                }

                HorizontalDivider(color = border)

                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    // Mantém uma faixa externa para que o brilho dourado não seja cortado.
                    Box(
                        modifier = Modifier
                            .width(tabWidth)
                            .height(52.dp)
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val leftPx = tabThumbOffset.toPx() + 3.dp.toPx()
                            val glowWidth = (tabThumbWidth.toPx() - 6.dp.toPx()).coerceAtLeast(0f)
                            drawRoundRect(
                                color = Color(0x24FBBF24),
                                topLeft = Offset(leftPx, 0f),
                                size = Size(glowWidth, size.height),
                                cornerRadius = CornerRadius(26.dp.toPx())
                            )
                            drawRoundRect(
                                color = Color(0x18FBBF24),
                                topLeft = Offset(leftPx, 2.dp.toPx()),
                                size = Size(glowWidth, (size.height - 4.dp.toPx()).coerceAtLeast(0f)),
                                cornerRadius = CornerRadius(24.dp.toPx())
                            )
                        }

                        Box(
                            modifier = Modifier
                                .align(Alignment.Center)
                                .fillMaxWidth()
                                .height(44.dp)
                                .clip(RoundedCornerShape(999.dp))
                                .background(panel)
                                .border(1.dp, border, RoundedCornerShape(999.dp))
                                .pointerInput(Unit) {
                                    detectDragGestures(
                                        onDragStart = { dragDistance = 0f },
                                        onDragEnd = {
                                            when {
                                                dragDistance > dragThreshold -> showingUsed = true
                                                dragDistance < -dragThreshold -> showingUsed = false
                                            }
                                            dragDistance = 0f
                                        },
                                        onDragCancel = { dragDistance = 0f },
                                        onDrag = { change, amount ->
                                            change.consume()
                                            dragDistance += amount.x
                                        }
                                    )
                                }
                        ) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.CenterStart)
                                    .offset(x = tabThumbOffset)
                                    .width(tabThumbWidth)
                                    .fillMaxHeight()
                                    .padding(3.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(Color(0xFF39465A))
                                    .border(
                                        1.dp,
                                        Color(0x99FBBF24),
                                        RoundedCornerShape(999.dp)
                                    )
                            )

                            Box(
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .width(2.dp)
                                    .fillMaxHeight()
                                    .background(border)
                            )

                            Row(modifier = Modifier.fillMaxSize()) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .clickable { showingUsed = false },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "SALVOS",
                                        color = accent,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.5.sp
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .clickable { showingUsed = true },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "USADOS",
                                        color = accent,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.5.sp
                                    )
                                }
                            }
                        }
                    }
                }

                Text(
                    if (showingUsed) "$activeTotal código(s) marcado(s) como Usado na tela inicial"
                    else "$activeTotal código(s) adicionado(s) pelo botão Salvar",
                    color = Color(0xFF94A3B8),
                    fontSize = 10.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    games.forEach { game ->
                        val currentItems = game.items.filter { item ->
                            item.hasCodeActions && activeKeys.contains("${game.id}::${item.code}::${item.name}")
                        }
                        val isExpanded = expandedGames[game.id] ?: currentItems.isNotEmpty()

                        item(key = "${if (showingUsed) "used" else "saved"}-game-${game.id}") {
                            Surface(
                                onClick = { expandedGames[game.id] = !isExpanded },
                                color = if (isExpanded) card else background,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, if (isExpanded) accent else border),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                                ) {
                                    Text("🎮", fontSize = 17.sp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(game.title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                        Text(
                                            if (currentItems.isEmpty()) {
                                                if (showingUsed) "Nenhum código marcado como usado"
                                                else "Nenhum código salvo"
                                            } else {
                                                if (showingUsed) "${currentItems.size} código(s) usado(s)"
                                                else "${currentItems.size} código(s) salvo(s)"
                                            },
                                            color = Color(0xFF94A3B8), fontSize = 10.sp
                                        )
                                    }
                                    Surface(color = background, shape = RoundedCornerShape(999.dp)) {
                                        Text(
                                            currentItems.size.toString(),
                                            color = accent,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                        )
                                    }
                                    Text(if (isExpanded) "−" else "+", color = accent, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        if (isExpanded && currentItems.isEmpty()) {
                            item(key = "${if (showingUsed) "used" else "saved"}-empty-${game.id}") {
                                Text(
                                    if (showingUsed) "Nenhum código deste jogo foi marcado como usado."
                                    else "Nenhum código deste jogo foi salvo ainda.",
                                    color = Color(0xFF64748B), fontSize = 11.sp,
                                    modifier = Modifier.padding(start = 12.dp, top = 2.dp, bottom = 7.dp)
                                )
                            }
                        } else if (isExpanded) {
                            items(
                                currentItems,
                                key = { item -> "${if (showingUsed) "used" else "saved"}-${game.id}::${item.code}::${item.name}" }
                            ) { item ->
                                val itemKey = "${game.id}::${item.code}::${item.name}"
                                val category = categories.firstOrNull { it.id == item.category }
                                Surface(
                                    color = background,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, border),
                                    modifier = Modifier.fillMaxWidth().padding(start = 8.dp)
                                ) {
                                    Column(modifier = Modifier.padding(11.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(item.name, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                        Row(horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Surface(color = card, shape = RoundedCornerShape(7.dp)) {
                                                Text(
                                                    item.code,
                                                    color = accent,
                                                    fontFamily = FontFamily.Monospace,
                                                    fontSize = 13.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                                )
                                            }
                                            Surface(color = card, shape = RoundedCornerShape(999.dp)) {
                                                Text(
                                                    if (category == null) item.category else "${category.emoji} ${category.label}",
                                                    color = Color(0xFFCBD5E1), fontSize = 10.sp, fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                )
                                            }
                                        }
                                        Text(item.description, color = Color(0xFFCBD5E1), fontSize = 11.sp, lineHeight = 16.sp)
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.End,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            TextButton(
                                                onClick = { onCopy(item.code) },
                                                colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFFCD34D))
                                            ) {
                                                Text("📋", fontSize = 12.sp)
                                                Spacer(Modifier.width(4.dp))
                                                Text(
                                                    if (item.isButtonSequence) "Copiar combinação" else "Copiar",
                                                    color = Color(0xFFFCD34D),
                                                    fontSize = 11.sp
                                                )
                                            }
                                            TextButton(
                                                onClick = {
                                                    if (showingUsed) onToggleUsed(itemKey) else onRemoveSaved(itemKey)
                                                }
                                            ) {
                                                Text(
                                                    if (showingUsed) "Desmarcar Usado" else "Remover",
                                                    color = Color(0xFFFCA5A5),
                                                    fontSize = 11.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Text(
                    if (showingUsed) "A aba Usados mostra os códigos marcados como Usado na tela inicial. Desmarcar aqui também atualiza essa marcação."
                    else "A aba Salvos contém somente os códigos adicionados pelo botão Salvar. Ela é independente da marcação Usado.",
                    color = Color(0xFF94A3B8), fontSize = 10.sp, lineHeight = 14.sp
                )
            }
        }
    }
}


@Composable
private fun LegoCoverImage(
    game: LegoGame,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    onClick: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val coverBitmap by produceState<androidx.compose.ui.graphics.ImageBitmap?>(
        initialValue = null,
        key1 = game.coverAsset
    ) {
        value = withContext(Dispatchers.IO) {
            runCatching {
                context.assets.open(game.coverAsset).use { input ->
                    BitmapFactory.decodeStream(input)?.asImageBitmap()
                }
            }.getOrNull()
        }
    }

    // Recorta a imagem no próprio limite para não deixar filetes abertos
    // nem revelar a cor da superfície anterior durante a ampliação.
    val clippedCoverModifier = modifier
        .clip(RoundedCornerShape(8.dp))
        .background(Color(0xFF020617))
    val coverModifier = if (onClick != null) {
        clippedCoverModifier.clickable { onClick.invoke() }
    } else {
        clippedCoverModifier
    }

    if (coverBitmap != null) {
        Image(
            bitmap = coverBitmap!!,
            contentDescription = "Capa completa de ${game.title}",
            modifier = coverModifier,
            contentScale = contentScale
        )
    } else {
        Box(
            modifier = coverModifier
                .background(Color(0xFF020617))
                .clip(RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(22.dp),
                color = Color(0xFF64748B),
                strokeWidth = 2.dp
            )
        }
    }
}

@Composable
private fun CodeSafetyWarningDialog(
    isXbox360Ui: Boolean,
    onBackToResources: () -> Unit,
    onDismiss: () -> Unit
) {
    val gameNotes = if (isXbox360Ui) {
        listOf(
            "01 • LEGO Star Wars: The Complete Saga — a lista de senhas é compartilhada entre Xbox 360, PS3, PC e Wii; efeito em conquistas Xbox não verificado individualmente.",
            "02 • LEGO Indiana Jones: The Original Adventures — há 59 códigos Xbox 360 de personagens. Personagens liberados precisam ser comprados com Studs; faça backup do save antes de testar.",
            "03 • LEGO Batman: The Videogame — lista de códigos compartilhada PC/Xbox 360; efeito em conquistas não confirmado.",
            "04 • LEGO Rock Band — não possui sistema convencional de códigos digitáveis; desbloqueios dependem do World Tour.",
            "05 • LEGO Indiana Jones 2 — fonte multiplataforma lista a mesma coleção de códigos para Xbox 360, PS3 e PC.",
            "06 • LEGO Harry Potter: Years 1–4 — há códigos Xbox para Gold Bricks, feitiços e vantagens; o detector de Gold Brick não concede um bloco.",
            "07 • LEGO Star Wars III: The Clone Wars — lista de códigos compartilhada entre Xbox 360, PS3 e Wii; evite invencibilidade em desafios até confirmar o efeito.",
            "08 • LEGO Pirates of the Caribbean — a fonte confirma 20 códigos de personagens para Xbox 360; não foi confirmado que o autosave seja desativado.",
            "09 • LEGO Harry Potter: Years 5–7 — algumas senhas Xbox são diferentes das variantes PS3/PC; use a biblioteca Xbox.",
            "10 • LEGO Batman 2: DC Super Heroes — códigos específicos de Xbox 360 estão cadastrados; efeito em conquistas não confirmado individualmente.",
            "11 • LEGO The Lord of the Rings — há 35 códigos Xbox 360 de personagens, extras e vantagens. Há relato de glitch com o Red Brick Invincibility na luta Gollum em Mount Doom; evite ativá-lo nesse confronto.",
            "12 • LEGO Marvel Super Heroes — a biblioteca contém a lista Xbox 360 específica; não há verificação individual do efeito em conquistas.",
            "13 • The LEGO Movie Videogame — códigos comuns têm 6 caracteres; os promocionais de conjuntos podem ter 8 e usam a caixa de Bricksburg.",
            "14 • LEGO The Hobbit — códigos cadastrados a partir da página específica de Xbox 360; recomenda-se fazer cópia do save antes de testar.",
            "15 • LEGO Batman 3: Beyond Gotham — 25 códigos confirmados para Xbox 360/PS3/PC; efeito em conquistas não foi confirmado em todos os casos.",
            "16 • LEGO Jurassic World — use a lista de códigos Xbox; Red Bricks e Amber Bricks são coletáveis diferentes.",
            "17 • LEGO Dimensions — somente seis sequências digitáveis Xbox 360 foram confirmadas nesta base.",
            "18 • LEGO Marvel's Avengers — a lista Xbox 360 possui senhas próprias de personagens, veículos e Red Bricks.",
            "19 • LEGO Star Wars: The Force Awakens — FN-2187 sem capacete usa BA3MV3 no Xbox 360; a variante PS3 não deve ser presumida equivalente.",
            "20 • BIONICLE Heroes — usa combinações de botões, não códigos alfanuméricos. A invencibilidade é limitada a missões/áreas específicas.",
            "21 • LEGO Star Wars II: The Original Trilogy — esta é a edição nativa Xbox 360, separada da versão PS2 Classic da biblioteca PS3."
        )
    } else {
        listOf(
            "01 • LEGO Star Wars: The Complete Saga — efeito dos códigos nos troféus PS3 não confirmado por fonte específica confiável.",
            "02 • LEGO Indiana Jones: The Original Adventures — efeito dos códigos nos troféus não confirmado.",
            "03 • LEGO Batman: The Videogame — efeito dos códigos nos troféus não confirmado.",
            "04 • LEGO Rock Band — não possui sistema tradicional de códigos digitáveis; desbloqueios vêm da progressão.",
            "05 • LEGO Indiana Jones 2 — guia de troféus informa que códigos não desativam troféus.",
            "06 • LEGO Harry Potter: Years 1–4 — códigos não desativam troféus. Algumas alterações só são gravadas após uma ação de progresso.",
            "07 • LEGO Star Wars III: The Clone Wars — somente a invencibilidade pode bloquear o troféu “The Force is With You” na fase indicada.",
            "08 • LEGO Pirates of the Caribbean — invencibilidade impede o troféu “The Best Pirate in the Business”.",
            "09 • LEGO Harry Potter: Years 5–7 — códigos não anulam troféus nem 100%; marcadores/ícones de tijolos vermelhos podem ficar visualmente incorretos.",
            "10 • LEGO Batman 2: DC Super Heroes — guia de troféus informa que códigos não desativam troféus.",
            "11 • LEGO The Lord of the Rings — guia informa que códigos não desativam troféus. Há relatos de falhas de colecionáveis ligadas a salvar/sair durante fases, não comprovadamente aos códigos.",
            "12 • LEGO Marvel Super Heroes — guia de troféus informa que códigos não desativam troféus.",
            "13 • The LEGO Movie Videogame — guia de troféus informa que códigos não desativam troféus.",
            "14 • LEGO The Hobbit — efeito dos códigos nos troféus PS3 não confirmado por fonte específica confiável.",
            "15 • LEGO Batman 3: Beyond Gotham — códigos não desativam troféus, mas há relato de personagem liberado por código causar erro em estatísticas/colecionáveis e impedir o registro de um bloco dourado.",
            "16 • LEGO Jurassic World — tijolos vermelhos por código não desativam troféus; o contador do tijolo ainda pode exigir coleta normal para completar o registro.",
            "17 • LEGO Dimensions — guia de troféus informa que códigos de tijolos vermelhos não desativam troféus.",
            "18 • LEGO Marvel's Avengers — guia de troféus informa que tijolos vermelhos não desativam troféus.",
            "19 • LEGO Star Wars: The Force Awakens — guia de troféus informa que tijolos vermelhos não desativam troféus.",
            "20 • LEGO Star Wars II: The Original Trilogy — ficha referente à versão PS2 Classics/emulada. Não é um lançamento nativo de PS3; não presuma compatibilidade com troféus PS3."
        )
    }
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val dialogMaxHeight = (screenHeight * 0.84f).coerceAtMost(640.dp).coerceAtLeast(320.dp)
    val panel = Color(0xFF0F172A)
    val border = Color(0xFF334155)
    val accent = Color(0xFFFCD34D)
    val subPanel = Color(0xFF172554)
    val highlight = Color(0xFF172554)

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)) {
        Surface(
            color = panel,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, accent),
            modifier = Modifier.fillMaxWidth().heightIn(max = dialogMaxHeight)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().heightIn(max = dialogMaxHeight).padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        if (isXbox360Ui) "⚠️ AVISO • CONQUISTAS XBOX" else "⚠️ AVISO • TROFÉUS PS3",
                        color = accent, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.weight(1f)
                    )
                    ResourceBackButton(onClick = onBackToResources)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar aviso", tint = Color.White)
                    }
                }

                Text(
                    if (isXbox360Ui)
                        "Os códigos não têm o mesmo efeito em todos os jogos Xbox 360. Não há comprovação geral de que senhas desliguem conquistas ou o salvamento automático; possíveis efeitos específicos devem ser avaliados jogo a jogo."
                    else
                        "Os códigos não têm o mesmo efeito em todos os jogos PS3. Na maioria dos títulos pesquisados, eles não desativam troféus, mas códigos específicos podem impedir um troféu ou causar inconsistências em contadores e coletáveis.",
                    color = Color(0xFFE2E8F0), fontSize = 11.sp, lineHeight = 15.sp
                )

                Surface(color = highlight, shape = RoundedCornerShape(10.dp)) {
                    Column(modifier = Modifier.padding(9.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("SALVAMENTO AUTOMÁTICO", color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(
                            if (isXbox360Ui)
                                "Não há evidência de que inserir códigos desligue o salvamento automático dos 21 jogos Xbox 360. Algumas alterações podem só ser gravadas após concluir uma fase, comprar algo ou realizar outra ação."
                            else
                                "Não há evidência de que inserir códigos desligue o salvamento automático dos 20 jogos da biblioteca PS3. Algumas alterações só são gravadas após concluir uma fase, comprar algo ou realizar outra ação.",
                            color = Color(0xFFDBEAFE), fontSize = 10.sp, lineHeight = 14.sp
                        )
                    }
                }

                Text(
                    if (isXbox360Ui) "O QUE A PESQUISA ENCONTROU NOS 21 JOGOS" else "O QUE A PESQUISA ENCONTROU NOS 20 JOGOS",
                    color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold
                )

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    items(gameNotes) { note ->
                        Text(note, color = Color(0xFFCBD5E1), fontSize = 10.sp, lineHeight = 14.sp)
                        HorizontalDivider(color = border)
                    }
                }

                Text(
                    if (isXbox360Ui)
                        "Recomendação: faça backup do save no armazenamento do Xbox antes de testar combinações ou senhas. Em BIONICLE Heroes, algumas invencibilidades valem apenas em missões específicas."
                    else
                        "Recomendação: salve manualmente antes de testar códigos e faça uma cópia do save pelo menu do PS3 quando possível. Evite invencibilidade em desafios de troféu.",
                    color = Color(0xFF94A3B8), fontSize = 9.sp, lineHeight = 13.sp
                )

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 9.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accent,
                        contentColor = Color(0xFF111827)
                    )
                ) {
                    Text("Entendi", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
