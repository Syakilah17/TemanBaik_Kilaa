package com.example.temanbaik_kila

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.bottomsheet.BottomSheetDialog

class DetailEventActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_event)

        val btnBack = findViewById<ImageButton>(R.id.btnBackEvent)
        val btnSyarat = findViewById<Button>(R.id.btnInfoSyarat)
        val btnDaftar = findViewById<Button>(R.id.btnDaftarRelawan)

        // Terima data dinamis dari kartu event yang diklik di EventFragment
        val judulEvent = intent.getStringExtra("JUDUL_EVENT") ?: "Relawan Dapur Umum & Logistik Banjir"
        val lokasiEvent = intent.getStringExtra("LOKASI_EVENT") ?: "Posko Utama Pekanbaru"
        val gambarEvent = intent.getIntExtra("GAMBAR_EVENT", R.drawable.banjir)

        findViewById<TextView>(R.id.tvJudulEvent).text = judulEvent
        findViewById<TextView>(R.id.tvLokasiEvent).text = lokasiEvent
        findViewById<ImageView>(R.id.ivBannerEvent).setImageResource(gambarEvent)

        btnBack.setOnClickListener { finish() }

        // Bottom Sheet Syarat & Ketentuan yang rapi
        btnSyarat.setOnClickListener {
            val bottomSheet = BottomSheetDialog(this)

            val container = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(60, 32, 60, 56)
                setBackgroundColor(Color.WHITE)
            }

            // Garis penarik (handle bar) di bagian atas Bottom Sheet
            val handleBar = View(this).apply {
                layoutParams = LinearLayout.LayoutParams(120, 12).apply {
                    gravity = Gravity.CENTER_HORIZONTAL
                    bottomMargin = 36
                }
                setBackgroundColor(Color.parseColor("#D0D0D0"))
            }

            val tvTitle = TextView(this).apply {
                text = "Syarat & Ketentuan Relawan"
                textSize = 18f
                setTypeface(null, Typeface.BOLD)
                setTextColor(ContextCompat.getColor(this@DetailEventActivity, R.color.tinta_dark))
            }

            val tvBody = TextView(this).apply {
                text = "\n1. Minimal berusia 17 tahun dan memiliki identitas diri.\n\n" +
                        "2. Dalam kondisi sehat jasmani dan rohani.\n\n" +
                        "3. Bersedia mengikuti briefing lapangan sebelum kegiatan dimulai.\n\n" +
                        "4. Mematuhi protokol keselamatan selama bertugas di lokasi bencana."
                textSize = 14f
                setLineSpacing(6f, 1.1f)
                setTextColor(ContextCompat.getColor(this@DetailEventActivity, R.color.gray_text))
            }

            val btnTutup = Button(this).apply {
                text = "Saya Mengerti"
                isAllCaps = false
                setTextColor(Color.WHITE)
                setBackgroundColor(ContextCompat.getColor(this@DetailEventActivity, R.color.teal_primary))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    topMargin = 44
                }
                setOnClickListener { bottomSheet.dismiss() }
            }

            container.addView(handleBar)
            container.addView(tvTitle)
            container.addView(tvBody)
            container.addView(btnTutup)

            bottomSheet.setContentView(container)
            bottomSheet.show()
        }

        // Lanjut ke Form Pendaftaran Relawan dengan membawa judul event
        btnDaftar.setOnClickListener {
            val formIntent = Intent(this, FormEventActivity::class.java)
            formIntent.putExtra("JUDUL_EVENT", judulEvent)
            startActivity(formIntent)
        }
    }
}