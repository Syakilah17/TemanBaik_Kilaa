package com.example.temanbaik_kila

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class EventFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_event, container, false)

        view.findViewById<Button>(R.id.btn_event_banjir)?.setOnClickListener {
            bukaDetailEvent(
                "Relawan Dapur Umum & Logistik Banjir",
                "Posko Utama Pekanbaru",
                R.drawable.banjir
            )
        }

        view.findViewById<Button>(R.id.btn_event_edukasi)?.setOnClickListener {
            bukaDetailEvent(
                "Education Program Pelosok",
                "SDN Terpencil Kab. Kampar",
                R.drawable.sekolah
            )
        }

        view.findViewById<Button>(R.id.btn_event_medis)?.setOnClickListener {
            bukaDetailEvent(
                "Health Program & Cek Kesehatan Gratis",
                "Balai Desa Kab. Siak",
                R.drawable.medis
            )
        }

        return view
    }

    private fun bukaDetailEvent(judul: String, lokasi: String, gambarRes: Int) {
        val intent = Intent(requireContext(), DetailEventActivity::class.java).apply {
            putExtra("JUDUL_EVENT", judul)
            putExtra("LOKASI_EVENT", lokasi)
            putExtra("GAMBAR_EVENT", gambarRes)
        }
        startActivity(intent)
    }
}