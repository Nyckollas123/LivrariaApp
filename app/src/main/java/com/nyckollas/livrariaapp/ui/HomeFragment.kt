
package com.nyckollas.livrariaapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nyckollas.livrariaapp.databinding.FragmentHomeFragmentBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeFragmentBinding.inflate(inflater, container, false)
        binding.textView.text = "HomeFragment – mostra lista de livros fictícios"
        return binding.root
    }
}
