package com.example.greetingsapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.greetingsapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var binding : ActivityMainBinding
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //binding objek pada UI XML
//        val edSapa : EditText = findViewById(R.id.edSapa)
//        val btnSapa : Button = findViewById(R.id.btnSapa)
//        val tvSapa : TextView = findViewById(R.id.tvSapa)

        binding.btnSapa.setOnClickListener {
            var str : String = binding.edSapa.text.toString()
            binding.tvSapa.setText("Halo $str")
        }
    }
}