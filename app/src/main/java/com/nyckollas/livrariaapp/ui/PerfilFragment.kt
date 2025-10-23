
package com.nyckollas.livrariaapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nyckollas.livrariaapp.databinding.FragmentPerfilFragmentBinding

class PerfilFragment : Fragment() {
    private var _binding: FragmentPerfilFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPerfilFragmentBinding.inflate(inflater, container, false)
        binding.textView.text = "PerfilFragment – mostra perfil do usuário fictício"
        return binding.root
    }
}
