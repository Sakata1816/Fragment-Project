package com.example.fragmentlearn.presentation.settings

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.edit
import androidx.fragment.app.Fragment
import com.example.fragmentlearn.R
import androidx.navigation.fragment.findNavController
import com.example.fragmentlearn.databinding.FragmentExBinding
import com.example.fragmentlearn.databinding.FragmentSettingsBinding
import com.example.fragmentlearn.presentation.screens.ExScreen

/**
 * Экран демонстрирует самое простое постоянное хранилище старого стека - SharedPreferences.
 * В отличие от ViewModel (переживает только поворот экрана), значение здесь переживает
 * полный перезапуск приложения, потому что физически лежит в файле на диске.
 */
class SettingsFragment : Fragment(R.layout.fragment_ex) {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        Log.d("Settings", "onViewCreated")
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentSettingsBinding.bind(view)

        binding.settingsCompose.setContent {
            Log.d("Settings", "onComposeCreated")
            SettingsScreen(
                navigateDestination = {
                    findNavController().navigate(R.id.exFragment)
                }
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}