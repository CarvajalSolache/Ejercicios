package com.example.ejercicios;

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun irA14A(v: View?) {
        startActivity(Intent(this, Ejercicio14A::class.java))
    }

    fun irA14B(v: View?) {
        startActivity(Intent(this, Ejercicio14B::class.java))
    }

    fun irA15(v: View?) {
        startActivity(Intent(this, Ejercicio15::class.java))
    }

    fun irA16(v: View?) {
        startActivity(Intent(this, Ejercicio16::class.java))
    }
}