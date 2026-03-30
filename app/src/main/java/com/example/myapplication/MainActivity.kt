package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/*
 IMAD5112 Assignment 1 - Social Spark App

 This app requires the user to enter a time of day
 and gives a simple social suggestion based on the time of day entered.

 References:
 1. Google LLC, "Android Developers," 2024.
     Available: https://developer.android.com

 2. JetBrains, "Kotlin Language Documentation," 2024.
     Available: https://kotlinlang.org
*/

class MainActivity : AppCompatActivity() {

//Declaration
lateinit var etTimeInput: EditText
lateinit var tvSuggestion: TextView
lateinit var btnGetSpark: Button
lateinit var btnReset: Button

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

    // Connect variables to XML IDs
    etTimeInput = findViewById(R.id.etTimeInput)
    tvSuggestion = findViewById(R.id.tvSuggestion)
    btnGetSpark = findViewById(R.id.btnGetSpark)
    btnReset = findViewById(R.id.btnReset)

    // Button to show suggestion
    btnGetSpark.setOnClickListener {

        val time = etTimeInput.text.toString().trim().lowercase()

        // if statement for empty input
        if (time == "") {
            tvSuggestion.text = "Please enter a time of day."

        } else {

            // when statement for different times
            when (time) {

                "morning" ->
                    tvSuggestion.text =
                        "Send a Good morning text to a family member."

                "mid-morning" ->
                    tvSuggestion.text =
                        "Reach out to a colleague with a quick Thank you."

                "afternoon" ->
                    tvSuggestion.text =
                        "Share a funny meme or interesting link with a friend."

                "snack-time" ->
                    tvSuggestion.text =
                        "Send a quick thinking of you message."

                "dinner" ->
                    tvSuggestion.text =
                        "Call a friend or relative for a 5-minute catch-up."

                "night", "evening", "after dinner" ->
                    tvSuggestion.text =
                        "Leave a thoughtful comment on a friend's post."

                else ->
                    tvSuggestion.text =
                        "Invalid input. Try Morning, Afternoon, Dinner or Night."
            }
        }
    }

    // Reset button clears input and output
    btnReset.setOnClickListener {
        etTimeInput.setText("")
        tvSuggestion.text = ""
    }
}
}

