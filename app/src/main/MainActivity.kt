
package com.rajai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.VERTICAL
            layout.gravity = Gravity.CENTER
            layout.setPadding(30, 30, 30, 30)
            layout.setBackgroundColor(Color.rgb(5, 10, 25))

            val title = TextView(this)
            title.text = "RAJ AI"
            title.textSize = 36f
            title.setTextColor(Color.CYAN)
            title.gravity = Gravity.CENTER

            val message = TextView(this)
            message.text = "Namaste! Main RAJ AI hoon."
            message.textSize = 20f
            message.setTextColor(Color.WHITE)
            message.gravity = Gravity.CENTER

            val input = EditText(this)
            input.hint = "Apna sawal likhen"
            input.setTextColor(Color.WHITE)
            input.setHintTextColor(Color.GRAY)

            val output = TextView(this)
            output.text = "RAJ AI READY"
            output.setTextColor(Color.GREEN)
            output.textSize = 18f

            val button = Button(this)
            button.text = "POOCHHE"

            button.setOnClickListener {
                output.text = if (input.text.isNotBlank()) {
                    "Aapka sawal: ${input.text}"
                } else {
                    "Pehle sawal likhiye"
                }
            }

            layout.addView(title)
            layout.addView(message)
            layout.addView(input)
            layout.addView(button)
            layout.addView(output)

            setContentView(layout)

        } catch (e: Exception) {
            val error = TextView(this)
            error.setTextColor(Color.RED)
            error.text = "RAJ AI ERROR:\n${e.javaClass.simpleName}\n${e.message}"
            setContentView(error)
        }
    }
}
