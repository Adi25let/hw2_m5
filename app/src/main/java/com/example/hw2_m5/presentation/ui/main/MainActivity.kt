package com.example.hw2_m5.presentation.ui.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.hw2_m5.databinding.ActivityMainBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CounterViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        /*
        viewModel.counterData.observe(this) { counterData ->
            binding.tvCounter.text = counterData.count.toString()
            binding.tvCounterTest.text = "Count: ${counterData.count}"
        }*/

        /*  binding.btnPlus.setOnClickListener { viewModel.increment() }
        binding.btnMinus.setOnClickListener { viewModel.decrement() }
        binding.btnReset.setOnClickListener { viewModel.reset() }
    }*/

        /* override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }*/
    }
}