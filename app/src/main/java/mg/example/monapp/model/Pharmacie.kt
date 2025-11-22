package mg.example.monapp.model

import java.io.Serializable

data class Pharmacie(
    val id: Long = System.currentTimeMillis(), // ID unique pour la gestion
    var nom: String,
    var adresse: String,
    var contact: String,
    var medicaments: List<Medicament>, // Liste d'objets Medicament
    var dateHeureActivite: String
) : Serializable {

    // Méthode utilitaire pour afficher les médicaments sous forme de chaîne pour l'affichage
    fun getMedicamentsAsString(): String {
        return medicaments.joinToString(separator = ", ") { it.nom }
    }
}