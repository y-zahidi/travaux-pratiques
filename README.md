# Travaux pratiques — Kotlin et Android XML

Les 13 TP du cours [Kotlin et Android XML (ISMAGI)](https://loulid-zakaria.github.io/kotlin-pour-android/xml_kotlin.html), exercices et bonus compris. Chaque dossier est un projet Gradle indépendant.

## Partie 1 — Fondamentaux de Kotlin

| TP | Sujet |
|---|---|
| [TP01](Partie-1-Kotlin/TP01-Premiers-programmes) | Premiers programmes : fiche étudiant, facture, conversion |
| [TP02](Partie-1-Kotlin/TP02-Controle-et-fonctions) | Structures de contrôle et fonctions |
| [TP03](Partie-1-Kotlin/TP03-Classes-et-heritage) | Classes, objets et héritage |

## Partie 2 — Développement Android avec XML

| TP | Sujet |
|---|---|
| [TP04](Partie-2-Android-XML/TP04-Premiere-application) | Première application : carte étudiante |
| [TP05](Partie-2-Android-XML/TP05-Tableau-de-bord) | Layouts et widgets : tableau de bord |
| [TP06](Partie-2-Android-XML/TP06-Compteur-interactif) | Gestion des événements : compteur |
| [TP07](Partie-2-Android-XML/TP07-Formulaire-inscription) | Formulaire d’inscription et validation |
| [TP08](Partie-2-Android-XML/TP08-Profil-etudiant) | Activities et Intents : profil étudiant |
| [TP09](Partie-2-Android-XML/TP09-ListView-groupes) | ListView et adaptateur personnalisé |
| [TP10](Partie-2-Android-XML/TP10-RecyclerView-produits) | RecyclerView : catalogue de produits |
| [TP11](Partie-2-Android-XML/TP11-Styles-Material) | Ressources, styles et Material Design |
| [TP12](Partie-2-Android-XML/TP12-Vue-personnalisee) | Canvas et vue personnalisée |
| [TP13](Partie-2-Android-XML/TP13-Stockage-local) | Stockage local : préférences et fichiers |

## Lancer les projets

**TP01 à TP03** — ouvrir le dossier du TP dans IntelliJ IDEA et exécuter `main()`, ou en ligne de commande depuis ce dossier :

```
./gradlew run --console=plain
```

Le projet utilise le JDK 21 ; Gradle le télécharge s’il n’est pas installé.

**TP04 à TP13** — ouvrir le dossier du TP dans Android Studio (SDK Android 37), puis lancer l’application sur un émulateur ou un téléphone sous Android 7.0 (API 24) ou plus récent.
