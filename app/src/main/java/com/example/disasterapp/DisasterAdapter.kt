package com.example.disasterapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.disasterapp.databinding.ItemDisasterBinding

// Mendefinisikan alias fungsi klik item, menerima objek Disaster dan tidak mengembalikan nilai
typealias OnClickDisaster = (Disaster) -> Unit

// Kelas adapter untuk menghubungkan data Disaster dengan tampilan RecyclerView
class DisasterAdapter(
    private val listDisaster: List<Disaster>,           // Daftar data bencana
    private val onClickDisaster: OnClickDisaster        // Fungsi callback saat item diklik
) : RecyclerView.Adapter<DisasterAdapter.ItemDisasterViewHolder>() {

    // ViewHolder bertugas mengikat data ke layout item_disaster.xml
    inner class ItemDisasterViewHolder(private val binding: ItemDisasterBinding)
        : RecyclerView.ViewHolder(binding.root) {

        // Fungsi untuk menampilkan data Disaster ke dalam komponen layout
        fun bind(data: Disaster) {
            with(binding) {
                // Menampilkan ikon bencana dari resource ID
                imgDisasterIcon.setImageResource(data.iconResId)

                // Menampilkan nama dan tipe bencana
                txtDisasterName.text = data.nameDisaster
                txtDisasterType.text = data.disasterType

                // Menangani aksi klik pada item
                itemView.setOnClickListener {
                    onClickDisaster(data)
                }
            }
        }
    }

    // Membuat ViewHolder baru dari layout item_disaster.xml
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemDisasterViewHolder {
        val binding = ItemDisasterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemDisasterViewHolder(binding)
    }

    // Mengembalikan jumlah item dalam daftar
    override fun getItemCount(): Int = listDisaster.size

    // Menghubungkan data dengan ViewHolder berdasarkan posisi
    override fun onBindViewHolder(holder: ItemDisasterViewHolder, position: Int) {
        holder.bind(listDisaster[position])
    }
}