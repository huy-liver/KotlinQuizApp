package com.example.kotlinquizapp.ui.main

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.kotlinquizapp.utils.SharedPrefsHelper

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsHelper = SharedPrefsHelper(application)
    
    private val _highScore = MutableLiveData<Int>()
    val highScore: LiveData<Int> get() = _highScore

    val topics = listOf("Kotlin Basics", "Android UI")

    init {
        loadHighScore()
    }

    fun loadHighScore() {
        _highScore.value = prefsHelper.getHighScore()
    }
}
