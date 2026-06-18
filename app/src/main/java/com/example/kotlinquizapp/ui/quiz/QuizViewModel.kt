package com.example.kotlinquizapp.ui.quiz

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinquizapp.data.Question
import com.example.kotlinquizapp.data.QuizRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {
    private val repository = QuizRepository()
    private var timerJob: Job? = null

    private var questions: List<Question> = emptyList()
    var userAnswers = mutableListOf<Int>()
    private var startTimeMillis: Long = 0

    private val _currentQuestionIndex = MutableLiveData<Int>()
    val currentQuestionIndex: LiveData<Int> get() = _currentQuestionIndex

    private val _currentQuestion = MutableLiveData<Question>()
    val currentQuestion: LiveData<Question> get() = _currentQuestion

    private val _timeLeft = MutableLiveData<Int>()
    val timeLeft: LiveData<Int> get() = _timeLeft

    private val _isAnswerSubmitted = MutableLiveData<Boolean>()
    val isAnswerSubmitted: LiveData<Boolean> get() = _isAnswerSubmitted

    private val _selectedOptionIndex = MutableLiveData<Int>()
    val selectedOptionIndex: LiveData<Int> get() = _selectedOptionIndex

    private val _score = MutableLiveData<Int>(0)
    val score: LiveData<Int> get() = _score
    
    private val _isQuizFinished = MutableLiveData<Boolean>()
    val isQuizFinished: LiveData<Boolean> get() = _isQuizFinished

    val totalQuestions = 10

    fun startQuiz(topic: String) {
        questions = repository.getQuestionsByTopic(topic)
        userAnswers.clear()
        _score.value = 0
        _currentQuestionIndex.value = 0
        startTimeMillis = System.currentTimeMillis()
        _isQuizFinished.value = false
        loadQuestion()
    }

    private fun loadQuestion() {
        val index = _currentQuestionIndex.value ?: 0
        if (index < questions.size) {
            _currentQuestion.value = questions[index]
            _isAnswerSubmitted.value = false
            _selectedOptionIndex.value = -1
            startTimer()
        } else {
            _isQuizFinished.value = true
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        _timeLeft.value = 30
        timerJob = viewModelScope.launch {
            while ((_timeLeft.value ?: 0) > 0) {
                delay(1000)
                _timeLeft.value = (_timeLeft.value ?: 1) - 1
            }
            // Hết giờ
            submitAnswer(-1)
        }
    }

    fun submitAnswer(selectedIndex: Int) {
        if (_isAnswerSubmitted.value == true) return
        timerJob?.cancel()
        
        _selectedOptionIndex.value = selectedIndex
        _isAnswerSubmitted.value = true
        userAnswers.add(selectedIndex)

        val correctIndex = _currentQuestion.value?.correctOptionIndex
        if (selectedIndex == correctIndex) {
            _score.value = (_score.value ?: 0) + 1
        }
    }

    fun nextQuestion() {
        _currentQuestionIndex.value = (_currentQuestionIndex.value ?: 0) + 1
        loadQuestion()
    }
    
    fun getCompletionTime(): Int {
        return ((System.currentTimeMillis() - startTimeMillis) / 1000).toInt()
    }
    
    fun getQuestions() = questions
}
