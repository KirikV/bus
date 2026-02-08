package com.example.bus

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    val MAX_PASS = 50
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val b1: Button = findViewById(R.id.button1)
        val b2: Button = findViewById(R.id.button2)
        val t: TextView = findViewById(R.id.textV)
        val t2: TextView = findViewById(R.id.textV2)
        val bReset: Button = findViewById(R.id.button3)


        fun numberCounter(delta: Int) {
            val currentCounter = t.text.toString().toInt()
            val result = currentCounter + delta
            t.text = result.toString()
            when (result) {
                0 -> {
                    t2.text = "Пассажиров нет, заходите!"
                    t2.setTextColor(Color.BLACK)
                }

                MAX_PASS -> {
                    t2.text = "Мест нет, двери закрываются"
                    t2.setTextColor(Color.RED)
                }

                else -> {
                    t2.text = "Остальось мест: ${MAX_PASS - result}"
                    t2.setTextColor(Color.BLUE)
                }
            }
            if (result == MAX_PASS) {
                bReset.visibility = View.VISIBLE
            } else
                bReset.visibility = View.GONE


            b1.isEnabled = result > 0
            b2.isEnabled = result < MAX_PASS
        }
        numberCounter(0)


        b1.setOnClickListener {
            numberCounter(-1)
        }

        b2.setOnClickListener {
            numberCounter(1)
        }

        bReset.setOnClickListener {
            t.text = "0"
            numberCounter(0)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}