package com.example.tp06

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var score = 0
    private lateinit var txtCompteur: TextView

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

        score = savedInstanceState?.getInt(KEY_SCORE) ?: 0
        txtCompteur = findViewById(R.id.txtCompteur)
        afficher()

        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            score = (score + 1).coerceAtMost(100)
            afficher()
        }
        findViewById<Button>(R.id.btnPlus).setOnLongClickListener {
            score = (score + 10).coerceAtMost(100)
            afficher()
            true
        }
        findViewById<Button>(R.id.btnPlus5).setOnClickListener {
            score = (score + 5).coerceAtMost(100)
            afficher()
        }
        findViewById<Button>(R.id.btnMoins).setOnClickListener {
            score = (score - 1).coerceAtLeast(0)
            afficher()
        }
        findViewById<Button>(R.id.btnReset).setOnClickListener {
            score = 0
            afficher()
            Toast.makeText(this, "Compteur réinitialisé", Toast.LENGTH_SHORT).show()
        }
    }

    private fun afficher() {
        txtCompteur.text = getString(R.string.valeur_compteur, score)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_SCORE, score)
        super.onSaveInstanceState(outState)
    }

    companion object {
        private const val KEY_SCORE = "score"
    }
}
