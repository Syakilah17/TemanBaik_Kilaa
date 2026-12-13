package com.example.temanbaik_kila

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class FormEventActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_event)

        val etNama = findViewById<EditText>(R.id.etNamaRelawan)
        val etHp = findViewById<EditText>(R.id.etNoHpRelawan)
        val btnKirim = findViewById<Button>(R.id.btnKirimRelawan)

        btnKirim.setOnClickListener {
            if (etNama.text.isEmpty() || etHp.text.isEmpty()) {
                Toast.makeText(this, "Lengkapi nama dan nomor HP!", Toast.LENGTH_SHORT).show()
            } else {
                // Memenuhi syarat komponen Dialog
                AlertDialog.Builder(this)
                    .setTitle("Pendaftaran Terkirim")
                    .setMessage("Halo ${etNama.text}, data relawan Anda telah tercatat. Tim kami akan menghubungi via WhatsApp.")
                    .setPositiveButton("Selesai") { _, _ -> finish() }
                    .show()
            }
        }
    }
}