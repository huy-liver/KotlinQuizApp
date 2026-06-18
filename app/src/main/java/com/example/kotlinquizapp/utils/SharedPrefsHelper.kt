package com.example.kotlinquizapp.utils

import android.content.Context
import android.content.SharedPreferences

class SharedPrefsHelper(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("QuizPrefs", Context.MODE_PRIVATE)

    fun getHighScore(): Int {
        return prefs.getInt("HIGH_SCORE", 0)
    }

    fun saveHighScore(score: Int) {
        if (score > getHighScore()) {
            prefs.edit().putInt("HIGH_SCORE", score).apply()
        }
    }
}
