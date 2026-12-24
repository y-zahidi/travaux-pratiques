package com.example.tp08

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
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

        val editNom = findViewById<EditText>(R.id.editNom)
        val spinnerFiliere = findViewById<Spinner>(R.id.spinnerFiliere)
        spinnerFiliere.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            listOf("CI 1", "CI 2", "CI 3"),
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        findViewById<Button>(R.id.btnOuvrir).setOnClickListener {
            val nom = editNom.text.toString().trim()
            if (nom.isEmpty()) {
                editNom.error = "Nom obligatoire"
                return@setOnClickListener
            }
            val filiere = spinnerFiliere.selectedItem.toString()
            val intention = Intent(this, ProfilActivity::class.java).apply {
                putExtra(ProfilActivity.EXTRA_NOM, nom)
                putExtra(ProfilActivity.EXTRA_FILIERE, filiere)
            }
            startActivity(intention)
        }
    }

    override fun onStart() { super.onStart(); Log.d("TP08", "MainActivity onStart") }
    override fun onResume() { super.onResume(); Log.d("TP08", "MainActivity onResume") }
    override fun onPause() { Log.d("TP08", "MainActivity onPause"); super.onPause() }
    override fun onStop() { Log.d("TP08", "MainActivity onStop"); super.onStop() }
}
