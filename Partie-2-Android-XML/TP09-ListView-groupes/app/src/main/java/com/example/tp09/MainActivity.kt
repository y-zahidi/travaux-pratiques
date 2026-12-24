package com.example.tp09

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val groupes = listOf(
        Groupe("CI 1", 32),
        Groupe("CI 2", 28),
        Groupe("CI 3", 24),
        Groupe("CI 4", 30),
        Groupe("CI 5", 26),
    )
    private var filtres = groupes

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<View>(R.id.root)
        val left = root.paddingLeft
        val top = root.paddingTop
        val right = root.paddingRight
        val bottom = root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(left + bars.left, top + bars.top, right + bars.right, bottom + bars.bottom)
            insets
        }
        ViewCompat.requestApplyInsets(root)

        val liste = findViewById<ListView>(R.id.groupesView)
        val editRecherche = findViewById<EditText>(R.id.editRecherche)
        liste.adapter = GroupeAdapter(this, filtres)
        liste.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Groupe ${filtres[position].code}", Toast.LENGTH_SHORT).show()
        }

        editRecherche.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val filtre = s?.toString().orEmpty().trim()
                filtres = if (filtre.isEmpty()) {
                    groupes
                } else {
                    groupes.filter { it.code.contains(filtre, ignoreCase = true) }
                }
                liste.adapter = GroupeAdapter(this@MainActivity, filtres)
            }
        })
    }
}
