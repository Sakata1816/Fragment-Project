package com.example.fragmentlearn.presentation.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fragmentlearn.databinding.FragmentFavoritesBinding

/**
 * Экран со списком - демонстрирует связку RecyclerView + Adapter + ViewHolder,
 * основной способ показывать список данных в старом View-стеке (аналог LazyColumn в Compose).
 * Список статичный и описывает сами кусочки этого стека - см. [FavoriteItem].
 */
class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.favoritesRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.favoritesRecyclerView.adapter = FavoritesAdapter(buildDemoItems())
    }

    private fun buildDemoItems(): List<FavoriteItem> = listOf(
        FavoriteItem("Fragment", "Переиспользуемый модуль экрана внутри Activity"),
        FavoriteItem("Navigation Component", "Граф переходов между фрагментами (nav_graph.xml)"),
        FavoriteItem("RecyclerView + Adapter", "Список этого экрана построен именно так"),
        FavoriteItem("ViewModel + LiveData", "Хранит состояние экрана при повороте - см. вкладку «Профиль»"),
        FavoriteItem("SharedPreferences", "Простое key-value хранилище - см. вкладку «Настройки»"),
        FavoriteItem("ViewBinding", "Типобезопасный доступ к View без findViewById")
    )

    override fun onDestroyView() {
        super.onDestroyView()
        binding.favoritesRecyclerView.adapter = null // отвязываем адаптер, чтобы не держать View
        _binding = null
    }
}