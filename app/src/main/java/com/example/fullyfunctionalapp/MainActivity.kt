package com.example.fullyfunctionalapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.VideoView
import android.net.Uri
import android.view.View
import android.widget.MediaController
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnIntent=findViewById<Button>(R.id.button1)

        btnIntent.setOnClickListener {
            intent= Intent(applicationContext, secondActivity::class.java)
            startActivity(intent)
        }
        val videogo=findViewById<VideoView>(R.id.videogo)

        val videoPath = "android.resource://" + packageName + "/" + R.raw.lets_go
        val uri = Uri.parse(videoPath)

        videogo.setVideoURI(uri)
        videogo.setOnPreparedListener {
            mediaPlayer -> mediaPlayer.isLooping=true
        }
        videogo.start()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}