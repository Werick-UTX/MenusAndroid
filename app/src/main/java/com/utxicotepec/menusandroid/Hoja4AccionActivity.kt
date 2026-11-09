package com.utxicotepec.menusandroid

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class Hoja4AccionActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView
    private lateinit var btnMenu: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja4_accion)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))

        txtResultado = findViewById(R.id.txtResultado)
        btnMenu = findViewById(R.id.btnMenu)

        // ZONA A: Al presionar el ImageButton se activa el PopupMenu
        btnMenu.setOnClickListener { vista ->
            mostrarPopupMenuConGrupo(vista)
        }
    }

    // ZONA B: Función que maneja el menú con grupos
    private fun mostrarPopupMenuConGrupo(vistaAncla: View) {
        val popup = PopupMenu(this, vistaAncla)
        popup.menuInflater.inflate(R.menu.menu_hoja4, popup.menu)

        popup.setOnMenuItemClickListener { item: MenuItem ->
            when (item.itemId) {
                R.id.menu_save -> {
                    txtResultado.text = "Acción: Guardar"
                    true
                }
                R.id.opcion_rojo -> {
                    item.isChecked = true
                    txtResultado.text = "Modo activo: Rojo"
                    true
                }
                R.id.opcion_azul -> {
                    item.isChecked = true
                    txtResultado.text = "Modo activo: Azul"
                    true
                }
                else -> false
            }
        }

        popup.show()
    }
}