package com.bignerdranch.android.hvorenkov_pr33_pract2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.widget.AppCompatImageButton

class MainScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_screen)
        val likesButton = findViewById<AppCompatImageButton>(R.id.likes)
        val appsButton = findViewById<AppCompatImageButton>(R.id.apps_button)
        val forumButton = findViewById<AppCompatImageButton>(R.id.forumButton)

        likesButton.setOnClickListener {
            val intent = Intent(this, Sign_in_screen::class.java)
            startActivity(intent)
            finish()
        }

        appsButton.setOnClickListener {
            val intent = Intent(this, Movies_Screen::class.java)
            startActivity(intent)
        }

        forumButton.setOnClickListener {
            val intent = Intent(this, Chat_list_screen::class.java)
            startActivity(intent)
        }
    }
}