package com.legops3.codigos

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import org.json.JSONObject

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
    val description: String
) {
    val isDigitavel: Boolean
        get() = DIGITABLE_CODE_REGEX.matches(code.trim())
}

data class LegoGame(
    val id: String,
    val title: String,
    val year: Int,
    val cover: String,
    val coverFallback: String,
    val howTo: String,
    val note: String,
    val items: List<CodeItem>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Tela imersiva nativa, respeitando a área segura do recorte da câmera.
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.attributes = window.attributes.apply {
                layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_DEFAULT
            }
        }
        hideSystemBars()

        val (categories, games) = loadOfflineData(this)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Color(0xFF020617),
                    surface = Color(0xFF0F172A),
                    primary = Color(0xFFFBBF24),
                    onPrimary = Color(0xFF020617),
                    onBackground = Color(0xFFF1F5F9),
                    onSurface = Color(0xFFF1F5F9)
                )
            ) {
                LegoCodesApp(categories = categories, games = games)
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

    private fun loadOfflineData(context: Context): Pair<List<CategoryInfo>, List<LegoGame>> {
        val raw = context.assets.open("games_data.json").bufferedReader().use { it.readText() }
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
                val itemsJson = g.getJSONArray("items")
                val items = buildList {
                    for (j in 0 until itemsJson.length()) {
                        val arr = itemsJson.getJSONArray(j)
                        add(
                            CodeItem(
                                category = arr.getString(0),
                                name = arr.getString(1),
                                code = arr.getString(2),
                                description = arr.getString(3)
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
                        howTo = g.getString("howTo"),
                        note = g.optString("note", ""),
                        items = items
                    )
                )
            }
        }
        return categories to games
    }
}

@Composable
private fun Ps3ConsoleArtwork(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val consoleBitmap = remember(context) {
        val source = BitmapFactory.decodeResource(context.resources, R.drawable.ps3_superslim_console)
        val bitmap = source.copy(Bitmap.Config.ARGB_8888, true)
        source.recycle()

        val width = bitmap.width
        val height = bitmap.height
        val pixels = IntArray(width * height)
        bitmap.getPixels(pixels, 0, width, 0, 0, width, height)
        val backgroundMask = BooleanArray(pixels.size)
        val queue = IntArray(pixels.size)
        var queueStart = 0
        var queueEnd = 0

        fun isWhiteBackdrop(pixel: Int): Boolean {
            val red = android.graphics.Color.red(pixel)
            val green = android.graphics.Color.green(pixel)
            val blue = android.graphics.Color.blue(pixel)
            val brightest = maxOf(red, green, blue)
            val darkest = minOf(red, green, blue)
            return darkest >= 218 && brightest - darkest <= 32
        }

        fun enqueueIfBackdrop(index: Int) {
            if (!backgroundMask[index] && isWhiteBackdrop(pixels[index])) {
                backgroundMask[index] = true
                queue[queueEnd++] = index
            }
        }

        // Começa pelas bordas e percorre somente o fundo branco conectado.
        for (x in 0 until width) {
            enqueueIfBackdrop(x)
            enqueueIfBackdrop((height - 1) * width + x)
        }
        for (y in 0 until height) {
            enqueueIfBackdrop(y * width)
            enqueueIfBackdrop(y * width + width - 1)
        }

        while (queueStart < queueEnd) {
            val index = queue[queueStart++]
            val x = index % width
            val y = index / width
            if (x > 0) enqueueIfBackdrop(index - 1)
            if (x < width - 1) enqueueIfBackdrop(index + 1)
            if (y > 0) enqueueIfBackdrop(index - width)
            if (y < height - 1) enqueueIfBackdrop(index + width)
        }

        val appBlue = android.graphics.Color.rgb(2, 6, 23)
        for (index in pixels.indices) {
            if (backgroundMask[index]) pixels[index] = appBlue
        }
        bitmap.setPixels(pixels, 0, width, 0, 0, width, height)
        bitmap.asImageBitmap()
    }

    Image(
        bitmap = consoleBitmap,
        contentDescription = "Console PlayStation 3 Super Slim",
        modifier = modifier,
        contentScale = ContentScale.Fit
    )
}

