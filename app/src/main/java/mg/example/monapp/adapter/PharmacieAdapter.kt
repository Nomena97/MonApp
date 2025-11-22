package mg.example.monapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import mg.example.monapp.R
import mg.example.monapp.model.Pharmacie

class PharmacieAdapter(
    private val onDeleteClickListener: (Pharmacie) -> Unit,
    private val onEditClickListener: (Pharmacie) -> Unit
) : RecyclerView.Adapter<PharmacieAdapter.PharmacieViewHolder>() {

    private val listePharmacies = mutableListOf<Pharmacie>()

    // VueHolder : Contient les vues d'un élément de la liste
    inner class PharmacieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNom: TextView = itemView.findViewById(R.id.tv_nom_pharmacie)
        val tvAdresse: TextView = itemView.findViewById(R.id.tv_adresse)
        val tvContact: TextView = itemView.findViewById(R.id.tv_contact)
        val tvMedicaments: TextView = itemView.findViewById(R.id.tv_medicaments)
        val tvActivite: TextView = itemView.findViewById(R.id.tv_activite)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btn_delete)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btn_edit) // Bouton d'édition

        init {
            // Gestion de l'événement de suppression
            btnDelete.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onDeleteClickListener(listePharmacies[position])
                }
            }
            // Gestion de l'événement d'édition
            btnEdit.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onEditClickListener(listePharmacies[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PharmacieViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pharmacie, parent, false)
        return PharmacieViewHolder(view)
    }

    override fun onBindViewHolder(holder: PharmacieViewHolder, position: Int) {
        val currentPharmacie = listePharmacies[position]

        holder.tvNom.text = currentPharmacie.nom
        holder.tvAdresse.text = "Adresse : ${currentPharmacie.adresse}"
        holder.tvContact.text = "Contact : ${currentPharmacie.contact}"
        holder.tvActivite.text = "Heures : ${currentPharmacie.dateHeureActivite}"
        holder.tvMedicaments.text = "Médicaments : ${currentPharmacie.getMedicamentsAsString()}"
    }

    override fun getItemCount() = listePharmacies.size

    // Mise à jour de la liste
    fun submitList(newList: List<Pharmacie>) {
        listePharmacies.clear()
        listePharmacies.addAll(newList)
        notifyDataSetChanged()
    }
}