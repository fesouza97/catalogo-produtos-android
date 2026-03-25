package com.example.catalogoprodutos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottom = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        carregarFragment("eletronicos")

        bottom.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_eletronicos -> carregarFragment("eletronicos")
                R.id.nav_roupas -> carregarFragment("roupas")
                R.id.nav_livros -> carregarFragment("livros")
            }
            true
        }
    }

    private fun carregarFragment(categoria: String) {
        val fragment = ListaFragment()
        val bundle = Bundle()
        bundle.putString("categoria", categoria)
        fragment.arguments = bundle

        supportFragmentManager.beginTransaction()
            .replace(R.id.frameContainer, fragment)
            .commit()
    }
}