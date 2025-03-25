package com.anantmittal.qrscanner

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.anantmittal.qrscanner.databinding.ActivityMainBinding
import io.github.g00fy2.quickie.QRResult
import io.github.g00fy2.quickie.ScanQRCode
import io.github.g00fy2.quickie.config.ScannerConfig

class MainActivity : AppCompatActivity() {

    val TAG = "xyz"
    private val binding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    private val scanQrCodeLauncher = registerForActivityResult(ScanQRCode(), ::handleQRCodeResult) /*{ result ->
        Toast.makeText(this, "$result", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "$result")
    }*/

//    private lateinit var scanQrCodeLauncher: ActivityResultLauncher<ScannerConfig>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        scanQrCodeLauncher = registerForActivityResult(ScanQRCode(), ::handleQRCodeResult)

        binding.scanButton.setOnClickListener { scanQrCodeLauncher.launch(null) }
    }

    private fun handleQRCodeResult(result: QRResult) {
        when (result) {
            is QRResult.QRSuccess -> {
                val intent = Intent(this, qrdata::class.java).apply {
                    putExtra("qr_result", result.content.rawValue)
                }
                startActivity(intent)
//                Toast.makeText(this, "${result.content.rawValue}", Toast.LENGTH_SHORT).show()
                Log.d(TAG, "handleQRCodeResult: ${result.content}")
            }

            is QRResult.QRMissingPermission -> {
                Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show()
            }

            is QRResult.QRError -> {
                Toast.makeText(this, "${result.exception.message}", Toast.LENGTH_SHORT).show()
            }

            is QRResult.QRUserCanceled -> {
                Toast.makeText(this, "Scan Canceled", Toast.LENGTH_SHORT).show()
            }
        }
    }
}