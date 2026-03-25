package com.example.catalogoprodutos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProdutoAdapter(private val lista: List<Produto>) :
    RecyclerView.Adapter<ProdutoAdapter.ViewHolder>() {

    // Representa cada item da lista
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nome: TextView = view.findViewById(R.id.txtNome)
        val preco: TextView = view.findViewById(R.id.txtPreco)
        val imagem: ImageView = view.findViewById(R.id.imgProduto)
    }

    // Cria o layout do item
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produto, parent, false)
        return ViewHolder(view)
    }

    // Quantidade de itens
    override fun getItemCount(): Int = lista.size

    // Liga os dados ao layout
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produto = lista[position]

        holder.nome.text = produto.nome
        holder.preco.text = "R$ %.2f".format(produto.preco)
        holder.imagem.setImageResource(produto.imagem)
    }
}