
package com.rajai

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 40, 24, 24)
        layout.gravity = Gravity.CENTER_HORIZONTAL

        val title = TextView(this)
        title.text = "RAJ AI"
        title.textSize = 32f
        title.gravity = Gravity.CENTER

        val message = TextView(this)
        message.text = "Your Personal Smart AI Assistant"
        message.textSize = 18f
        message.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "अपना सवाल लिखें..."

        val button = Button(this)
        button.text = "बोलें"

        val output = TextView(this)
        output.text = "नमस्ते! मैं RAJ AI हूँ।"
        output.textSize = 18f

        layout.addView(title)
        layout.addView(message)
        layout.addView(input)
        layout.addView(button)
        layout.addView(output)

        setContentView(layout)
    }
}
