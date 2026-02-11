package com.david.volumecalculatorapp

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val gridView: GridView = findViewById<GridView>(R.id.gridView)


        var shape1:Shape = Shape(R.drawable.cube, "Cube")
        var shape2:Shape = Shape(R.drawable.prism, "Prism")
        var shape3:Shape = Shape(R.drawable.cylinder, "Cylinder")

        val gridItems = listOf<Shape>(
            shape1, shape2,shape3
        )

        val customAdapter = MyCustomAdapter(this, gridItems)
        gridView.adapter = customAdapter

        gridView.setOnItemClickListener{ _, _, position, _ ->
            val clickedItem = customAdapter.getItem(position)
            if(clickedItem?.shapeName.equals("Cube"))
            {
                val i = Intent(this, CubeActivity::class.java)
                startActivity(i)
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}