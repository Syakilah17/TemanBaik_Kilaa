package com.example.temanbaik_kila

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder
import java.text.NumberFormat
import java.util.Locale

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val tvProgram = findViewById<TextView>(R.id.tv_payment_program)
        val tvTotal = findViewById<TextView>(R.id.tv_payment_total)
        val ivQrPembayaran = findViewById<ImageView>(R.id.iv_qr_pembayaran)
        val btnSelesai = findViewById<Button>(R.id.btn_selesai_bayar)

        val judulProgram = intent.getStringExtra("JUDUL_PROGRAM") ?: "Program Donasi Teman Baik"
        val totalBayar = intent.getLongExtra("TOTAL_BAYAR", 10007L)

        val formatter = NumberFormat.getNumberInstance(Locale("id", "ID"))
        val nominalFormatted = "Rp ${formatter.format(totalBayar)}"

        tvProgram.text = judulProgram
        tvTotal.text = "Total Bayar: $nominalFormatted"

        // Generate QR Code Pembayaran (ZXing)
        generateQrPembayaran(ivQrPembayaran, judulProgram, totalBayar)

        btnSelesai.setOnClickListener {
            Toast.makeText(this, "Terima kasih! Pembayaran terkonfirmasi.", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, PaymentSuccessActivity::class.java)
            intent.putExtra("NOMINAL", nominalFormatted)
            startActivity(intent)
            finish()
        }
    }

    private fun generateQrPembayaran(ivQr: ImageView, judulProgram: String, totalBayar: Long) {
        val payloadQr = "TEMANBAIK|PROGRAM:$judulProgram|TOTAL:Rp$totalBayar"
        try {
            val barcodeEncoder = BarcodeEncoder()
            val bitmap = barcodeEncoder.encodeBitmap(payloadQr, BarcodeFormat.QR_CODE, 500, 500)
            ivQr.setImageBitmap(bitmap)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}