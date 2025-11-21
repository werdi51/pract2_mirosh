package com.bignerdranch.android.hvorenkov_pr33_pract2

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.widget.AppCompatImageButton

class Chat_list_screen : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_list_screen)

        val button=findViewById<AppCompatImageButton>(R.id.start)

        button.setOnClickListener {
            val intent = Intent(this, Sign_in_screen::class.java)

            startActivity(intent)
        }

    }
}