package com.example.entrega2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.entrega2.R.id.editarPerfil

class PantallaEdicion : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_edicion)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val textoNombre = findViewById<TextView>(R.id.Nombre)
        val textoBiografia = findViewById<TextView>(R.id.Biografia)
        val botonGuardoCambios = findViewById<Button>(R.id.button2)
        botonGuardoCambios.setOnClickListener (View.OnClickListener {
            val intent = Intent(this,
                Perfil::class.java)
            intent.putExtra(Perfil.CLAVE_DST, textoNombre.text.toString())
            intent.putExtra(Perfil.CLAVE_DST2, textoBiografia.text.toString())
            startActivity(intent)

        }
        )
        }
}