
package com.mcoh23.torrentgo

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 24)
            setBackgroundColor(Color.rgb(245, 247, 250))
        }

        val title = TextView(this).apply {
            text = "TorrentGo"
            textSize = 30f
            setTextColor(Color.rgb(25, 65, 110))
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "Android Torrent Downloader"
            textSize = 14f
            setTextColor(Color.GRAY)
        }

        val input = EditText(this).apply {
            hint = "Pegá un enlace Magnet..."
            textSize = 15f
            singleLine = true
        }

        val addButton = Button(this).apply {
            text = "AGREGAR DESCARGA"
        }

        val section = TextView(this).apply {
            text = "MIS DESCARGAS"
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.DKGRAY)
            setPadding(0, 35, 0, 15)
        }

        val empty = TextView(this).apply {
            text = "Todavía no hay descargas"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.GRAY)
            setPadding(0, 50, 0, 50)
        }

        addButton.setOnClickListener {
            val magnet = input.text.toString().trim()

            if (magnet.startsWith("magnet:?")) {
                Toast.makeText(
                    this,
                    "Enlace recibido. Próximamente iniciaremos la descarga.",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Ingresá un enlace Magnet válido.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(input)
        layout.addView(addButton)
        layout.addView(section)
        layout.addView(empty)

        setContentView(layout)
    }
}
