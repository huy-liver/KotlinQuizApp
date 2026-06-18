package com.example.kotlinquizapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.kotlinquizapp.databinding.ActivityMainBinding
import com.example.kotlinquizapp.ui.quiz.QuizActivity

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeViewModel()
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadHighScore()
    }

    private fun setupUI() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, viewModel.topics)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerTopics.adapter = adapter

        binding.btnStart.setOnClickListener {
            val selectedTopic = binding.spinnerTopics.selectedItem.toString()
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("TOPIC", selectedTopic)
            startActivity(intent)
        }
    }

    private fun observeViewModel() {
        viewModel.highScore.observe(this) { score ->
            binding.tvHighScore.text = "Điểm cao nhất: \$score/10"
        }
    }
}
