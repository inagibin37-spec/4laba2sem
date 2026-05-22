package com.example.a4labanagibin

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a4labanagibin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var counter: Int = 0
    private var imageCounter: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val button = findViewById<Button>(R.id.button)
        val textView = findViewById<TextView>(R.id.textView)
        val buttonCounter = findViewById<Button>(R.id.button_counter)
        val imageView = findViewById<ImageView>(R.id.imageView)

        button.setOnClickListener {
            textView.text = getString(R.string.hello_text)
        }

        buttonCounter.setOnClickListener {
            counter++
            textView.text = "Я нажал на кнопку $counter раз"
        }

        imageView.setOnClickListener {
            imageCounter++
            textView.text = "Кликов по картинке: $imageCounter"
        }
    }
}