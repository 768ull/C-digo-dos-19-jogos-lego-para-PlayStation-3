package br.com.henriquepereira.lego19

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

private data class LegoGame(val title: String, val year: String, val universe: String)

class MainActivity : Activity() {
    private val games = listOf(
        LegoGame("LEGO Batman: The Videogame", "2008", "DC Comics"),
        LegoGame("LEGO Batman 2: DC Super Heroes", "2012", "DC Comics"),
        LegoGame("LEGO Batman 3: Beyond Gotham", "2014", "DC Comics"),
        LegoGame("LEGO Dimensions", "2015", "Multiverso LEGO"),
        LegoGame("LEGO Harry Potter: Years 1–4", "2010", "Harry Potter"),
        LegoGame("LEGO Harry Potter: Years 5–7", "2011", "Harry Potter"),
        LegoGame("LEGO Indiana Jones: The Original Adventures", "2008", "Indiana Jones"),
        LegoGame("LEGO Indiana Jones 2: The Adventure Continues", "2009", "Indiana Jones"),
        LegoGame("LEGO Marvel Super Heroes", "2013", "Marvel"),
        LegoGame("LEGO Marvel's Avengers", "2016", "Marvel"),
        LegoGame("LEGO Pirates of the Caribbean", "2011", "Piratas do Caribe"),
        LegoGame("LEGO Rock Band", "2009", "Música"),
        LegoGame("LEGO Star Wars: The Complete Saga", "2007", "Star Wars"),
        LegoGame("LEGO Star Wars III: The Clone Wars", "2011", "Star Wars"),
        LegoGame("LEGO Star Wars: The Force Awakens", "2016", "Star Wars"),
        LegoGame("LEGO The Hobbit", "2014", "O Hobbit"),
        LegoGame("LEGO The Lord of the Rings", "2012", "O Senhor dos Anéis"),
        LegoGame("The LEGO Movie Videogame", "2014", "Uma Aventura LEGO"),
        LegoGame("LEGO Jurassic World", "2015", "Jurassic World")
    )

    private val prefs by lazy { getSharedPreferences("lego_catalog", MODE_PRIVATE) }
    private var darkMode = true
    private var query = ""
    private var favoritesOnly = false
    private lateinit var listContainer: LinearLayout
    private lateinit var countLabel: TextView

