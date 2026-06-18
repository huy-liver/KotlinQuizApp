package com.example.kotlinquizapp.ui.quiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.kotlinquizapp.R
import com.example.kotlinquizapp.databinding.ActivityQuizBinding
import com.example.kotlinquizapp.ui.result.ResultActivity

class QuizActivity : AppCompatActivity() {
    private lateinit var binding: ActivityQuizBinding
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val topic = intent.getStringExtra("TOPIC") ?: "Kotlin Basics"
        if (savedInstanceState == null) {
            viewModel.startQuiz(topic)
        }

        setupButtons()
        observeViewModel()
    }

    private fun setupButtons() {
        val options = listOf(binding.btnOption0, binding.btnOption1, binding.btnOption2, binding.btnOption3)
        options.forEachIndexed { index, button ->
            button.setOnClickListener {
                viewModel.submitAnswer(index)
            }
        }

        binding.btnNext.setOnClickListener {
            viewModel.nextQuestion()
        }
    }

    private fun observeViewModel() {
        viewModel.currentQuestionIndex.observe(this) { index ->
            binding.tvProgress.text = "Câu hỏi ${index + 1}/${viewModel.totalQuestions}"
            binding.progressBar.progress = index + 1
            resetOptionsUI()
            binding.tvFeedback.visibility = View.GONE
            binding.btnNext.visibility = View.GONE
        }

        viewModel.currentQuestion.observe(this) { question ->
            binding.tvQuestion.text = question.text
            binding.btnOption0.text = "A. ${question.options[0]}"
            binding.btnOption1.text = "B. ${question.options[1]}"
            binding.btnOption2.text = "C. ${question.options[2]}"
            binding.btnOption3.text = "D. ${question.options[3]}"
        }

        viewModel.timeLeft.observe(this) { time ->
            binding.tvTimer.text = "${time}s"
            if (time <= 5) {
                binding.tvTimer.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
            } else {
                binding.tvTimer.setTextColor(ContextCompat.getColor(this, R.color.black))
            }
        }

        viewModel.isAnswerSubmitted.observe(this) { isSubmitted ->
            if (isSubmitted) {
                showFeedback()
                binding.btnNext.visibility = View.VISIBLE
                setOptionsEnabled(false)
            } else {
                setOptionsEnabled(true)
            }
        }

        viewModel.isQuizFinished.observe(this) { finished ->
            if (finished) {
                finishQuiz()
            }
        }
    }

    private fun showFeedback() {
        val question = viewModel.currentQuestion.value ?: return
        val selected = viewModel.selectedOptionIndex.value ?: -1
        val correct = question.correctOptionIndex

        val options = listOf(binding.btnOption0, binding.btnOption1, binding.btnOption2, binding.btnOption3)
        
        if (selected != -1) {
            if (selected == correct) {
                options[selected].setBackgroundColor(ContextCompat.getColor(this, R.color.colorCorrect))
                binding.tvFeedback.text = "Chính xác! ${question.explanation}"
                binding.tvFeedback.setTextColor(ContextCompat.getColor(this, R.color.colorCorrect))
            } else {
                options[selected].setBackgroundColor(ContextCompat.getColor(this, R.color.colorWrong))
                options[correct].setBackgroundColor(ContextCompat.getColor(this, R.color.colorCorrect))
                binding.tvFeedback.text = "Sai! Đáp án đúng là ${('A' + correct)}. ${question.explanation}"
                binding.tvFeedback.setTextColor(ContextCompat.getColor(this, R.color.colorWrong))
            }
        } else {
            // Hết giờ
            options[correct].setBackgroundColor(ContextCompat.getColor(this, R.color.colorCorrect))
            binding.tvFeedback.text = "Hết giờ! Đáp án đúng là ${('A' + correct)}. ${question.explanation}"
            binding.tvFeedback.setTextColor(ContextCompat.getColor(this, R.color.colorWrong))
        }
        binding.tvFeedback.visibility = View.VISIBLE
    }

    private fun resetOptionsUI() {
        val options = listOf(binding.btnOption0, binding.btnOption1, binding.btnOption2, binding.btnOption3)
        options.forEach {
            it.setBackgroundColor(ContextCompat.getColor(this, android.R.color.transparent))
        }
    }

    private fun setOptionsEnabled(enabled: Boolean) {
        binding.btnOption0.isEnabled = enabled
        binding.btnOption1.isEnabled = enabled
        binding.btnOption2.isEnabled = enabled
        binding.btnOption3.isEnabled = enabled
    }

    private fun finishQuiz() {
        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("SCORE", viewModel.score.value ?: 0)
            putExtra("TIME", viewModel.getCompletionTime())
            
            val qList = viewModel.getQuestions()
            val uAns = viewModel.userAnswers
            
            val ids = IntArray(qList.size) { qList[it].id }
            val texts = Array(qList.size) { qList[it].text }
            val option0s = Array(qList.size) { qList[it].options[0] }
            val option1s = Array(qList.size) { qList[it].options[1] }
            val option2s = Array(qList.size) { qList[it].options[2] }
            val option3s = Array(qList.size) { qList[it].options[3] }
            val corrects = IntArray(qList.size) { qList[it].correctOptionIndex }
            val exps = Array(qList.size) { qList[it].explanation }
            
            putExtra("IDS", ids)
            putExtra("TEXTS", texts)
            putExtra("OPT0", option0s)
            putExtra("OPT1", option1s)
            putExtra("OPT2", option2s)
            putExtra("OPT3", option3s)
            putExtra("CORRECTS", corrects)
            putExtra("EXPS", exps)
            putExtra("USER_ANSWERS", uAns.toIntArray())
        }
        startActivity(intent)
        finish()
    }
}
