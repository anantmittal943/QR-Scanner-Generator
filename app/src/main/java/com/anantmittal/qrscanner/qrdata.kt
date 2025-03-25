package com.anantmittal.qrscanner

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.anantmittal.qrscanner.databinding.ActivityQrdataBinding

class qrdata : AppCompatActivity() {

    private val binding: ActivityQrdataBinding by lazy {
        ActivityQrdataBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.qrResult.text = intent.getStringExtra("qr_result") ?: "No Data"

        binding.done.setOnClickListener {
            finish()
        }
    }
}