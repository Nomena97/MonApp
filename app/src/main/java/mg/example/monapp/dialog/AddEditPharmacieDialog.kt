package mg.example.monapp.dialog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import mg.example.monapp.R
import mg.example.monapp.model.Medicament
import mg.example.monapp.model.Pharmacie
import java.util.*

class AddEditPharmacieDialog(
    private val pharmacieToEdit: Pharmacie? = null,
    private val onSaveListener: (Pharmacie) -> Unit
) : DialogFragment() {

    private lateinit var etNom: EditText
    private lateinit var etAdresse: EditText
    private lateinit var etContact: EditText
    private lateinit var etMedicaments: EditText
    private lateinit var etActivite: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Définir le layout XML du dialogue
        return inflater.inflate(R.layout.dialog_add_edit_pharmacie, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dialog?.setTitle(if (pharmacieToEdit == null) "Ajouter Pharmacie" else "Modifier Pharmacie")

        // Initialisation des vues
        etNom = view.findViewById(R.id.et_nom)
        etAdresse = view.findViewById(R.id.et_adresse)
        etContact = view.findViewById(R.id.et_contact)
        etMedicaments = view.findViewById(R.id.et_medicaments)
        etActivite = view.findViewById(R.id.et_activite)
        btnSave = view.findViewById(R.id.btn_save_pharmacie)
        btnCancel = view.findViewById(R.id.btn_cancel_pharmacie)

        // Si on est en mode édition, pré-remplir les champs
        pharmacieToEdit?.let { pharmacie ->
            etNom.setText(pharmacie.nom)
            etAdresse.setText(pharmacie.adresse)
            etContact.setText(pharmacie.contact)
            etActivite.setText(pharmacie.dateHeureActivite)
            etMedicaments.setText(pharmacie.getMedicamentsAsString())
        }

        btnSave.setOnClickListener {
            savePharmacie()
        }

        btnCancel.setOnClickListener {
            dismiss()
        }
    }

    private fun savePharmacie() {
        val nom = etNom.text.toString().trim()
        val adresse = etAdresse.text.toString().trim()
        val contact = etContact.text.toString().trim()
        val medicamentsStr = etMedicaments.text.toString().trim()
        val activite = etActivite.text.toString().trim()

        if (nom.isEmpty() || adresse.isEmpty() || medicamentsStr.isEmpty()) {
            Toast.makeText(context, "Nom, Adresse et Médicaments sont requis.", Toast.LENGTH_SHORT).show()
            return
        }

        // Simuler la conversion des médicaments (nom, quantite=10 par défaut)
        val medicamentsList = medicamentsStr.split(Regex("\\s*,\\s*"))
            .map { Medicament(it.replaceFirstChar { char -> char.uppercase(Locale.ROOT) }, 10) }
            .filter { it.nom.isNotBlank() }

        // Créer ou mettre à jour l'objet Pharmacie
        val newOrUpdatedPharmacie = pharmacieToEdit?.apply {
            this.nom = nom
            this.adresse = adresse
            this.contact = contact
            this.medicaments = medicamentsList
            this.dateHeureActivite = activite
        } ?: Pharmacie(
            nom = nom,
            adresse = adresse,
            contact = contact,
            medicaments = medicamentsList,
            dateHeureActivite = activite
        )

        onSaveListener(newOrUpdatedPharmacie)
        dismiss()
    }
}