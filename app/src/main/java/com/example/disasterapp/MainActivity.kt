package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

// Kelas utama yang dijalankan saat aplikasi dibuka
class MainActivity : AppCompatActivity() {

    // Deklarasi variabel binding untuk mengakses komponen layout dengan ViewBinding
    private lateinit var binding: ActivityMainBinding

    // Fungsi yang dipanggil saat activity pertama kali dibuat
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi binding dan set layout utama
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi adapter dan implementasi aksi klik item
        val adapterDisaster = DisasterAdapter(generateDummy()) { disaster ->
            // Menampilkan Toast saat item diklik
            Toast.makeText(this, "You clicked on ${disaster.nameDisaster}", Toast.LENGTH_SHORT).show()
        }

        // Menghubungkan RecyclerView dengan adapter dan layout manager
        with(binding.rvDisaster) {
            adapter = adapterDisaster
            layoutManager = GridLayoutManager(this@MainActivity, 2) // Menampilkan dalam 2 kolom
            // Jika ingin vertikal biasa -> LayoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    // Fungsi untuk menghasilkan data dummy berupa daftar bencana
    private fun generateDummy(): List<Disaster> = listOf(
        Disaster("Tsunami", "Natural"),
        Disaster("Volcanic Eruption", "Natural"),
        Disaster("Earthquake", "Natural"),
        Disaster("Flood", "Natural"),
        Disaster("Fire", "Natural"),
        Disaster("Nuclear Accident", "Man-made"),
        Disaster("Terrorist Attack", "Man-made"),
        Disaster("War", "Man-made")
    )
}