package com.example.balneario

import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.ColorUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.balneario.databinding.ActivityCarLotBinding

class carLot : AppCompatActivity() {
    private lateinit var binding:ActivityCarLotBinding
    private val IP:String = intent.extras?.getString("IP").orEmpty()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCarLotBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        val licensePlate=intent.extras?.getString("LICENSE_PLATE").orEmpty()
        if (licensePlate == ""){
            binding.main.setBackgroundColor( Color.parseColor("#F2C55C"))
            binding.carLot.text = "@string/alreadyHasPosition"
        }
        val carLot = getCarLot(licensePlate)

        if (carLot == "NO_FREE_POSITIONS"){
            binding.main.setBackgroundColor( Color.parseColor("#9E2927"))
            binding.carLot.text = "@string/noFreePositions"
        }

        binding.main.setBackgroundColor( Color.parseColor("#3DDC84"))
        binding.carLot.text = carLot

    }
    private fun getCarLot(licensePlate:String):String{
        return "NO_FREE_POSITIONS"
    }
}