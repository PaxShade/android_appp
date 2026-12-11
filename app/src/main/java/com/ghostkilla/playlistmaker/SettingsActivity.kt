package com.ghostkilla.playlistmaker

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val btnCanlce = findViewById<ImageView>(R.id.btn_cancle)

        btnCanlce.setOnClickListener{
            finish()
        }

    }
}