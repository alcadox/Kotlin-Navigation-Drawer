package com.example.ejercicionavigationdrawer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        // Carga el layout activity_main para mostrar la interfaz.

        drawerLayout = findViewById<DrawerLayout>(R.id.drawerLayout)
        // Busca en el layout el DrawerLayout y lo asigna a la variable.

        val navView = findViewById<NavigationView>(R.id.navigationView)
        // Obtiene el NavigationView (el panel del menú lateral).

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        // Obtiene la toolbar del layout.

        setSupportActionBar(toolbar)
        // Convierte la toolbar en la ActionBar de la actividad.

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        // Obtiene el NavHostFragment que controla la navegación.
        // 'as NavHostFragment' asegura que se trata exactamente de ese tipo de fragmento.

        val navController = navHostFragment.navController
        // Saca del navHostFragment su navController, que es quien realmente
        // se encarga de navegar entre fragmentos.

        NavigationUI.setupActionBarWithNavController(this, navController, drawerLayout)
        // Conecta la toolbar con el navController y el DrawerLayout.
        // Esto hace funcionar el botón hamburguesa.

        NavigationUI.setupWithNavController(navView, navController)
        // Conecta el NavigationView (menú lateral) con el navController.
        // Al pulsar un item del menú, automáticamente carga su fragmento.
    }

    override fun onSupportNavigateUp(): Boolean {
        // Se ejecuta cuando pulsas el botón atrás o el botón hamburguesa.

        val navController = findNavController(R.id.nav_host_fragment)
        // Obtiene el navController otra vez.

        return NavigationUI.navigateUp(navController, drawerLayout) || super.onSupportNavigateUp()
        // Gestiona el comportamiento del botón para abrir/cerrar el menú
        // o navegar hacia atrás en los fragmentos.
    }
}
