package com.example.fullyfunctionalapp

import android.content.Intent
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.widget.Button
import android.net.Uri
import android.net.wifi.ScanResult
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class secondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        val btncall=findViewById<Button>(R.id.buttoncall)

        btncall.setOnClickListener {
             val phoneNumber="8200696055"
            val intent= Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")}
                startActivity(intent)
            }

       val cardapp=findViewById<CardView>(R.id.cardapp)
        cardapp.setOnClickListener {
            val intent = Intent(this, information::class.java)
            startActivity(intent)
        }

        val cardweb=findViewById<CardView>(R.id.cardweb)
        cardweb.setOnClickListener {
            val intent= Intent(this, web::class.java)
            startActivity(intent)
        }

        val cardios=findViewById<CardView>(R.id.carios)
        cardios.setOnClickListener {
            val intent= Intent(this, ios::class.java)
            startActivity(intent)
        }

        val cardml=findViewById<CardView>(R.id.cardml)
        cardml.setOnClickListener {
            val intent= Intent(this, ml::class.java)
            startActivity(intent)
        }

        val cardblock=findViewById<CardView>(R.id.cardblock)
        cardblock.setOnClickListener {
            val intent= Intent(this, block::class.java)
            startActivity(intent)
        }

        val cardweb3=findViewById<CardView>(R.id.cardweb3)
        cardweb3.setOnClickListener {
            val intent= Intent(this, webb::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}