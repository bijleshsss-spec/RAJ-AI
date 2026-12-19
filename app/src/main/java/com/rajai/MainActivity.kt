
package com.rajai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.speech.tts.TextToSpeech
import android.content.Intent
import android.net.Uri
import java.net.URLEncoder
import java.util.Locale

class MainActivity : Activity() {

    private var tts: TextToSpeech? = null
    private lateinit var output: TextView
    private lateinit var input: EditText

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
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 24)
            setBackgroundColor(Color.rgb(5, 10, 25))
        }

        val title = TextView(this).apply {
            text = "RAJ AI"
            textSize = 36f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "YOUR PERSONAL SMART ASSISTANT"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val welcome = TextView(this).apply {
            text = "\nNamaste! Main RAJ AI hoon.\nAapka swagat hai."
            textSize = 20f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        output = TextView(this).apply {
            text = "\nRAJ AI ONLINE SEARCH READY\n\nApna sawal poochhiye."
            textSize = 18f
            setTextColor(Color.GREEN)
            setPadding(15, 20, 15, 20)
            gravity = Gravity.CENTER
        }

        val scroll = ScrollView(this).apply {
            addView(output)
        }

        input = EditText(this).apply {
            hint = "Apna sawal likhen..."
            textSize = 17f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setPadding(15, 12, 15, 12)
        }

        val askButton = Button(this).apply {
            text = "GOOGLE PAR SEARCH KARE"

            setOnClickListener {
                val question = input.text.toString().trim()

                if (question.isEmpty()) {
                    output.text = "Pehle apna sawal likhiye."
                } else {
                    try {
                        val searchUrl =
                            "https://www.google.com/search?q=" +
                            URLEncoder.encode(question, "UTF-8")

                        output.text =
                            "Google par aapka sawal search ho raha hai."

                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(searchUrl)
                        )

                        startActivity(intent)
                        input.text.clear()

                    } catch (e: Exception) {
                        output.text =
                            "Internet ya browser connection check kijiye."
                    }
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
                    "raj-ai-speech"
                )
            }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(welcome)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        root.addView(
            input,
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        root.addView(askButton)
        root.addView(speakButton)

        setContentView(root)
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        super.onDestroy()
    }
}
