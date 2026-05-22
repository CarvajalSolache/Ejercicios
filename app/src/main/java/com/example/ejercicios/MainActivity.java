package com.example.ejercicios;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void irA14A(View v) {
        startActivity(new Intent(this, Ejercicio14A.class));
    }

    public void irA14B(View v) {
        startActivity(new Intent(this, Ejercicio14B.class));
    }

    public void irA15(View v) {
        startActivity(new Intent(this, Ejercicio15.class));
    }

    public void irA16(View v) {
        startActivity(new Intent(this, Ejercicio16.class));
    }
}