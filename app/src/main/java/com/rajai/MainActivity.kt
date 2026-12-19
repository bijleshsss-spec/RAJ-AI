
package com.rajai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.webkit.WebView
import android.webkit.WebViewClient
import android.speech.tts.TextToSpeech
import android.speech.RecognizerIntent
import android.content.Intent
import java.net.URLEncoder
import java.util.Locale

class MainActivity : Activity() {

    private var tts: TextToSpeech? = null
    private lateinit var input: EditText
    private lateinit var output: TextView
    private lateinit var webView: WebView

    private val voiceRequestCode = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(5, 10, 25)
        window.navigationBarColor = Color.rgb(5, 10, 25)

        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("hi", "IN")
            }
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 15, 12, 12)
            setBackgroundColor(Color.rgb(5, 10, 25))
        }

        val title = TextView(this).apply {
            text = "RAJ AI"
            textSize = 32f
            gravity = Gravity.CENTER
            setTextColor(Color.CYAN)
        }

        val subtitle = TextView(this).apply {
            text = "YOUR PERSONAL SMART ASSISTANT"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }

        output = TextView(this).apply {
            text = "Namaste! Main RAJ AI hoon.\nApna sawal poochhiye."
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(Color.GREEN)
            setPadding(8, 12, 8, 12)
        }

        input = EditText(this).apply {
            hint = "Apna sawal likhen..."
            textSize = 16f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setPadding(12, 10, 12, 10)
        }

        val askButton = Button(this).apply {
            text = "RAJ AI SE SEARCH KARE"

            setOnClickListener {
                searchGoogle(input.text.toString())
            }
        }

        val voiceButton = Button(this).apply {
            text = "🎤 BOLKAR SAWAL POOCHHE"

            setOnClickListener {
                try {
                    val intent = Intent(
                        RecognizerIntent.ACTION_RECOGNIZE_SPEECH
                    ).apply {
                        putExtra(
                            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                        )
                        putExtra(
                            RecognizerIntent.EXTRA_LANGUAGE,
                            "hi-IN"
                        )
                        putExtra(
                            RecognizerIntent.EXTRA_PROMPT,
                            "RAJ AI se apna sawal boliye"
                        )
                    }

                    startActivityForResult(
                        intent,
                        voiceRequestCode
                    )

                } catch (e: Exception) {
                    output.text =
                        "Voice recognition service available nahi hai."
                }
            }
        }

        val speakButton = Button(this).apply {
            text = "JAWAB SUNIYE"

            setOnClickListener {
                tts?.speak(
                    output.text.toString(),
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "raj-ai"
                )
            }
        }

        webView = WebView(this).apply {
            setBackgroundColor(Color.WHITE)
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = WebViewClient()
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(output)

        root.addView(
            input,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        root.addView(voiceButton)
        root.addView(askButton)
        root.addView(speakButton)

        root.addView(
            webView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }

    private fun searchGoogle(questionText: String) {
        val question = questionText.trim()

        if (question.isEmpty()) {
            output.text = "Pehle apna sawal boliye ya likhiye."
            return
        }

        val encoded = URLEncoder.encode(question, "UTF-8")
        val url = "https://www.google.com/search?q=$encoded"

        output.text = "Aapka sawal:\n$question"
        webView.loadUrl(url)
        input.text.clear()
    }

    @Deprecated("Deprecated in Android API")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == voiceRequestCode &&
            resultCode == RESULT_OK
        ) {
            val results = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )

            val question = results?.firstOrNull()

            if (!question.isNullOrBlank()) {
                input.setText(question)
                searchGoogle(question)
            }
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()

        if (::webView.isInitialized) {
            webView.destroy()
        }

        super.onDestroy()
    }
}
