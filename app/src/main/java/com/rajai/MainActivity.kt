
package com.rajai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import android.speech.tts.TextToSpeech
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
                val result = tts?.setLanguage(Locale("hi", "IN"))
                if (result == TextToSpeech.LANG_MISSING_DATA ||
                    result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(Locale.US)
                }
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
            text = "\nRAJ AI READY\n\nApna sawal poochhiye."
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
            setSingleLine(false)
        }

        val askButton = Button(this).apply {
            text = "POOCHHE"
            textSize = 17f

            setOnClickListener {
                val question = input.text.toString().trim()

                if (question.isEmpty()) {
                    output.text = "Pehle apna sawal likhiye."
                } else {
                    output.text =
                        "Aapka sawal:\n$question\n\n" +
                        "RAJ AI ka interface taiyar hai.\n\n" +
                        "Internet AI service abhi connect nahi hai. " +
                        "AI jawab ke liye agla connection setup karna hoga."

                    input.text.clear()
                }
            }
        }

        val speakButton = Button(this).apply {
            text = "JAWAB SUNIYE"

            setOnClickListener {
                val message = output.text.toString()
                tts?.speak(
                    message,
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
