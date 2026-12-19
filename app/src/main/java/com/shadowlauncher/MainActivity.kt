package com.shadowlauncher

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var displayInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16, 17, 26)
        window.navigationBarColor = Color.rgb(16, 17, 26)
        buildScreen()
        showDisplayInfo()
    }

    private fun buildScreen() {
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(28), dp(24), dp(28))
            setBackgroundColor(Color.rgb(16, 17, 26))
        }

        content.addView(text("SHADOW", 14f, Color.rgb(153, 148, 255), bold = true))
        content.addView(text("Launcher", 34f, Color.WHITE, bold = true).apply {
            setPadding(0, dp(4), 0, dp(8))
        })
        content.addView(text("Uma base leve para Minecraft Java no Android.", 16f, Color.rgb(197, 198, 211)))

        val screenCard = card()
        screenCard.addView(text("TELA E DESEMPENHO", 12f, Color.rgb(153, 148, 255), bold = true))
        displayInfo = text("Lendo modos de tela...", 15f, Color.WHITE).apply {
            setPadding(0, dp(12), 0, 0)
        }
        screenCard.addView(displayInfo)
        content.addView(screenCard, verticalMargin())

        val refreshButton = Button(this).apply {
            text = "Solicitar melhor taxa (ate 120 Hz)"
            setOnClickListener { requestPreferredRefreshRate() }
        }
        content.addView(refreshButton, verticalMargin())

        val runtimeCard = card()
        runtimeCard.addView(text("MINECRAFT JAVA", 12f, Color.rgb(153, 148, 255), bold = true))
        runtimeCard.addView(text(
            "Runtime Java ainda nao incluido. Esta versao nao instala nem inicia o Minecraft."
                .replace("nao", "não"),
            15f,
            Color.WHITE
        ).apply { setPadding(0, dp(10), 0, 0) })
        content.addView(runtimeCard, verticalMargin())

        content.addView(text(
            "A taxa solicitada depende do suporte do aparelho e do Android. Hz da tela nao garante FPS do jogo.",
            13f,
            Color.rgb(158, 160, 177)
        ).apply { setPadding(0, dp(12), 0, 0) })

        val scrollView = ScrollView(this).apply {
            isFillViewport = true
            addView(content)
        }
        setContentView(scrollView)
    }

    private fun showDisplayInfo() {
        val display = windowManager.defaultDisplay
        val rates = display.supportedModes
            .flatMap { mode -> mode.supportedRefreshRates.toList() }
            .distinct()
            .sorted()
        val currentRate = display.refreshRate

        val available = if (rates.isEmpty()) {
            "Modos suportados indisponiveis"
        } else {
            rates.joinToString(", ") { rate -> "${formatRate(rate)} Hz" }
        }
        displayInfo.text = "Atual: ${formatRate(currentRate)} Hz\nDisponiveis: $available"
    }

    private fun requestPreferredRefreshRate() {
        val display = windowManager.defaultDisplay
        val rates = display.supportedModes
            .flatMap { mode -> mode.supportedRefreshRates.toList() }
            .distinct()
        val selectedRate = rates.filter { it <= MAX_PREFERRED_REFRESH_RATE }.maxOrNull()
            ?: rates.maxOrNull()

        if (selectedRate == null) {
            Toast.makeText(this, "O sistema nao informou taxas suportadas.", Toast.LENGTH_LONG).show()
            showDisplayInfo()
            return
        }

        val attributes: WindowManager.LayoutParams = window.attributes
        attributes.preferredRefreshRate = selectedRate
        window.attributes = attributes
        Toast.makeText(
            this,
            "Solicitado ${formatRate(selectedRate)} Hz. O sistema pode ignorar a preferencia.",
            Toast.LENGTH_LONG
        ).show()
        showDisplayInfo()
    }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(18), dp(18), dp(18), dp(18))
        background = GradientDrawable().apply {
            setColor(Color.rgb(28, 29, 43))
            cornerRadius = dp(18).toFloat()
        }
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.START
        }

    private fun verticalMargin(): LinearLayout.LayoutParams =
        LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT).apply {
            topMargin = dp(18)
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun formatRate(rate: Float): String = String.format(Locale.US, "%.0f", rate)

    companion object {
        private const val MAX_PREFERRED_REFRESH_RATE = 120f
    }
}