@Composable
private fun CodesInventorySummary(categories: List<CategoryInfo>, games: List<LegoGame>) {
    val allItems = games.flatMap { it.items }
    val codeEntries = allItems.filter { it.isDigitavel }
    val specialEntries = allItems.filterNot { it.isDigitavel }
    val uniqueSequencesAcrossGames = games.sumOf { game ->
        game.items.filter { it.isDigitavel }
            .map { it.code.trim().uppercase() }
            .distinct()
            .size
    }
    val categoryTotals = codeEntries.groupingBy { it.category }.eachCount()
    val totalRepeatedUnlockEntries = codeEntries.size - uniqueSequencesAcrossGames

    Surface(
        color = Color(0xFF0F172A),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0x66FBBF24)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                "RESUMO DOS 19 JOGOS",
                color = Color(0xFFFCD34D),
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
                    Text("entradas com código", color = Color(0xFF94A3B8), fontSize = 10.sp)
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

            HorizontalDivider(color = Color(0xFF334155))
            Text("TOTAL POR CATEGORIA", color = Color(0xFFFCD34D), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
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

            HorizontalDivider(color = Color(0xFF334155))
            Text("TOTAL POR JOGO", color = Color(0xFFFCD34D), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            games.forEachIndexed { index, game ->
                val gameCodes = game.items.filter { it.isDigitavel }
                val uniqueGameSequences = gameCodes.map { it.code.trim().uppercase() }.distinct().size
                val gameSpecials = game.items.count { !it.isDigitavel }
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
                            "${gameCodes.size} códigos",
                            color = Color(0xFFFCD34D),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        if (uniqueGameSequences < gameCodes.size) {
                            Text(
                                "${uniqueGameSequences} sequências únicas",
                                color = Color(0xFF94A3B8),
                                fontSize = 9.sp
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = Color(0xFF334155))
            Text(
                "As contagens incluem códigos principais e variantes encontrados em fontes diferentes. Variantes do mesmo efeito são listadas separadamente; uma sequência que libera mais de um item conta como uma sequência única.",
                color = Color(0xFF94A3B8),
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
            Text(
                "$totalRepeatedUnlockEntries entradas compartilham sequência com outro item no mesmo jogo. Os códigos alternativos ainda precisam de teste no console PS3.",
                color = Color(0xFF94A3B8),
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
        }
    }
}

@Composable
fun LegoCodesApp(categories: List<CategoryInfo>, games: List<LegoGame>) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("lego_ps3_native_prefs", Context.MODE_PRIVATE) }

    var selectedGameId by remember {
        mutableStateOf(prefs.getString("selectedGameId", games.firstOrNull()?.id ?: "all") ?: "all")
    }
    var searchScope by remember {
        mutableStateOf(prefs.getString("searchScope", "game") ?: "game")
    }
    var activeCategory by remember {
        mutableStateOf(prefs.getString("activeCategory", "all") ?: "all")
    }
    var searchQuery by remember {
        mutableStateOf(prefs.getString("searchQuery", "") ?: "")
    }
    var menuFilter by remember {
        mutableStateOf(prefs.getString("menuFilter", "") ?: "")
    }
    var selectedCoverGame by remember { mutableStateOf<LegoGame?>(null) }

    LaunchedEffect(selectedGameId, searchScope, activeCategory, searchQuery, menuFilter) {
        prefs.edit()
            .putString("selectedGameId", selectedGameId)
            .putString("searchScope", searchScope)
            .putString("activeCategory", activeCategory)
            .putString("searchQuery", searchQuery)
            .putString("menuFilter", menuFilter)
            .apply()
    }

    val usedCodes = remember {
        mutableStateMapOf<String, Boolean>().apply {
            prefs.getStringSet("usedCodes", emptySet())?.forEach { put(it, true) }
        }
    }

    fun toggleUsed(key: String) {
        if (usedCodes[key] == true) usedCodes.remove(key) else usedCodes[key] = true
        prefs.edit().putStringSet("usedCodes", usedCodes.keys.toSet()).apply()
    }

    val totalCodes = remember(games) {
        games.sumOf { game -> game.items.count { it.isDigitavel } }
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

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState(
        initialFirstVisibleItemIndex = prefs.getInt("mainListIndex", 0).coerceAtLeast(0),
        initialFirstVisibleItemScrollOffset = prefs.getInt("mainListOffset", 0).coerceAtLeast(0)
    )

    LaunchedEffect(listState) {
        snapshotFlow {
            listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset
        }.collect { (index, offset) ->
            prefs.edit()
                .putInt("mainListIndex", index)
                .putInt("mainListOffset", offset)
                .apply()
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xFF0F172A),
                modifier = Modifier.width(310.dp).fillMaxHeight()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.displayCutout.union(WindowInsets.statusBars))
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
                            Text(
                                text = "🎮 19 JOGOS LEGO (PS3)",
                                color = Color(0xFFFBBF24),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            IconButton(
                                onClick = { scope.launch { drawerState.close() } },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(Icons.Default.Close, contentDescription = "Fechar", tint = Color(0xFF94A3B8))
                            }
                        }
                        Surface(
                            color = Color(0x2610B981),
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.dp, Color(0x6610B981))
                        ) {
                            Text(
                                text = "$usedCount/$totalCodes usados ($usedPct%)",
                                color = Color(0xFF6EE7B7),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    HorizontalDivider(color = Color(0xFF1E293B))

                    OutlinedTextField(
                        value = menuFilter,
                        onValueChange = { menuFilter = it },
                        placeholder = { Text("Filtrar jogo no menu...", fontSize = 13.sp, color = Color(0xFF64748B)) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFFBBF24),
                            unfocusedBorderColor = Color(0xFF334155),
                            focusedContainerColor = Color(0xFF020617),
                            unfocusedContainerColor = Color(0xFF020617)
                        )
                    )

                    HorizontalDivider(color = Color(0xFF1E293B))

                    val filteredGames = remember(menuFilter, games) {
                        val q = menuFilter.trim().lowercase()
                        games.filter { q.isEmpty() || it.title.lowercase().contains(q) || it.year.toString().contains(q) }
                    }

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
                                    color = if (isAll) Color(0x33FBBF24) else Color(0x801E293B),
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, if (isAll) Color(0xFFFBBF24) else Color(0xFF334155)),
                                    modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text("📚 Todos os Jogos", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                                            Text("Ordem cronológica (2007–2016)", color = if (isAll) Color(0xFFFCD34D) else Color(0xFF94A3B8), fontSize = 11.sp)
                                        }
                                        Badge(containerColor = if (isAll) Color(0xFFFBBF24) else Color(0xFF1E293B)) {
                                            Text("$totalCodes", color = if (isAll) Color(0xFF020617) else Color(0xFFCBD5E1), fontWeight = FontWeight.Bold)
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
                                            color = if (isSelected) Color(0xFFFCD34D) else Color(0xFF64748B),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = game.title,
                                            color = if (isSelected) Color.White else Color(0xFFCBD5E1),
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                    Surface(
                                        color = if (isSelected) Color(0xFFFBBF24) else Color(0xFF1E293B),
                                        shape = RoundedCornerShape(999.dp)
                                    ) {
                                        Text(
                                            text = countText,
                                            color = if (isSelected) Color(0xFF020617) else Color(0xFF94A3B8),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    ) {
        Scaffold(
            containerColor = Color(0xFF020617),
            topBar = {
                Surface(
                    color = Color(0xF20F172A),
                    border = BorderStroke(1.dp, Color(0xFF1E293B))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.displayCutout.union(WindowInsets.statusBars))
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
                                onClick = { scope.launch { drawerState.open() } },
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFF1E293B))
                                    .border(1.dp, Color(0xFF334155), RoundedCornerShape(10.dp))
                            ) {
                                Icon(Icons.Default.Menu, contentDescription = "Abrir menu", tint = Color(0xFFFBBF24))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Códigos LEGO — PS3",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "19 jogos • 100% Offline • Nativo",
                                    color = Color(0xFF94A3B8),
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        Surface(
                            color = Color(0xFF1E293B),
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.dp, Color(0xFF334155))
                        ) {
                            Text(
                                text = "$totalCodes códigos",
                                color = Color(0xFFCBD5E1),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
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
                            item.name.lowercase().contains(q) ||
                            item.code.lowercase().contains(q) ||
                            item.description.lowercase().contains(q) ||
                            (isAllMode && (g.title.lowercase().contains(q) || g.year.toString().contains(q)))
                    }
                    g to filtered
                }
            }
            // The original app keeps category counts based on the search term,
            // even while one category chip is selected.
            val categoryCounts = remember(queryMatchedGames) {
                queryMatchedGames.flatMap { it.second }
                    .filter { it.isDigitavel }
                    .groupingBy { it.category }
                    .eachCount()
            }
            val totalMatchedItems = categoryCounts.values.sum()
            val visibleGames = remember(queryMatchedGames, activeCategory, isAllMode) {
                queryMatchedGames.mapNotNull { (game, matchedItems) ->
                    val filtered = if (activeCategory == "all") {
                        matchedItems
                    } else {
                        matchedItems.filter { it.isDigitavel && it.category == activeCategory }
                    }
                    if (filtered.isEmpty() && isAllMode) null else game to filtered
                }
            }
            val totalVisibleRecords = visibleGames.sumOf { it.second.size }
            val totalVisibleItems = visibleGames.sumOf { (_, items) -> items.count { it.isDigitavel } }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp)
            ) {
                // Identidade visual nativa: logos transparentes e console sobre o azul do app.
                item(key = "brand-hero") {
                    Surface(
                        color = Color(0xFF0F172A),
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
                                Image(
                                    painter = painterResource(id = R.drawable.playstation_3_logo),
                                    contentDescription = "Logo PS3",
                                    modifier = Modifier
                                        .width(76.dp)
                                        .height(34.dp),
                                    contentScale = ContentScale.Fit,
                                    colorFilter = ColorFilter.tint(Color(0xFFF1F5F9))
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Image(
                                    painter = painterResource(id = R.drawable.playstation_3_wordmark),
                                    contentDescription = "Logotipo escrito PlayStation 3",
                                    modifier = Modifier
                                        .width(130.dp)
                                        .height(28.dp),
                                    contentScale = ContentScale.Fit,
                                    colorFilter = ColorFilter.tint(Color(0xFFF1F5F9))
                                )
                            }

                            Surface(
                                color = Color(0xFF020617),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Ps3ConsoleArtwork(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(132.dp)
                                        .padding(6.dp)
                                )
                            }

                            Text(
                                text = "19 JOGOS LEGO PARA PLAYSTATION 3",
                                color = Color(0xFFFCD34D),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }

                // Search & Scope + Categories
                item {
                    Surface(
                        color = Color(0xFF0F172A),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color(0xFF1E293B))
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF94A3B8)) },
                                trailingIcon = {
                                    if (searchQuery.isNotEmpty()) {
                                        IconButton(onClick = { searchQuery = "" }) {
                                            Icon(Icons.Default.Close, contentDescription = "Limpar", tint = Color(0xFF94A3B8))
                                        }
                                    }
                                },
                                placeholder = { Text("Buscar personagem, veículo, vantagem ou código...", fontSize = 13.sp, color = Color(0xFF64748B)) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFFFBBF24),
                                    unfocusedBorderColor = Color(0xFF334155),
                                    focusedContainerColor = Color(0xFF020617),
                                    unfocusedContainerColor = Color(0xFF020617)
                                )
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = !isAllMode,
                                    onClick = {
                                        if (selectedGameId == "all") selectedGameId = games.first().id
                                        searchScope = "game"
                                    },
                                    label = { Text("Neste jogo", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                                )
                                FilterChip(
                                    selected = isAllMode,
                                    onClick = { searchScope = "all" },
                                    label = { Text("Todos os 19 jogos", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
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
                            color = Color(0xFF0F172A),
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
                                    color = Color(0xFFFBBF24),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    "Todos os 19 Jogos LEGO de PlayStation 3",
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
                        CodesInventorySummary(categories = categories, games = games)
                    }
                }

                if (totalVisibleRecords == 0) {
                    item(key = "no-results") {
                        Surface(
                            color = Color(0xFF0F172A),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, Color(0xFF334155)),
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
                visibleGames.forEach { (game, itemsForGame) ->
                    item(key = "header-${game.id}") {
                        val idx = games.indexOfFirst { it.id == game.id } + 1
                        Surface(
                            color = Color(0xFF0F172A),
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
                                            color = Color(0xFFFBBF24),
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
                                        color = Color(0xFF1E293B),
                                        shape = RoundedCornerShape(999.dp),
                                        border = BorderStroke(1.dp, Color(0xFF334155))
                                    ) {
                                        val gameCodeCount = if (isAllMode) {
                                            itemsForGame.count { it.isDigitavel }
                                        } else {
                                            game.items.count { it.isDigitavel }
                                        }
                                        Text(
                                            if (gameCodeCount == 0) "Sem códigos" else "${gameCodeCount} códigos",
                                            color = Color(0xFFFCD34D),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                                Surface(
                                    color = Color(0xB3020617),
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, Color(0xFF1E293B))
                                ) {
                                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text("🕹️ COMO INSERIR CÓDIGOS NO PS3", color = Color(0xFFFCD34D), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        Text(game.howTo, color = Color(0xFFCBD5E1), fontSize = 12.sp, lineHeight = 18.sp)
                                        if (game.note.isNotEmpty()) {
                                            Text("💡 ${game.note}", color = Color(0xFF94A3B8), fontSize = 11.sp, lineHeight = 16.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    categories.forEach { category ->
                        val categoryItems = itemsForGame.filter { it.category == category.id }
                        if (categoryItems.isNotEmpty()) {
                            item(key = "category-${game.id}-${category.id}") {
                                Surface(
                                    color = Color(0xFF0F172A),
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
                                            color = Color(0xFF1E293B),
                                            shape = RoundedCornerShape(999.dp),
                                            border = BorderStroke(1.dp, Color(0xFF334155))
                                        ) {
                                            Text(
                                                "${categoryItems.size}",
                                                color = Color(0xFFFCD34D),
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
                                key = { "${game.id}::${it.code}::${it.name}" }
                            ) { item ->
                                val key = "${game.id}::${item.code}::${item.name}"
                                val isUsed = usedCodes[key] == true

                                Surface(
                                    color = if (isUsed) Color(0x33022C22) else Color(0xFF0F172A),
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, if (isUsed) Color(0x6610B981) else Color(0xFF1E293B)),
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
                                                    color = Color(0xFF1E293B),
                                                    shape = RoundedCornerShape(999.dp),
                                                    border = BorderStroke(1.dp, Color(0xFF334155))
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
                                                        colors = CheckboxDefaults.colors(checkedColor = Color(0xFF10B981))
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

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Surface(
                                                color = Color(0xFF020617),
                                                shape = RoundedCornerShape(8.dp),
                                                border = BorderStroke(1.dp, Color(0xFF334155))
                                            ) {
                                                Text(
                                                    text = if (item.isDigitavel) item.code else "Desbloqueio especial • sem código",
                                                    color = if (item.isDigitavel) Color(0xFFFCD34D) else Color(0xFF94A3B8),
                                                    fontFamily = if (item.isDigitavel) FontFamily.Monospace else FontFamily.Default,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = if (item.isDigitavel) 15.sp else 10.sp,
                                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                                )
                                            }

                                            if (item.isDigitavel) {
                                                Button(
                                                    onClick = {
                                                        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                                        cm.setPrimaryClip(ClipData.newPlainText("LEGO Code", item.code))
                                                        Toast.makeText(context, "Código ${item.code} copiado!", Toast.LENGTH_SHORT).show()
                                                    },
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor = Color(0xFF1E293B),
                                                        contentColor = Color(0xFFE2E8F0)
                                                    ),
                                                    shape = RoundedCornerShape(8.dp),
                                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                                ) {
                                                    Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(14.dp))
                                                    Spacer(Modifier.width(6.dp))
                                                    Text("Copiar", fontSize = 12.sp, fontWeight = FontWeight.Bold)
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
    }

    selectedCoverGame?.let { game ->
        Dialog(onDismissRequest = { selectedCoverGame = null }) {
            Surface(
                color = Color(0xFF0F172A),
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
                    LegoCoverImage(
                        game = game,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 520.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }
    }
}


@Composable
private fun LegoCoverImage(
    game: LegoGame,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    onClick: (() -> Unit)? = null
) {
    var useFallback by remember(game.id) { mutableStateOf(false) }
    val imageUrl = if (useFallback && game.coverFallback.isNotBlank()) {
        game.coverFallback
    } else {
        game.cover
    }

    AsyncImage(
        model = imageUrl,
        contentDescription = "Capa de ${game.title}",
        modifier = if (onClick != null) {
            modifier.clickable { onClick.invoke() }
        } else {
            modifier
        },
        contentScale = contentScale,
        onError = {
            if (!useFallback && game.coverFallback.isNotBlank()) {
                useFallback = true
            }
        }
    )
}
