package com.example.kotlinquizapp.ui.result

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlinquizapp.R
import com.example.kotlinquizapp.data.Question
import com.example.kotlinquizapp.databinding.ItemReviewBinding

class ReviewAdapter(
    private val questions: List<Question>,
    private val userAnswers: List<Int>
) : RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    inner class ReviewViewHolder(val binding: ItemReviewBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemReviewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ReviewViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val question = questions[position]
        // Mảng userAnswers có thể ngắn hơn questions nếu người dùng chưa kịp trả lời
        val userAnswer = if (position < userAnswers.size) userAnswers[position] else -1

        with(holder.binding) {
            tvReviewQuestion.text = "${position + 1}. ${question.text}"
            
            if (userAnswer == -1) {
                tvUserAnswer.text = "Bạn chọn: (Hết giờ)"
                tvUserAnswer.setTextColor(ContextCompat.getColor(root.context, R.color.colorWrong))
            } else {
                val ansChar = ('A' + userAnswer).toString()
                tvUserAnswer.text = "Bạn chọn: $ansChar. ${question.options[userAnswer]}"
                if (userAnswer == question.correctOptionIndex) {
                    tvUserAnswer.setTextColor(ContextCompat.getColor(root.context, R.color.colorCorrect))
                } else {
                    tvUserAnswer.setTextColor(ContextCompat.getColor(root.context, R.color.colorWrong))
                }
            }

            val correctChar = ('A' + question.correctOptionIndex).toString()
            tvCorrectAnswer.text = "Đáp án đúng: $correctChar. ${question.options[question.correctOptionIndex]}"
            tvExplanation.text = "Giải thích: ${question.explanation}"
        }
    }

    override fun getItemCount(): Int = questions.size
}