    private val bg get() = if (darkMode) Color.rgb(20, 22, 27) else Color.rgb(246, 246, 242)
    private val card get() = if (darkMode) Color.rgb(34, 38, 45) else Color.WHITE
    private val primaryTextColor get() = if (darkMode) Color.WHITE else Color.rgb(28, 30, 34)
    private val muted get() = if (darkMode) Color.rgb(180, 186, 195) else Color.rgb(95, 99, 105)
    private val accent = Color.rgb(244, 196, 48)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        darkMode = prefs.getBoolean("dark_mode", true)
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(16), dp(20), dp(12))
            setBackgroundColor(bg)
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        header.addView(label("CÓDIGOS LEGO", 25f, primaryTextColor).apply {
            typeface = Typeface.DEFAULT_BOLD
        }, LinearLayout.LayoutParams(0, dp(44), 1f))
        header.addView(button(if (darkMode) "☀" else "☾") {
            darkMode = !darkMode
            prefs.edit().putBoolean("dark_mode", darkMode).apply()
            showHome()
        })
        root.addView(header)
        root.addView(label("PlayStation 3  •  Biblioteca de 19 jogos", 14f, muted))

        val search = EditText(this).apply {
            hint = "Pesquisar jogo..."
            setSingleLine(true)
            textSize = 15f
            setTextColor(primaryTextColor)
            setHintTextColor(muted)
            setPadding(dp(14), 0, dp(14), 0)
            background = rounded(card, 14)
            imeOptions = EditorInfo.IME_ACTION_SEARCH
            addTextChangedListener(object : android.text.TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    query = s?.toString().orEmpty()
                    renderGames()
                }
                override fun afterTextChanged(s: android.text.Editable?) = Unit
            })
        }
        val searchParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50))
        searchParams.topMargin = dp(18)
        root.addView(search, searchParams)

        val filters = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        filters.addView(button(if (favoritesOnly) "★ Favoritos" else "☆ Todos os jogos") {
            favoritesOnly = !favoritesOnly
            renderGames()
        }, LinearLayout.LayoutParams(0, dp(42), 1f))
        countLabel = label("", 13f, muted).apply { gravity = Gravity.CENTER_VERTICAL or Gravity.END }
        filters.addView(countLabel, LinearLayout.LayoutParams(0, dp(42), 1f))
        val filterParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44))
        filterParams.topMargin = dp(8)
        root.addView(filters, filterParams)

        val scroll = ScrollView(this)
        listContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(8), 0, dp(16))
        }
        scroll.addView(listContainer)
        root.addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        setContentView(root)
        renderGames()
    }

    private fun renderGames() {
        if (!::listContainer.isInitialized) return
        listContainer.removeAllViews()
        val filtered = games.filter { game ->
            val matches = game.title.contains(query, true) || game.universe.contains(query, true)
            matches && (!favoritesOnly || prefs.getBoolean(favKey(game), false))
        }
        countLabel.text = "${filtered.size} de ${games.size}"
        if (filtered.isEmpty()) {
            listContainer.addView(label("Nenhum jogo encontrado.", 15f, muted).apply {
                setPadding(dp(8), dp(24), dp(8), dp(24))
            })
        } else {
            filtered.forEach { listContainer.addView(gameCard(it)) }
        }
    }

    private fun gameCard(game: LegoGame): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            background = rounded(card, 16)
        }
        box.addView(label(game.title, 17f, primaryTextColor).apply { typeface = Typeface.DEFAULT_BOLD })
        val meta = label("${game.year}  •  ${game.universe}", 13f, muted)
        val metaParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        metaParams.topMargin = dp(5)
        box.addView(meta, metaParams)
        val actions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        actions.addView(button(if (prefs.getBoolean(favKey(game), false)) "★ Favorito" else "☆ Favoritar") {
            prefs.edit().putBoolean(favKey(game), !prefs.getBoolean(favKey(game), false)).apply()
            renderGames()
        }, LinearLayout.LayoutParams(0, dp(42), 1f))
        actions.addView(button("VER JOGO  ›") { showGame(game) },
            LinearLayout.LayoutParams(0, dp(42), 1f))
        val actionParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(42))
        actionParams.topMargin = dp(10)
        box.addView(actions, actionParams)
        val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        params.bottomMargin = dp(10)
        box.layoutParams = params
        return box
    }

    private fun showGame(game: LegoGame) {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(18), dp(20), dp(18))
            setBackgroundColor(bg)
        }
        page.addView(button("‹  VOLTAR AO CATÁLOGO") { showHome() },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46)))
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(20), 0, dp(24))
        }
        content.addView(label(game.title, 25f, primaryTextColor).apply { typeface = Typeface.DEFAULT_BOLD })
        content.addView(label("${game.year}  •  ${game.universe}", 14f, muted))
        val favParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46))
        favParams.topMargin = dp(18)
        val favoriteButton = button(
            if (prefs.getBoolean(favKey(game), false)) "★ Remover dos favoritos" else "☆ Adicionar aos favoritos",
            {
                prefs.edit().putBoolean(favKey(game), !prefs.getBoolean(favKey(game), false)).apply()
                showGame(game)
            }
        )
        content.addView(favoriteButton, favParams)
        content.addView(label("CÓDIGOS E DESBLOQUEIOS", 14f, accent).apply {
            typeface = Typeface.DEFAULT_BOLD
            val p = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            p.topMargin = dp(28)
            p.bottomMargin = dp(4)
            layoutParams = p
        })
        content.addView(infoCard("Personagens", "Os códigos verificados desta categoria serão cadastrados aqui."))
        content.addView(infoCard("Veículos", "Os códigos verificados desta categoria serão cadastrados aqui."))
        content.addView(infoCard("Extras e habilidades", "Os códigos verificados desta categoria serão cadastrados aqui."))
        content.addView(label("Esta versão de teste já possui navegação, pesquisa, favoritos e tema visual. A base de códigos será preenchida com informações conferidas para cada jogo.", 13f, muted).apply {
            setPadding(dp(4), dp(18), dp(4), dp(8))
        })
        scroll.addView(content)
        page.addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        setContentView(page)
    }

    private fun infoCard(title: String, message: String): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(13), dp(15), dp(13))
            background = rounded(card, 14)
        }
        box.addView(label(title, 16f, primaryTextColor).apply { typeface = Typeface.DEFAULT_BOLD })
        box.addView(label(message, 13f, muted).apply {
            val p = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            p.topMargin = dp(5)
            layoutParams = p
        })
        val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        params.topMargin = dp(10)
        box.layoutParams = params
        return box
    }

    private fun label(text: String, size: Float, color: Int) = TextView(this).apply {
        this.text = text
        textSize = size
        setTextColor(color)
    }

    private fun button(text: String, action: () -> Unit): Button = Button(this).apply {
        this.text = text
        textSize = 12f
        isAllCaps = false
        setTextColor(if (darkMode) Color.WHITE else Color.rgb(35, 35, 35))
        background = rounded(if (text.contains("VER JOGO") || text.contains("VOLTAR")) accent else card, 12)
        setOnClickListener { action() }
    }

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
    }

    private fun favKey(game: LegoGame) = "favorite_${game.title.hashCode()}"
    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    @Deprecated("Deprecated in Android API")
    override fun onBackPressed() {
        showHome()
    }
}
