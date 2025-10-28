package com.alya.pmob_post4

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.alya.pmob_post4.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari intent (jika ada)
        val detailText = intent.getStringExtra("DETAIL_TEXT")
        binding.tvDetail.text = detailText ?: "Tidak ada data"
    }
}
