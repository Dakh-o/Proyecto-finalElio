package mx.unam.proyectofinal

import android.os.Bundle
import android.view.MenuItem
import android.widget.FrameLayout
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        toolbar = findViewById(R.id.toolbar)
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.navigation_view)

        // Toolbar
        setSupportActionBar(toolbar)

        // Botón hamburguesa
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.open_drawer,
            R.string.close_drawer
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Listener del menú
        navigationView.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.menu_inicio -> loadLayout(R.layout.layout_inicio)
                R.id.menu_info -> loadLayout(R.layout.layout_info)
            }
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // Pantalla inicial
        loadLayout(R.layout.layout_inicio)
    }

    private fun loadLayout(layoutId: Int) {
        val container = findViewById<FrameLayout>(R.id.content_frame)
        container.removeAllViews()
        layoutInflater.inflate(layoutId, container)
    }
}