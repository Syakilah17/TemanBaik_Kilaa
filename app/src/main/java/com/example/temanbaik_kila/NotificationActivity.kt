package com.example.temanbaik_kila

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageButton
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayout

class NotificationActivity : AppCompatActivity() {

    data class NotifItem(val judul: String, val isi: String, val waktu: String)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)

        val btnBack = findViewById<ImageButton>(R.id.btnBackNotif)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayoutNotif)
        val lvNotif = findViewById<ListView>(R.id.lvNotifikasi)

        btnBack.setOnClickListener { finish() }

        tabLayout.addTab(tabLayout.newTab().setText("Kabar Donasi"))
        tabLayout.addTab(tabLayout.newTab().setText("Info Sistem"))

        val dataKabar = listOf(
            NotifItem(
                "Penyaluran Bantuan Banjir",
                "Donasi tahap 1 telah disalurkan kepada 150 KK terdampak banjir di wilayah Riau.",
                "2 jam lalu"
            ),
            NotifItem(
                "Donasi Berhasil Diterima",
                "Terima kasih! Kebaikanmu untuk program Bantuan Makanan telah kami terima.",
                "Hari ini"
            ),
            NotifItem(
                "Update Program Medis",
                "Pembelian paket alat kesehatan & obat darurat telah selesai didistribusikan.",
                "Kemarin"
            )
        )

        val dataSistem = listOf(
            NotifItem(
                "Selamat Datang di Teman Baik!",
                "Lengkapi data profilmu agar proses donasi dan pendaftaran relawan lebih cepat.",
                "3 hari lalu"
            ),
            NotifItem(
                "Akun Terverifikasi",
                "Akun Anda telah aktif dan siap digunakan untuk berdonasi maupun menggalang dana.",
                "1 minggu lalu"
            )
        )

        lvNotif.adapter = NotifCardAdapter(dataKabar)

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                val list = if (tab?.position == 0) dataKabar else dataSistem
                lvNotif.adapter = NotifCardAdapter(list)
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    inner class NotifCardAdapter(private val items: List<NotifItem>) : BaseAdapter() {
        override fun getCount(): Int = items.size
        override fun getItem(position: Int): Any = items[position]
        override fun getItemId(position: Int): Long = position.toLong()

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            val view = convertView ?: LayoutInflater.from(this@NotificationActivity)
                .inflate(R.layout.item_notifikasi, parent, false)

            val item = items[position]
            view.findViewById<TextView>(R.id.tvJudulNotif).text = item.judul
            view.findViewById<TextView>(R.id.tvIsiNotif).text = item.isi
            view.findViewById<TextView>(R.id.tvWaktuNotif).text = item.waktu

            return view
        }
    }
}