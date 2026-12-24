package com.example.tp10

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ProduitAdapter(
    private val onClick: (Produit) -> Unit,
) : ListAdapter<Produit, ProduitAdapter.ProduitHolder>(DIFF) {

    class ProduitHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nom: TextView = view.findViewById(R.id.txtNom)
        val prix: TextView = view.findViewById(R.id.txtPrix)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProduitHolder {
        val vue = LayoutInflater.from(parent.context).inflate(R.layout.item_produit, parent, false)
        return ProduitHolder(vue)
    }

    override fun onBindViewHolder(holder: ProduitHolder, position: Int) {
        val produit = getItem(position)
        holder.nom.text = produit.nom
        holder.prix.text = holder.itemView.context.getString(R.string.prix_produit, produit.prix)
        holder.itemView.setOnClickListener { onClick(produit) }
    }

    fun filtrer(source: List<Produit>, requete: String) {
        val q = requete.trim()
        val resultat = if (q.isEmpty()) {
            source
        } else {
            source.filter { it.nom.contains(q, ignoreCase = true) }
        }
        submitList(resultat)
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Produit>() {
            override fun areItemsTheSame(oldItem: Produit, newItem: Produit): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Produit, newItem: Produit): Boolean =
                oldItem == newItem
        }
    }
}
