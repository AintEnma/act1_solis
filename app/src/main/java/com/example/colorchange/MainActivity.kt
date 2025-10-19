package com.example.colorchange

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var rootLayout: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        rootLayout = findViewById(R.id.rootLayout)


        findViewById<Button>(R.id.btnRed).setOnClickListener(this)
        findViewById<Button>(R.id.btnOrange).setOnClickListener(this)
        findViewById<Button>(R.id.btnYellow).setOnClickListener(this)
        findViewById<Button>(R.id.btnGreen).setOnClickListener(this)
        findViewById<Button>(R.id.btnBlue).setOnClickListener(this)
        findViewById<Button>(R.id.btnViolet).setOnClickListener(this)
    }

    override fun onClick(view: View?) {

        val color = when (view?.id) {
            R.id.btnRed -> Color.RED
            R.id.btnOrange -> Color.rgb(255, 165, 0)
            R.id.btnYellow -> Color.YELLOW
            R.id.btnGreen -> Color.GREEN
            R.id.btnBlue -> Color.BLUE
            R.id.btnViolet -> Color.rgb(127, 0, 225)
            else -> Color.TRANSPARENT
        }

        rootLayout.setBackgroundColor(color)
    }
}
