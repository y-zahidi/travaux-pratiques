package com.example.tp08

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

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

        val nom = intent.getStringExtra(EXTRA_NOM) ?: "Étudiant"
        val filiere = intent.getStringExtra(EXTRA_FILIERE) ?: "CI 2"

        findViewById<TextView>(R.id.txtBienvenue).text = getString(R.string.bienvenue, nom)
        findViewById<TextView>(R.id.txtFiliere).text = getString(R.string.filiere_profil, filiere)

        findViewById<Button>(R.id.btnPartager).setOnClickListener {
            val partage = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "$nom — $filiere (ISMAGI)")
            }
            startActivity(Intent.createChooser(partage, "Partager le profil"))
        }

        findViewById<Button>(R.id.btnRetour).setOnClickListener { finish() }
    }

    override fun onStart() { super.onStart(); Log.d("TP08", "ProfilActivity onStart") }
    override fun onResume() { super.onResume(); Log.d("TP08", "ProfilActivity onResume") }
    override fun onPause() { Log.d("TP08", "ProfilActivity onPause"); super.onPause() }
    override fun onStop() { Log.d("TP08", "ProfilActivity onStop"); super.onStop() }

    companion object {
        const val EXTRA_NOM = "nom"
        const val EXTRA_FILIERE = "filiere"
    }
}
