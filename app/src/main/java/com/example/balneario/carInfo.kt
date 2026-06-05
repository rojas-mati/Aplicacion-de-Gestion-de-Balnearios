package com.example.balneario

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.balneario.databinding.ActivityCarInfoBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

abstract class carInfo : AppCompatActivity() {
    private lateinit var binding:ActivityCarInfoBinding

    private var IP:String =""
    private var ID:String =""

    abstract var server:ServerBalneario

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        IP = intent.extras?.getString("IP").orEmpty()
        ID = intent.extras?.getString("INPUT_QR_CODE").orEmpty()
        server = makeServerBalnearioFactory(IP)
        binding = ActivityCarInfoBinding.inflate(layoutInflater)

        setContentView(binding.root)


        viewVehicleInfo(ID)
        viewUserInfo(ID)
    }
    private fun viewVehicleInfo(ID:String){
        lifecycleScope.launch(Dispatchers.IO){
            val call = async { server.getInfoVehicleByID(ID) }.await()
            withContext(Dispatchers.Main){
                if (call.isSuccessful) {
                    binding.licensePlate.text = call.body()?.licensePlate
                    if (call.body()?.position != null) {
                        binding.carLot.text = call.body()?.position.orEmpty()
                        binding.getPosition.visibility = View.GONE
                    }
                    binding.getPosition.setOnClickListener {
                        watchCarLot(call.body()!!)
                    }
                    binding.getPosition.visibility = View.VISIBLE
                    binding.carLot.visibility = View.GONE
                }
            }
        }

    }
    private fun viewUserInfo(ID:String){
        lifecycleScope.launch(Dispatchers.IO){
            val call = async { server.getInfoUserByID(ID) }.await()
            withContext(Dispatchers.Main){
                if (call.isSuccessful) {
                    binding.nameClient.text = call.body()?.name
                    binding.CUILClient.text = call.body()?.CUIL
                    binding.entryTimestamp.text = call.body()?.entryTimestamp
                    binding.endOfStay.text = call.body()?.endOfStay
                    binding.tentNumber.text = call.body()?.tentNumber.toString()
                }
            }
        }
    }

    private fun watchCarLot(vehicleInfo:ArticleCar){
        val intent = Intent(this, carLot::class.java)
            .putExtra("IP", IP)
            .putExtra("ID",ID)
            .putExtra("LICENSE_PLATE", vehicleInfo.licensePlate)
            startActivity(intent)
        startActivity(intent)
    }
}