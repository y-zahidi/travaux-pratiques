class Etudiant(val nom: String, val prenom: String, var moyenne: Double) {
    init {
        require(moyenne.isFinite() && moyenne in 0.0..20.0) { "La moyenne doit être comprise entre 0.0 et 20.0." }
    }
    constructor(nom: String, prenom: String) : this(nom, prenom, 0.0)
    fun estAdmis() = moyenne >= 10.0
    fun afficher() = println("$prenom $nom — moyenne : %.2f/20 — %s".format(moyenne, if (estAdmis()) "Admis" else "Ajourné"))
}

class Compte(val titulaire: String, soldeInitial: Double) {
    init {
        require(soldeInitial.isFinite() && soldeInitial >= 0.0) { "Le solde initial doit être positif ou nul." }
    }
    var solde: Double = soldeInitial
        private set
    fun deposer(montant: Double): Boolean {
        if (!montant.isFinite() || montant <= 0.0) return false
        solde += montant
        return true
    }
    fun retirer(montant: Double): Boolean {
        if (!montant.isFinite() || montant <= 0.0 || montant > solde) return false
        solde -= montant
        return true
    }
}

abstract class Personne(val nom: String) {
    abstract fun role(): String
    open fun presentation() = "Bonjour, je m’appelle $nom."
}
class EtudiantPersonnel(nom: String, val filiere: String) : Personne(nom) {
    override fun role() = "Étudiant en $filiere"
    override fun presentation() = "${super.presentation()} Je suis étudiant en $filiere."
}
class Formateur(nom: String, val specialite: String) : Personne(nom) {
    override fun role() = "Formateur en $specialite"
    override fun presentation() = "${super.presentation()} Je suis formateur en $specialite."
}
