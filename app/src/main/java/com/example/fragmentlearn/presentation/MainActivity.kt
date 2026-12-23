package com.example.fragmentlearn.presentation

import android.net.http.SslCertificate.restoreState
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.core.view.isVisible
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.navOptions
import com.example.fragmentlearn.R
import com.example.fragmentlearn.databinding.ActivityMainBinding
import com.example.fragmentlearn.presentation.bottomNavBar.BottomNavBar

/**
 * Единственная Activity в приложении (подход single-activity).
 *
 * Activity здесь отвечает только за "рамку" экрана: NavHostFragment сверху
 * и нижняя навигационная панель, реализованная на Jetpack Compose, снизу.
 * Она не знает, что происходит внутри конкретных вкладок - за это отвечают Fragment'ы,
 * которыми управляет NavHostFragment согласно графу res/navigation/nav_graph.xml.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    private val bottomBarDestinations = setOf(
        R.id.homeFragment,
        R.id.favoritesFragment,
        R.id.profileFragment,
        R.id.settingsFragment
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host) as NavHostFragment
        navController = navHostFragment.navController

        binding.bottomBarCompose.setContent {

            var currentDestination by remember { mutableIntStateOf(R.id.homeFragment) }

            DisposableEffect(navController) {
                val listener = NavController.OnDestinationChangedListener { _, destination, _ ->
                    currentDestination = destination.id
                    binding.bottomBarCompose.isVisible = destination.id in bottomBarDestinations
                }
                navController.addOnDestinationChangedListener(listener)
                onDispose {
                    navController.removeOnDestinationChangedListener(listener)
                }
            }

            MaterialTheme {

                BottomNavBar(

                    currentDestination = currentDestination,

                    onNavigate = { destination ->

                        navController.navigate(
                            destination,
                            null,
                            navOptions {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        )

                    }
                )
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean =
        navController.navigateUp() || super.onSupportNavigateUp()
}