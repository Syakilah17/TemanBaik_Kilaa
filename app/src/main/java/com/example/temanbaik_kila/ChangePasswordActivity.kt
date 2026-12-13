package com.example.temanbaik_kila

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChangePasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        val etBaru = findViewById<EditText>(R.id.etPassBaru)
        val etKonfirmasi = findViewById<EditText>(R.id.etKonfirmasiPass)
        val btnUpdate = findViewById<Button>(R.id.btnUpdatePass)

        btnUpdate.setOnClickListener {
            val baru = etBaru.text.toString()
            val konf = etKonfirmasi.text.toString()

            if (baru.length < 6) {
                Toast.makeText(this, "Minimal 6 karakter!", Toast.LENGTH_SHORT).show()
            } else if (baru != konf) {
                Toast.makeText(this, "Konfirmasi sandi tidak cocok!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Kata sandi berhasil diubah!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}