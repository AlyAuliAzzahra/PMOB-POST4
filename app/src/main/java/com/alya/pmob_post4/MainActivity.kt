package com.alya.pmob_post4

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.alya.pmob_post4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val daftarWarga = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //  Spinner (status pernikahan)
        val statusList = listOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            statusList
        )
        binding.spStatus.adapter = adapter

        //  Tombol Simpan Data
        binding.btnSimpan.setOnClickListener {
            simpanData()
        }

        //  Tombol Reset Data
        binding.btnReset.setOnClickListener {
            resetData()
        }

        // Tampilkan data awal
        tampilkanData()
    }

    //  Fungsi Simpan Data
    private fun simpanData() {
        val nama = binding.etNama.text.toString().trim()
        val nik = binding.etNik.text.toString().trim()
        val kabupaten = binding.etKabupaten.text.toString().trim()
        val kecamatan = binding.etKecamatan.text.toString().trim()
        val desa = binding.etDesa.text.toString().trim()
        val rt = binding.etRt.text.toString().trim()
        val rw = binding.etRw.text.toString().trim()
        val status = binding.spStatus.selectedItem.toString()

        val jk = when (binding.rgJK.checkedRadioButtonId) {
            R.id.rbLaki -> "Laki-Laki"
            R.id.rbPerempuan -> "Perempuan"
            else -> ""
        }

        // Validasi semua kolom wajib diisi
        if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() ||
            kecamatan.isEmpty() || desa.isEmpty() || rt.isEmpty() ||
            rw.isEmpty() || jk.isEmpty()
        ) {
            Snackbar.make(binding.root, "Semua data harus diisi!", Snackbar.LENGTH_SHORT)
                .setBackgroundTint(Color.parseColor("#A5D6A7")) // hijau muda seperti gambar
                .setTextColor(Color.BLACK)
                .show()
            return
        }

        //Jika semua terisi, simpan data
        val data = "${daftarWarga.size + 1}. $nama ($jk) - $status\n" +
                "NIK: $nik\nAlamat: RT $rt/RW $rw, $desa, $kecamatan, $kabupaten\n"
        daftarWarga.add(data)
        tampilkanData()

        Snackbar.make(binding.root, "Data berhasil disimpan!", Snackbar.LENGTH_SHORT)
            .setBackgroundTint(Color.parseColor("#4CAF50"))
            .setTextColor(Color.WHITE)
            .show()

        resetInput()
    }

    // Fungsi untuk menampilkan daftar data
    private fun tampilkanData() {
        if (daftarWarga.isEmpty()) {
            binding.tvOutput.text = "Belum ada data warga yang tersimpan."
        } else {
            binding.tvOutput.text = daftarWarga.joinToString("\n\n")
        }
    }

    //Fungsi Reset Input
    private fun resetInput() {
        binding.etNama.text.clear()
        binding.etNik.text.clear()
        binding.etKabupaten.text.clear()
        binding.etKecamatan.text.clear()
        binding.etDesa.text.clear()
        binding.etRt.text.clear()
        binding.etRw.text.clear()
        binding.rgJK.clearCheck()
        binding.spStatus.setSelection(0)
    }

    //Fungsi Reset Data
    private fun resetData() {
        resetInput()
        daftarWarga.clear()
        tampilkanData()

        Snackbar.make(binding.root, "Semua data berhasil dihapus!", Snackbar.LENGTH_SHORT)
            .setBackgroundTint(Color.parseColor("#4CAF50"))
            .setTextColor(Color.WHITE)
            .show()
    }
}
