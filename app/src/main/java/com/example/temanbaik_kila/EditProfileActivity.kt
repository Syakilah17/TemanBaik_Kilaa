package com.example.temanbaik_kila

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val etNama = findViewById<EditText>(R.id.etEditNama)
        val etEmail = findViewById<EditText>(R.id.etEditEmail)
        val etBio = findViewById<EditText>(R.id.etEditBio)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanProfil)

        etNama.setText(sharedPref.getString("USER_NAME", "Kila"))
        etEmail.setText(sharedPref.getString("USER_EMAIL", "kila@temanbaik.id"))
        etBio.setText(sharedPref.getString("USER_BIO", "Senang berbagi kebaikan"))

        btnSimpan.setOnClickListener {
            sharedPref.edit().apply {
                putString("USER_NAME", etNama.text.toString())
                putString("USER_EMAIL", etEmail.text.toString())
                putString("USER_BIO", etBio.text.toString())
                apply()
            }
            Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}