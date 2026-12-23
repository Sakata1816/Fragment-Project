package com.example.fragmentlearn.presentation.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.fragmentlearn.R
import com.example.fragmentlearn.databinding.FragmentProfileBinding

/**
 * Экран демонстрирует связку Fragment + ViewModel + LiveData:
 * счётчик лайков хранится в [ProfileViewModel] и переживает поворот экрана,
 * в отличие от состояния на вкладке "Главная" ([com.example.fragmentlearn.presentation.home.HomeFragment]).
 */
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    // by viewModels() создаёт ViewModel, привязанный к жизненному циклу этого Fragment.
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.likeButton.setOnClickListener { viewModel.onLikeClicked() }

        // viewLifecycleOwner, а не this - иначе подписка переживёт onDestroyView и будет утечка.
        viewModel.likesCount.observe(viewLifecycleOwner) { count ->
            binding.likesCountTextView.text = getString(R.string.profile_likes_count, count)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}