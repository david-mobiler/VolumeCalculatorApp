package com.david.volumecalculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CubeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cube)

        val textView: TextView = findViewById<TextView>(R.id.textView2)
        val result = findViewById<TextView>(R.id.textView3)
        val button = findViewById<Button>(R.id.btn)
        val editText = findViewById<EditText>(R.id.editText_Cube)

        button.setOnClickListener {
            var radius = editText.text.toString()
            var r= Integer.parseInt(radius)

            var volume = (4/3) * 3.141592 * r*r*r
            result.text = "V = $volume m^3"
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}