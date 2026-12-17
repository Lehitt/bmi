package com.example.bmi

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiView : ViewModel() {
    var weightInput by  mutableStateOf("")
    var heightInput by  mutableStateOf("")


    val height: Float
        get() = heightInput.toFloatOrNull() ?: 0f

    val weight: Float
        get() = weightInput.toFloatOrNull() ?: 0f

    val result: Float
        get() = if (height > 0f && weight > 0f) {
            weight / (height*height)
        } else {
            0f
        }
}