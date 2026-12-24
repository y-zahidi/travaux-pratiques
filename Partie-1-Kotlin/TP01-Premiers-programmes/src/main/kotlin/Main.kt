fun main() {
    while (true) {
        println("\nTP01 — Premiers programmes Kotlin")
        println("1. Fiche étudiant  2. Facture  3. Conversion Celsius/Fahrenheit  0. Quitter")
        when (val choix = readLine()?.trim()) {
            null, "0" -> return
            "1" -> ficheEtudiant()
            "2" -> facture()
            "3" -> conversion()
            else -> println("Choix invalide : $choix")
        }
    }
}

private fun ficheEtudiant() {
    val nom = "Alami"
    val prenom = "Salma"
    val filiere = "CI 2"
    var age = 20
    age++
    println("Étudiante : $prenom $nom, filière $filiere, âge : $age ans.")
}

private fun facture() {
    print("Nom du produit : ")
    val produit = readLine()?.trim().orEmpty()
    if (produit.isEmpty()) { println("Le nom du produit est obligatoire."); return }
    print("Prix unitaire HT : ")
    val prix = readLine()?.trim()?.replace(',', '.')?.toDoubleOrNull()
    if (prix == null || !prix.isFinite() || prix < 0.0) { println("Saisissez un prix positif ou nul."); return }
    print("Quantité : ")
    val quantite = readLine()?.trim()?.toIntOrNull()
    if (quantite == null || quantite <= 0) { println("La quantité doit être positive."); return }
    val htBrut = prix * quantite
    val remise = if (htBrut >= 500.0) htBrut * 0.10 else 0.0
    val ht = htBrut - remise
    val tva = ht * 0.20
    val ttc = ht + tva
    if (remise > 0.0) {
        println("Produit : $produit | HT brut : %.2f DH | Remise (10%%) : -%.2f DH | HT net : %.2f DH | TVA (20%%) : %.2f DH | Total TTC : %.2f DH".format(htBrut, remise, ht, tva, ttc))
    } else {
        println("Produit : $produit | Total HT : %.2f DH | TVA (20%%) : %.2f DH | Total TTC : %.2f DH".format(ht, tva, ttc))
    }
}

private fun conversion() {
    print("Température en °C : ")
    val celsius = readLine()?.trim()?.replace(',', '.')?.toDoubleOrNull()
    if (celsius == null || !celsius.isFinite()) { println("Saisie invalide : entrez un nombre."); return }
    val fahrenheit = celsius * 9.0 / 5.0 + 32.0
    println("%.1f °C = %.1f °F".format(celsius, fahrenheit))
}
