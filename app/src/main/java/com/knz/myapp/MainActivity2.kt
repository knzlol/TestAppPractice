package com.knz.myapp // Проверьте, что тут ваш package!

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.knz.myapp.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMain2Binding
// 123
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        // val text : TextView = findViewById(R.id.tv_Hello)
        val message = intent.getIntExtra("msg", 0)
        binding.tvHello.text = message.toString()
    }
}