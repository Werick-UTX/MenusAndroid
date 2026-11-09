package com.utxicotepec.menusandroid

import android.os.Bundle
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class Hoja3ContextualActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView
    private lateinit var btnMenu: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja3_contextual)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))

        txtResultado = findViewById(R.id.txtResultado)
        btnMenu = findViewById(R.id.btnMenu)

        // ZONA A: aquí van las instrucciones del tutorial que van dentro de onCreate
        btnMenu.setOnClickListener { vista ->
            mostrarPopupMenu(vista)
        }
    }

    // ZONA B: aquí van las funciones del tutorial que van FUERA de onCreate
    private fun mostrarPopupMenu(vistaAncla: View) {
        val popup = PopupMenu(this, vistaAncla)
        popup.menuInflater.inflate(R.menu.menu_hoja2, popup.menu)

        popup.setOnMenuItemClickListener { item: MenuItem ->
            when (item.itemId) {
                R.id.editar -> {
                    txtResultado.text = "Seleccionaste: Editar"
                    true
                }
                R.id.delete -> {
                    txtResultado.text = "Seleccionaste: Eliminar"
                    true
                }
                else -> false
            }
        }

        popup.show()
    }
}
