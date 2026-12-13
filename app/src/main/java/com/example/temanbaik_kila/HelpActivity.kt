package com.example.temanbaik_kila

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HelpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_help)

        findViewById<Button>(R.id.btnHubungiAdmin).setOnClickListener {
            Toast.makeText(this, "Menghubungkan ke layanan bantuan TemanBaik...", Toast.LENGTH_SHORT).show()
        }
    }
}