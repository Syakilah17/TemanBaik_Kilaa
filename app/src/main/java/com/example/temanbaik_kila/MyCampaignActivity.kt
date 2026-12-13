package com.example.temanbaik_kila

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.GridView
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCampaignActivity : AppCompatActivity() {

    data class CampaignCard(
        val judul: String,
        val kategori: String,
        val terkumpul: String,
        val progress: Int,
        val gambarRes: Int
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_campaign)

        val btnBack = findViewById<ImageButton>(R.id.btnBackMyCampaign)
        val gvCampaign = findViewById<GridView>(R.id.gvMyCampaign)
        val btnBuat = findViewById<Button>(R.id.btnBuatCampaignBaru)

        btnBack.setOnClickListener { finish() }

        val daftarKampanye = listOf(
            CampaignCard(
                "Renovasi Sekolah Pelosok",
                "Pendidikan",
                "Rp 4.500.000",
                75,
                R.drawable.sekolah
            ),
            CampaignCard(
                "Paket Sembako Lansia",
                "Pangan & Gizi",
                "Rp 2.150.000",
                50,
                R.drawable.bantuan_makanan
            ),
            CampaignCard(
                "Bantuan Obat Darurat",
                "Kesehatan",
                "Rp 6.000.000",
                85,
                R.drawable.medis
            ),
            CampaignCard(
                "Bantuan Logistik Banjir",
                "Bencana Alam",
                "Rp 3.800.000",
                60,
                R.drawable.banjir
            )
        )

        gvCampaign.adapter = CampaignGridAdapter(daftarKampanye)

        btnBuat.setOnClickListener {
            val intent = Intent(this, FormCampaignActivity::class.java)
            intent.putExtra("MODE_FORM", "TAMBAH")
            startActivity(intent)
        }
    }

    inner class CampaignGridAdapter(private val items: List<CampaignCard>) : BaseAdapter() {
        override fun getCount(): Int = items.size
        override fun getItem(position: Int): Any = items[position]
        override fun getItemId(position: Int): Long = position.toLong()

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            val view = convertView ?: LayoutInflater.from(this@MyCampaignActivity)
                .inflate(R.layout.item_my_campaign, parent, false)

            val item = items[position]
            view.findViewById<ImageView>(R.id.ivThumbCampaign).setImageResource(item.gambarRes)
            view.findViewById<TextView>(R.id.tvKategoriCampaign).text = item.kategori
            view.findViewById<TextView>(R.id.tvJudulCampaign).text = item.judul
            view.findViewById<ProgressBar>(R.id.pbCampaign).progress = item.progress
            view.findViewById<TextView>(R.id.tvNominalCampaign).text = item.terkumpul

            return view
        }
    }
}