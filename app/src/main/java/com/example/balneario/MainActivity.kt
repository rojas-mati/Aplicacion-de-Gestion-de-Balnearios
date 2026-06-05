package com.example.balneario

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.balneario.R
import com.example.balneario.databinding.ActivityMainBinding
import com.google.zxing.integration.android.IntentIntegrator

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var IP:String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        IP = intent.extras?.getString("IP").orEmpty()
        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        binding.scann.setOnClickListener{
            startCamera()
        }
        binding.search.setOnClickListener {
            startSearch()
        }

    }
    private fun startCamera(){
        val integrator = IntentIntegrator(this)
            .setDesiredBarcodeFormats(IntentIntegrator.QR_CODE)
            .setPrompt("Scan QR-code of the Car")
            .initiateScan()
    }

    private fun startCarInfo(result:String){
        val intent = Intent(this, carInfo::class.java)
            .putExtra("INPUT_QR_CODE", result)
            .putExtra("IP", IP)
        startActivity(intent)
    }

    private fun startSearch(){
        val intent = Intent(this, search::class.java)
            .putExtra("IP", IP)
        startActivity(intent)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        val result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data)
        if (result != null) {
            if (result.contents == null) {
                Toast.makeText(this, "Cancel", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Scan complete ", Toast.LENGTH_LONG).show()
                startCarInfo(result.contents)
            }
        } else {

            super.onActivityResult(requestCode, resultCode, data)
        }

    }

}


