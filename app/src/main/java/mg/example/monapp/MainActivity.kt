package mg.example.monapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import mg.example.monapp.adapter.PharmacieAdapter
import mg.example.monapp.databinding.ActivityMainBinding
import mg.example.monapp.dialog.AddEditPharmacieDialog
import mg.example.monapp.model.Medicament // Ajouté si manquant
import mg.example.monapp.model.Pharmacie

class MainActivity : AppCompatActivity() {

    // Déclaration de la variable de View Binding
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PharmacieAdapter
    private val listePharmacies = mutableListOf<Pharmacie>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialisation du View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialisation des données
        initialiserDonneesExemples()

        // 1. Initialisation de l'Adapter
        adapter = PharmacieAdapter(
            onDeleteClickListener = { pharmacie -> showDeleteConfirmation(pharmacie) },
            onEditClickListener = { pharmacie -> showAddEditDialog(pharmacie) }
        )

        // 2. Initialisation et configuration du RecyclerView
        binding.pharmacieRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.pharmacieRecyclerView.adapter = adapter
        adapter.submitList(listePharmacies.toList())

        // 3. Gestion du bouton flottant d'ajout
        binding.fabAddPharmacie.setOnClickListener {
            showAddEditDialog(null)
        }
    }

    // Le reste des méthodes...
    private fun initialiserDonneesExemples() {
        // ... (Vos données d'exemple ici)
        listePharmacies.add(
            Pharmacie(
                nom = "Pharmacie Centrale",
                adresse = "123 Avenue des Lilas",
                contact = "01 45 67 89 00",
                medicaments = listOf(Medicament("Paracétamol", 20)),
                dateHeureActivite = "Lun-Sam : 8h-20h"
            )
        )
    }

    // ... (Méthodes showAddEditDialog et showDeleteConfirmation)
    private fun showAddEditDialog(pharmacieToEdit: Pharmacie?) {
        // ... (Logique pour le dialogue)
        val onSave: (Pharmacie) -> Unit = { pharmacie ->
            if (pharmacieToEdit == null) {
                listePharmacies.add(pharmacie)
            } else {
                val index = listePharmacies.indexOfFirst { it.id == pharmacie.id }
                if (index != -1) listePharmacies[index] = pharmacie
            }
            adapter.submitList(listePharmacies.toList())
            Toast.makeText(this, if (pharmacieToEdit == null) "Ajouté" else "Modifié", Toast.LENGTH_SHORT).show()
        }
        AddEditPharmacieDialog(pharmacieToEdit, onSave).show(supportFragmentManager, "dialog")
    }

    private fun showDeleteConfirmation(pharmacie: Pharmacie) {
        // ... (Logique de suppression)
        AlertDialog.Builder(this)
            .setTitle("Confirmer la suppression")
            .setMessage("Voulez-vous vraiment supprimer la pharmacie ${pharmacie.nom} ?")
            .setPositiveButton("Oui") { _, _ ->
                listePharmacies.remove(pharmacie)
                adapter.submitList(listePharmacies.toList())
                Toast.makeText(this, "Pharmacie supprimée.", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Non", null)
            .show()
    }
}