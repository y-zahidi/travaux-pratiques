package com.example.tp10

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private val produits = listOf(
        Produit(1, "Clavier", 150.0),
        Produit(2, "Souris", 80.0),
        Produit(3, "Écran", 1200.0),
        Produit(4, "Casque", 250.0),
        Produit(5, "Clé USB", 90.0),
        Produit(6, "Webcam", 320.0),
        Produit(7, "Imprimante", 980.0),
        Produit(8, "Scanner", 640.0),
    )

    private var modeGrille = false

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

        val recycler = findViewById<RecyclerView>(R.id.produitsView)
        val adapter = ProduitAdapter { produit ->
            Toast.makeText(this, "${produit.nom} : ${produit.prix} DH", Toast.LENGTH_SHORT).show()
        }
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        adapter.submitList(produits)

        findViewById<EditText>(R.id.editRecherche).addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                adapter.filtrer(produits, s?.toString().orEmpty())
            }
        })

        val btnGrille = findViewById<Button>(R.id.btnGrille)
        btnGrille.setOnClickListener {
            modeGrille = !modeGrille
            recycler.layoutManager = if (modeGrille) {
                GridLayoutManager(this, 2)
            } else {
                LinearLayoutManager(this)
            }
            btnGrille.text = if (modeGrille) "Liste" else "Grille 2"
        }
    }
}
