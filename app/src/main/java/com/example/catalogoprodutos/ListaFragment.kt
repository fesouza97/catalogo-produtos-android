package com.example.catalogoprodutos

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaFragment : Fragment(R.layout.fragment_lista) {

    private lateinit var recycler: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recycler = view.findViewById(R.id.recyclerProdutos)

        val categoria = arguments?.getString("categoria")

        val lista = when (categoria) {
            "eletronicos" -> getEletronicos()
            "roupas" -> getRoupas()
            else -> getLivros()
        }

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = ProdutoAdapter(lista)
    }

    private fun getEletronicos(): List<Produto> {
        return listOf(
            Produto("Celular", 2500.0, android.R.drawable.ic_menu_camera),
            Produto("Notebook", 4500.0, android.R.drawable.ic_menu_camera)
        )
    }

    private fun getRoupas(): List<Produto> {
        return listOf(
            Produto("Camiseta", 80.0, android.R.drawable.ic_menu_gallery),
            Produto("Calça", 120.0, android.R.drawable.ic_menu_gallery)
        )
    }

    private fun getLivros(): List<Produto> {
        return listOf(
            Produto("Livro Kotlin", 90.0, android.R.drawable.ic_menu_agenda),
            Produto("Livro Android", 120.0, android.R.drawable.ic_menu_agenda)
        )
    }
}