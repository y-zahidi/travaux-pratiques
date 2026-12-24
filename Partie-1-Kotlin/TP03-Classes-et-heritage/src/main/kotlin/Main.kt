fun main() {
    println("\nTP03 — Classes, objets et héritage")
    println("\nExercice 1 — Étudiants")
    val salma = Etudiant("Alami", "Salma", 15.5)
    val omar = Etudiant("Benali", "Omar")
    salma.afficher(); omar.afficher()

    println("\nExercice 2 — Compte bancaire")
    val compte = Compte("Salma Alami", 500.0)
    println("Dépôt accepté : ${compte.deposer(250.0)}")
    println("Retrait de 100 DH accepté : ${compte.retirer(100.0)}")
    println("Retrait excessif accepté : ${compte.retirer(10_000.0)}")
    println("${compte.titulaire} — solde : %.2f DH".format(compte.solde))

    println("\nExercice 3 — Personnel ISMAGI")
    val personnes: List<Personne> = listOf(
        EtudiantPersonnel("Salma Alami", "CI 2"),
        Formateur("Zakaria Loulid", "Développement Android"),
        EtudiantPersonnel("Omar Benali", "CI 1")
    )
    personnes.forEach { println("${it.presentation()} [Rôle : ${it.role()}]") }
}
