package com.example.fragmentlearn.presentation.screens

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.fragmentlearn.R
import com.example.fragmentlearn.databinding.FragmentExBinding

class ExFragment : Fragment(R.layout.fragment_ex) {

    private var _binding: FragmentExBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentExBinding.bind(view)

        binding.exCompose.setContent {
            ExScreen()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}