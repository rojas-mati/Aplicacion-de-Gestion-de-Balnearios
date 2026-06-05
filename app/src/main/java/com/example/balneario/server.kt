package com.example.balneario

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.balneario.databinding.ActivityServerBinding

class server : AppCompatActivity() {
    private lateinit var binding: ActivityServerBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityServerBinding.inflate(layoutInflater)

        val textInit:String = binding.IP.text.toString()

        setContentView(binding.root)
        binding.start.setOnClickListener {
            if (binding.IP.text.toString() != textInit) {
                val intent = Intent(this, MainActivity::class.java)
                    .putExtra("IP", binding.IP.text.toString())
                startActivity(intent)
            }else
                Toast.makeText(this, "IP NONE", Toast.LENGTH_LONG).show()

        }
    }
}