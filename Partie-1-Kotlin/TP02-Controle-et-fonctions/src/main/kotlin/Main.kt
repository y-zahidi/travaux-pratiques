fun main() {
    while (true) {
        println("\nTP02 — Structures de contrôle et fonctions")
        println("1. Mention  2. Table de multiplication  3. Statistiques de notes  0. Quitter")
        when (val choix = readLine()?.trim()) {
            null, "0" -> return
            "1" -> exerciceMention()
            "2" -> exerciceTable()
            "3" -> exerciceStatistiques()
            else -> println("Choix invalide : $choix")
        }
    }
}

fun mention(note: Double): String = when {
    note >= 16.0 -> "Très bien"
    note >= 12.0 -> "Bien"
    note >= 10.0 -> "Passable"
    else -> "Ajourné"
}

private fun exerciceMention() {
    val note = lireNote("Note sur 20 : ") ?: run {
        println("La note doit être comprise entre 0 et 20.")
        return
    }
    println("Résultat : ${mention(note)}")
}

fun afficherTable(n: Int, decroissant: Boolean = false) {
    val facteurs = if (decroissant) 10 downTo 1 else 1..10
    for (i in facteurs) println("$n × $i = ${n.toLong() * i}")
}

private fun exerciceTable() {
    print("Entier : ")
    val n = readLine()?.trim()?.toIntOrNull()
    if (n == null) { println("Saisie invalide."); return }
    println("Ordre croissant :"); afficherTable(n)
    println("Ordre décroissant :"); afficherTable(n, decroissant = true)
}

fun calculerMoyenne(notes: DoubleArray): Double {
    var somme = 0.0
    for (note in notes) somme += note
    return if (notes.isNotEmpty()) somme / notes.size else 0.0
}

fun calculerMin(notes: DoubleArray): Double {
    var min = notes[0]
    for (note in notes) {
        if (note < min) min = note
    }
    return min
}

fun calculerMax(notes: DoubleArray): Double {
    var max = notes[0]
    for (note in notes) {
        if (note > max) max = note
    }
    return max
}

private fun exerciceStatistiques() {
    val notes = DoubleArray(5)
    var index = 0
    while (index < notes.size) {
        print("Note ${index + 1}/5 (0–20) : ")
        val ligne = readLine() ?: return
        val note = ligne.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() && it in 0.0..20.0 }
        if (note != null) {
            notes[index] = note
            index++
        } else {
            println("La note doit être comprise entre 0 et 20.")
        }
    }
    val moyenne = calculerMoyenne(notes)
    val admis = notes.count { it >= 10.0 }
    val min = calculerMin(notes)
    val max = calculerMax(notes)
    println("Moyenne : %.2f/20 — notes ≥ 10 : %d sur 5 — Min : %.2f — Max : %.2f".format(moyenne, admis, min, max))
}

private fun lireNote(prompt: String): Double? {
    print(prompt)
    val note = readLine()?.trim()?.replace(',', '.')?.toDoubleOrNull() ?: return null
    return note.takeIf { it.isFinite() && it in 0.0..20.0 }
}
