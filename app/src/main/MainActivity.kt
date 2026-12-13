
package com.rajai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*
import android.content.res.ColorStateList

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(5, 10, 25)
        window.navigationBarColor = Color.rgb(5, 10, 25)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(28, 40, 28, 40)
        layout.setBackgroundColor(Color.rgb(5, 10, 25))

        val title = TextView(this)
        title.text = "RAJ AI"
        title.textSize = 38f
        title.setTextColor(Color.rgb(40, 130, 255))
        title.typeface = Typeface.DEFAULT_BOLD
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "YOUR PERSONAL SMART AI"
        subtitle.textSize = 14f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val message = TextView(this)
        message.text = "नमस्ते! मैं RAJ AI हूँ।\nआपकी क्या मदद कर सकता हूँ?"
        message.textSize = 19f
        message.setTextColor(Color.WHITE)
        message.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "अपना सवाल लिखें..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)
        input.textSize = 17f
        input.setPadding(20, 15, 20, 15)
        input.backgroundTintList =
            ColorStateList.valueOf(Color.BLUE)

        val button = Button(this)
        button.text = "पूछें"
        button.textSize = 18f
        button.backgroundTintList =
            ColorStateList.valueOf(Color.rgb(25, 105, 230))
        button.setTextColor(Color.WHITE)

        val output = TextView(this)
        output.text = "RAJ AI READY"
        output.textSize = 18f
        output.setTextColor(Color.rgb(60, 160, 255))
        output.gravity = Gravity.CENTER

        button.setOnClickListener {
            val question = input.text.toString().trim()
            if (question.isNotEmpty()) {
                output.text = "आपका सवाल:\n$question\n\nAI कनेक्शन अगले चरण में जोड़ा जाएगा।"
            } else {
                output.text = "कृपया अपना सवाल लिखें।"
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(message)
        layout.addView(input)
        layout.addView(button)
        layout.addView(output)

        setContentView(layout)
    }
}
