package com.example.fragmentlearn.presentation.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.fragmentlearn.R
import com.example.fragmentlearn.databinding.FragmentHomeBinding

/**
 * Самый простой экран стека: никакого ViewModel, никакого хранения состояния -
 * Fragment сам держит View (через ViewBinding) и сам реагирует на клик.
 * Состояние теряется при повороте экрана - в этом сознательный контраст с [ProfileFragment].
 */
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    // View живут только между onCreateView и onDestroyView, поэтому binding - nullable снаружи.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.greetButton.setOnClickListener {
            val name = binding.nameEditText.text.toString().trim()
            binding.titleTextView.text = if (name.isEmpty()) {
                getString(R.string.home_greeting_empty)
            } else {
                getString(R.string.home_greeting, name)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // обнуляем ссылку на View, чтобы не утекла память
    }
}