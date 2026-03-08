package com.example.primeraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            userInfo()
        }

    }

}

@Composable
fun userInfo() {

    Column {

        Text(text = "Bienvenido a la aplicación")

        Text(text = "Nombre: Luisa Gonzalez")

        Text(text = "Programa: Analisis y desarrollo de software")

        Text(text = "Institución: SENA")

    }

}




