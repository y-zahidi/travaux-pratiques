package com.example.tp13

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var nom: EditText
    private lateinit var note: EditText
    private lateinit var note2: EditText
    private lateinit var txtDate: TextView
    private lateinit var statut: TextView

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

        nom = findViewById(R.id.editNom)
        note = findViewById(R.id.editNote)
        note2 = findViewById(R.id.editNote2)
        txtDate = findViewById(R.id.txtDate)
        statut = findViewById(R.id.txtStatut)

        restaurer()
        findViewById<Button>(R.id.btnEnregistrer).setOnClickListener { enregistrer() }
        findViewById<Button>(R.id.btnEffacer).setOnClickListener { effacer() }
    }

    private fun enregistrer() {
        try {
            val horodatage = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
            getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit {
                putString(KEY_NOM, nom.text.toString().trim())
                putString(KEY_DATE, horodatage)
            }
            openFileOutput(FICHIER_NOTE1, MODE_PRIVATE)
                .bufferedWriter(Charsets.UTF_8)
                .use { it.write(note.text.toString()) }
            openFileOutput(FICHIER_NOTE2, MODE_PRIVATE)
                .bufferedWriter(Charsets.UTF_8)
                .use { it.write(note2.text.toString()) }
            txtDate.text = getString(R.string.derniere_modification, horodatage)
            statut.setText(R.string.enregistre)
        } catch (_: IOException) {
            statut.setText(R.string.ecriture_impossible)
        }
    }

    private fun restaurer() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        nom.setText(prefs.getString(KEY_NOM, "").orEmpty())
        val date = prefs.getString(KEY_DATE, "").orEmpty()
        txtDate.text = if (date.isNotEmpty()) getString(R.string.derniere_modification, date) else ""

        note.setText(lireFichierInterne(FICHIER_NOTE1))
        note2.setText(lireFichierInterne(FICHIER_NOTE2))
        if (nom.text.isNotEmpty() || note.text.isNotEmpty() || note2.text.isNotEmpty()) {
            statut.setText(R.string.donnees_restaurees)
        }
    }

    private fun lireFichierInterne(nomFichier: String): String {
        if (!fileList().contains(nomFichier)) return ""
        return try {
            openFileInput(nomFichier).bufferedReader(Charsets.UTF_8).use { it.readText() }
        } catch (_: IOException) {
            statut.setText(R.string.lecture_impossible)
            ""
        }
    }

    private fun effacer() {
        for (fichier in listOf(FICHIER_NOTE1, FICHIER_NOTE2)) {
            if (fileList().contains(fichier) && !deleteFile(fichier)) {
                statut.setText(R.string.effacement_impossible)
                return
            }
        }
        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit { clear() }
        nom.text.clear()
        note.text.clear()
        note2.text.clear()
        txtDate.text = ""
        statut.setText(R.string.efface)
    }

    companion object {
        private const val PREFS_NAME = "profil"
        private const val KEY_NOM = "nom"
        private const val KEY_DATE = "date_modification"
        private const val FICHIER_NOTE1 = "note.txt"
        private const val FICHIER_NOTE2 = "note2.txt"
    }
}
