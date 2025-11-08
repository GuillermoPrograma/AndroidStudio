package com.example.entrega2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Perfil : AppCompatActivity() {

    companion object {
        const val CLAVE_DST= "NOMBRE_RECIBIDO"
        const val CLAVE_DST2= "BIOGRAFIA_RECIBIDA"
    }

    override fun onCreate(savedInstanceState: Bundle?) {




        super.onCreate(savedInstanceState)
        val recibidoNombre = intent.getStringExtra(CLAVE_DST)
        val recibidoBiografia = intent.getStringExtra(CLAVE_DST2)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets





        }

        val imagen = findViewById<ImageView>(R.id.Imagen)
        imagen.visibility = View.GONE // Asi se oculta creo?
        val textoNombre = findViewById<TextView>(R.id.Nombre)
        val textoBiografia = findViewById<TextView>(R.id.Biografia)

        if (!recibidoNombre.isNullOrEmpty() && !recibidoBiografia.isNullOrEmpty()) //Solo si los dos itent llevan datos se actualiza
        {
            textoNombre.setText(recibidoNombre)
            textoBiografia.setText(recibidoBiografia)
            Toast.makeText(this, "Datos actualizados", Toast.LENGTH_SHORT).show()
            imagen.visibility = View.VISIBLE // ahora lo enseño
        }




        val botonperfil = findViewById<Button>(R.id.editarPerfil)
        botonperfil.setOnClickListener (View.OnClickListener {
            val intent = Intent(this, PantallaEdicion::class.java)

            startActivity(intent)

        }
        )
        val botonAtributo = findViewById<Button>(R.id.compartir)


        botonAtributo.setOnClickListener(View.OnClickListener {

            val atributo = findViewById<TextView>(R.id.Biografia).text.toString()
            val atributoCodificado = Uri.encode(atributo)
            val url ="https://www.google.com/search?q=$atributoCodificado"
            val intent =  Intent(Intent.ACTION_VIEW, Uri.parse(url))

            startActivity(intent)
        }
        )



    }
}