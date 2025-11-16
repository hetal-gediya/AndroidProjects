package com.devdroid.exp

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val buttondark = findViewById<Button>(R.id.btndark)
        val buttonpurple = findViewById<Button>(R.id.btnpurple)
        val buttonblue = findViewById<Button>(R.id.btnblue)
        val buttonlightblue = findViewById<Button>(R.id.btnlightblue)
        val buttongreen = findViewById<Button>(R.id.btngreen)
        val buttonyellow = findViewById<Button>(R.id.btnyellow)
        val buttonorange = findViewById<Button>(R.id.btnorange)
        val buttonred = findViewById<Button>(R.id.btnred)
        val layout = findViewById<LinearLayout>(R.id.LinearLayout)

        buttondark.setOnClickListener {
            layout.setBackgroundResource(R.color.black)

        }
        buttonpurple.setOnClickListener {
            layout.setBackgroundResource(R.color.purple_700)

        }
        buttonblue.setOnClickListener {
            layout.setBackgroundResource(R.color.blue_900)

        }
        buttonlightblue.setOnClickListener {
            layout.setBackgroundResource(R.color.blue_400)

        }
        buttongreen.setOnClickListener {
            layout.setBackgroundResource(R.color.green_800)

        }
        buttonyellow.setOnClickListener {
            //change ti light mode
            layout.setBackgroundResource(R.color.yellow_200)
        }
        buttonorange.setOnClickListener {
            layout.setBackgroundResource(R.color.orange_400)

        }
        buttonred.setOnClickListener {
            layout.setBackgroundResource(R.color.red_400)

        }
    }
}