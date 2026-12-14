
package com.example.knr_japota

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.knr_japota.databinding.ActivityQrTiketBinding

class QrTiketActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQrTiketBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityQrTiketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data dari halaman Booking
        val namaLapangan = intent.getStringExtra("namaLapangan") ?: "-"
        val tanggal = intent.getStringExtra("tanggal") ?: "-"
        val jam = intent.getStringExtra("jam") ?: "-"
        val username = intent.getStringExtra("username") ?: "Pemain"

        // Membuat isi QR Code
        val isiQr = "SMASH|$namaLapangan|$tanggal|$jam|$username"

        // Menampilkan QR Code
        binding.imgQrCode.setImageBitmap(QrUtil.create(isiQr))

        // Menampilkan detail booking
        binding.tvNamaPemesan.text = username
        binding.tvNamaLapangan.text = namaLapangan
        binding.tvTanggal.text = tanggal
        binding.tvJam.text = jam
        binding.tvHarga.text = "Rp35.000"
        binding.tvStatus.text = "MENUNGGU KONFIRMASI"

        // Tombol kembali
        binding.btnTutup.setOnClickListener {
            finish()
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
}
