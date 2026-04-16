package com.example.custommenu

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // onCreate es lo primero que se ejecuta al abrir la app
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Primero le decimos a la Actividad qué archivo XML va a cargar
        setContentView(R.layout.activity_main)

        // 2. AHORA SÍ, ya que la pantalla existe, buscamos tu menú por su ID
        val menu = findViewById<CustomMenuView>(R.id.miMenuPersonalizado)

        // 3. Y finalmente llenamos los valores para tu demostración
        menu.actualizarConfiguracion("Clase de Alondra Chavez", "#FF5733")
    }
}