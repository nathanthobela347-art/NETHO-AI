
package com.nathan.nethoai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "NETHO AI"
            textSize = 34f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val greeting = TextView(this).apply {
            text = "Hello Nathan. I'm ready to assist you."
            textSize = 18f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 24)
        }

        val status = TextView(this).apply {
            text = "Your personal AI assistant"
            textSize = 15f
            setTextColor(Color.rgb(80, 200, 255))
            gravity = Gravity.CENTER
        }

        screen.addView(title)
        screen.addView(greeting)
        screen.addView(status)

        setContentView(screen)
    }
}
