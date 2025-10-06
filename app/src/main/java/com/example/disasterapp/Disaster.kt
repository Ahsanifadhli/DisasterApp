package com.example.disasterapp

// Kelas data Disaster digunakan untuk merepresentasikan satu item bencana
data class Disaster (
    // Nama bencana, misalnya "Tsunami", "Earthquake"
    val nameDisaster: String = "",

    // Jenis bencana, misalnya "Natural" atau "Man-made"
    val disasterType: String = "",

    // Resource ID ikon yang digunakan untuk menampilkan gambar di RecyclerView
    // Default-nya menggunakan ikon outline_local_fire_department_24
    val iconResId: Int = R.drawable.outline_local_fire_department_24
)