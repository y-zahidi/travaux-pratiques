package com.example.tp07

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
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

        val spinner = findViewById<Spinner>(R.id.spinnerFiliere)
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf("CI 1", "CI 2", "CI 3"))
            .also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        findViewById<Button>(R.id.btnValider).setOnClickListener { valider() }
    }

    private fun valider() {
        val champNom = findViewById<EditText>(R.id.editNom)
        val champEmail = findViewById<EditText>(R.id.editEmail)
        val champTel = findViewById<EditText>(R.id.editTelephone)
        val nom = champNom.text.toString().trim()
        val email = champEmail.text.toString().trim()
        val telephone = champTel.text.toString().trim()
        val radio = findViewById<RadioGroup>(R.id.groupMode)
        val accepte = findViewById<CheckBox>(R.id.checkConditions)

        if (nom.isEmpty()) {
            champNom.error = "Nom obligatoire"
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            champEmail.error = "E-mail invalide"
            return
        }
        if (!Regex("^0[5-7]\\d{8}$").matches(telephone)) {
            champTel.error = "Téléphone invalide (ex. 0612345678)"
            return
        }
        if (radio.checkedRadioButtonId == View.NO_ID) {
            Toast.makeText(this, "Choisissez une modalité", Toast.LENGTH_SHORT).show()
            return
        }
        if (!accepte.isChecked) {
            Toast.makeText(this, "Veuillez accepter les conditions", Toast.LENGTH_SHORT).show()
            return
        }

        val mode = findViewById<RadioButton>(radio.checkedRadioButtonId).text
        val filiere = findViewById<Spinner>(R.id.spinnerFiliere).selectedItem
        AlertDialog.Builder(this)
            .setTitle("Inscription validée")
            .setMessage("Nom : $nom\nE-mail : $email\nTéléphone : $telephone\nFilière : $filiere\nModalité : $mode")
            .setPositiveButton("OK", null)
            .show()
    }
}
