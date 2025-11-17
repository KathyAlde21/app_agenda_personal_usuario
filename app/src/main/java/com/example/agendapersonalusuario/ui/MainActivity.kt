package com.example.agendapersonalusuario.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.agendapersonalusuario.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    // lateinit: dependencia inicializada en onCreate
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // apply: configurar objeto recién creado (ViewBinding)
        binding = ActivityMainBinding.inflate(layoutInflater).apply {
            // also: side-effect sin cambiar el receiver (ej: logs si quisieras)
            root.also { /* Log.d("MainActivity", "Binding listo") */ }
        }

        // run: evita variable temporal para setContentView
        binding.run {
            setContentView(root)
        }
        // with: cuando ya tienes un receiver claro (binding)
        with(binding) {
            // No necesitamos configurar nada más aquí por ahora.
        }
    }
}