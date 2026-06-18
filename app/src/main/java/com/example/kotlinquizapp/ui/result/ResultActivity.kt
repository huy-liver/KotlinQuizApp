package com.example.kotlinquizapp.ui.result

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlinquizapp.data.Question
import com.example.kotlinquizapp.databinding.ActivityResultBinding
import com.example.kotlinquizapp.ui.main.MainActivity
import com.example.kotlinquizapp.utils.SharedPrefsHelper

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra("SCORE", 0)
        val time = intent.getIntExtra("TIME", 0)
        
        // Reconstruct Question list
        val ids = intent.getIntArrayExtra("IDS") ?: IntArray(0)
        val texts = intent.getStringArrayExtra("TEXTS") ?: emptyArray()
        val opt0 = intent.getStringArrayExtra("OPT0") ?: emptyArray()
        val opt1 = intent.getStringArrayExtra("OPT1") ?: emptyArray()
        val opt2 = intent.getStringArrayExtra("OPT2") ?: emptyArray()
        val opt3 = intent.getStringArrayExtra("OPT3") ?: emptyArray()
        val corrects = intent.getIntArrayExtra("CORRECTS") ?: IntArray(0)
        val exps = intent.getStringArrayExtra("EXPS") ?: emptyArray()
        val userAnswers = intent.getIntArrayExtra("USER_ANSWERS") ?: IntArray(0)
        
        val questions = mutableListOf<Question>()
        for (i in ids.indices) {
            questions.add(Question(ids[i], texts[i], listOf(opt0[i], opt1[i], opt2[i], opt3[i]), corrects[i], exps[i]))
        }

        setupUI(score, time)
        setupRecyclerView(questions, userAnswers.toList())
        saveScore(score)
        
        binding.btnRetry.setOnClickListener {
            finish()
        }
        
        binding.btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun setupUI(score: Int, time: Int) {
        val total = 10
        val percent = (score.toFloat() / total * 100).toInt()
        binding.tvFinalScore.text = "$score/$total ($percent%)"
        
        val minutes = time / 60
        val seconds = time % 60
        binding.tvTime.text = String.format("Thời gian: %02d:%02d", minutes, seconds)
    }

    private fun setupRecyclerView(questions: List<Question>, userAnswers: List<Int>) {
        val adapter = ReviewAdapter(questions, userAnswers)
        binding.rvReview.layoutManager = LinearLayoutManager(this)
        binding.rvReview.adapter = adapter
    }

    private fun saveScore(score: Int) {
        val prefs = SharedPrefsHelper(this)
        prefs.saveHighScore(score)
    }
}
