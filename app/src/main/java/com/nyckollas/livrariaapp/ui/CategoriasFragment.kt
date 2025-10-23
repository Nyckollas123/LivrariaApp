
package com.nyckollas.livrariaapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nyckollas.livrariaapp.databinding.FragmentCategoriasFragmentBinding

class CategoriasFragment : Fragment() {
    private var _binding: FragmentCategoriasFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCategoriasFragmentBinding.inflate(inflater, container, false)
        binding.textView.text = "CategoriasFragment – mostra lista de categorias fictícias"
        return binding.root
    }
}
