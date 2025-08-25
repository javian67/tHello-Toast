package com.example.hellotoast

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.hellotoast.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // tombol Count
        binding.btnCount.setOnClickListener {
            counter++
            binding.tvCounter.text = counter.toString()
        }

        // tombol Toast
        binding.btnToast.setOnClickListener {
            Toast.makeText(this, "Angka sekarang: $counter", Toast.LENGTH_SHORT).show()
        }
    }
}
