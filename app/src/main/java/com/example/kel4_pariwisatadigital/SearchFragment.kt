package com.example.kel4_pariwisatadigital.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kel4_pariwisatadigital.activity.DetailActivity
import com.example.kel4_pariwisatadigital.adapter.SearchDestinationAdapter
import com.example.kel4_pariwisatadigital.databinding.FragmentSearchBinding
import com.example.kel4_pariwisatadigital.model.DestinationModel
import com.google.android.material.chip.Chip

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var allDestinations: List<DestinationModel>
    private var displayedDestinations = ArrayList<DestinationModel>()
    private lateinit var listAdapter: ArrayAdapter<String>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Inisialisasi 16 Data Destinasi Lengkap untuk semua kategori (Alam, Pulau, Kuliner, Hotel)
        allDestinations = listOf(
            // --- KATEGORI: ALAM (4 Destinasi) ---
            DestinationModel(
                name = "Gunung Prau",
                location = "Dieng, Jawa Tengah",
                category = "Alam",
                rating = "4.9",
                price = "Rp 50.000",
                imageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=800&q=80",
                description = "Destinasi pendakian ramah pemula dengan padang savana luas dan pemandangan golden sunrise.",
                temperature = "12°C"
            ),
            DestinationModel(
                name = "Gunung Bromo",
                location = "Probolinggo, Jawa Timur",
                category = "Alam",
                rating = "4.9",
                price = "Rp 34.000",
                imageUrl = "https://images.unsplash.com/photo-1588668214407-6ea9a6d8c272?auto=format&fit=crop&w=800&q=80",
                description = "Gunung berapi aktif dengan panorama matahari terbit dari Penanjakan dan hamparan lautan pasir.",
                temperature = "14°C"
            ),
            DestinationModel(
                name = "Kawah Ijen",
                location = "Banyuwangi, Jawa Timur",
                category = "Alam",
                rating = "4.8",
                price = "Rp 20.000",
                imageUrl = "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=800&q=80",
                description = "Kawah danau asam berwarna hijau toska yang terkenal dengan fenomena api biru (blue fire).",
                temperature = "13°C"
            ),
            DestinationModel(
                name = "Bukit Rimpi",
                location = "Tanah Laut, Kal. Selatan",
                category = "Alam",
                rating = "4.7",
                price = "Rp 20.000",
                imageUrl = "https://images.unsplash.com/photo-1519681393784-d120267933ba?auto=format&fit=crop&w=800&q=80",
                description = "Hamparan perbukitan hijau luas menyerupai padang savana yang sejuk di pagi hari.",
                temperature = "24°C"
            ),

            // --- KATEGORI: PULAU (4 Destinasi) ---
            DestinationModel(
                name = "Pulau Peucang",
                location = "Ujung Kulon, Banten",
                category = "Pulau",
                rating = "4.8",
                price = "Rp 400.000",
                imageUrl = "https://images.unsplash.com/photo-1519046904884-53103b34b206?auto=format&fit=crop&w=800&q=80",
                description = "Pulau berpasir putih jernih di kawasan Taman Nasional Ujung Kulon dengan ekosistem alami.",
                temperature = "29°C"
            ),
            DestinationModel(
                name = "Nusa Penida",
                location = "Klungkung, Bali",
                category = "Pulau",
                rating = "4.9",
                price = "Rp 25.000",
                imageUrl = "https://images.unsplash.com/photo-1518548419970-58e3b4079ab2?auto=format&fit=crop&w=800&q=80",
                description = "Pulau eksotis dengan tebing karst ikonik Pantai Kelingking dan perairan biru kristal.",
                temperature = "29°C"
            ),
            DestinationModel(
                name = "Pulau Wayag",
                location = "Raja Ampat, Papua Barat",
                category = "Pulau",
                rating = "5.0",
                price = "Rp 500.000",
                imageUrl = "https://images.unsplash.com/photo-1516690561799-46d8f74f9abf?auto=format&fit=crop&w=800&q=80",
                description = "Gugusan pulau karst di tengah perairan biru kehijauan dengan terumbu karang kelas dunia.",
                temperature = "28°C"
            ),
            DestinationModel(
                name = "Pulau Derawan",
                location = "Berau, Kalimantan Timur",
                category = "Pulau",
                rating = "4.8",
                price = "Rp 150.000",
                imageUrl = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=800&q=80",
                description = "Destinasi bahari populer dengan penyu hijau, ubur-ubur tanpa sengat, dan vila atas air.",
                temperature = "30°C"
            ),

            // --- KATEGORI: KULINER (4 Destinasi) ---
            DestinationModel(
                name = "Ayam Geprek Azka",
                location = "Pekanbaru, Riau",
                category = "Kuliner",
                rating = "4.6",
                price = "Rp 25.000",
                imageUrl = "https://images.unsplash.com/photo-1626082927389-6cd097cdc6ec?auto=format&fit=crop&w=800&q=80",
                description = "Kuliner ayam geprek renyah dengan racikan sambal pedas favorit mahasiswa dan wisatawan.",
                temperature = "31°C"
            ),
            DestinationModel(
                name = "Ampera Putra Minang",
                location = "Pekanbaru, Riau",
                category = "Kuliner",
                rating = "4.7",
                price = "Rp 30.000",
                imageUrl = "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?auto=format&fit=crop&w=800&q=80",
                description = "Hidangan masakan Minang autentik dengan rendang, dendeng batokok, dan gulai hangat.",
                temperature = "30°C"
            ),
            DestinationModel(
                name = "Gudeg Yu Djum",
                location = "Yogyakarta, DIY",
                category = "Kuliner",
                rating = "4.8",
                price = "Rp 35.000",
                imageUrl = "https://images.unsplash.com/photo-1504674900247-0877df9cc836?auto=format&fit=crop&w=800&q=80",
                description = "Kuliner legendaris khas Yogyakarta berbahan nangka muda manis gurih lengkap dengan krecek.",
                temperature = "28°C"
            ),
            DestinationModel(
                name = "Sate Maranggi Cibungur",
                location = "Purwakarta, Jawa Barat",
                category = "Kuliner",
                rating = "4.8",
                price = "Rp 45.000",
                imageUrl = "https://images.unsplash.com/photo-1529193591184-b1d58069ecdd?auto=format&fit=crop&w=800&q=80",
                description = "Sate daging sapi empuk yang dimarinasi rempah khas dengan sambal tomat segar.",
                temperature = "29°C"
            ),

            // --- KATEGORI: HOTEL (4 Destinasi) ---
            DestinationModel(
                name = "Hotel Aryaduta",
                location = "Pekanbaru, Riau",
                category = "Hotel",
                rating = "4.7",
                price = "Rp 800.000",
                imageUrl = "https://images.unsplash.com/photo-1566073771259-6a8506099945?auto=format&fit=crop&w=800&q=80",
                description = "Hotel bintang empat strategis di pusat kota Pekanbaru dengan kolam renang luas dan taman.",
                temperature = "25°C"
            ),
            DestinationModel(
                name = "The Trans Luxury Hotel",
                location = "Bandung, Jawa Barat",
                category = "Hotel",
                rating = "4.9",
                price = "Rp 1.850.000",
                imageUrl = "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?auto=format&fit=crop&w=800&q=80",
                description = "Akomodasi mewah dengan fasilitas kolam pantai pasir putih dan akses langsung pusat belanja.",
                temperature = "23°C"
            ),
            DestinationModel(
                name = "Plataran Bromo Resort",
                location = "Pasuruan, Jawa Timur",
                category = "Hotel",
                rating = "4.9",
                price = "Rp 2.200.000",
                imageUrl = "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?auto=format&fit=crop&w=800&q=80",
                description = "Resor pegunungan dengan pemandangan langsung ke perbukitan Bromo Tengger Semeru.",
                temperature = "16°C"
            ),
            DestinationModel(
                name = "Ayana Resort Jimbaran",
                location = "Badung, Bali",
                category = "Hotel",
                rating = "4.9",
                price = "Rp 3.100.000",
                imageUrl = "https://images.unsplash.com/photo-1571896349842-33c89424de2d?auto=format&fit=crop&w=800&q=80",
                description = "Resor tepi tebing menghadap Samudra Hindia dengan fasilitas infinity pool dan pantai privat.",
                temperature = "28°C"
            )
        )

        // Menyiapkan daftar destinasi yang ditampilkan
        var selectedCategory = "Semua"
        var searchKeyword = ""

        val destinationAdapter = SearchDestinationAdapter { selected ->

            // Mengirim data destinasi yang dipilih ke DetailActivity
            val intent = Intent(requireContext(), DetailActivity::class.java).apply {
                putExtra("EXTRA_NAME", selected.name)
                putExtra("EXTRA_LOCATION", selected.location)
                putExtra("EXTRA_RATING", selected.rating)
                putExtra("EXTRA_PRICE", selected.price)
                putExtra("EXTRA_IMAGE", selected.imageUrl)
                putExtra("EXTRA_DESCRIPTION", selected.description)
                putExtra("EXTRA_CATEGORY", selected.category)
                putExtra("EXTRA_TEMPERATURE", selected.temperature)
            }

            startActivity(intent)
        }

        // Mengatur RecyclerView
        binding.rvDestinations.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = destinationAdapter
            setHasFixedSize(true)
        }

        // Fungsi untuk melakukan pencarian dan filter
        fun updateDestinations() {

            val filteredList = allDestinations.filter { destination ->

                val matchesCategory =
                    selectedCategory == "Semua" ||
                            destination.category.equals(selectedCategory, ignoreCase = true)

                val matchesSearch =
                    destination.name.contains(searchKeyword, ignoreCase = true) ||
                            destination.location.contains(searchKeyword, ignoreCase = true) ||
                            destination.category.contains(searchKeyword, ignoreCase = true)

                matchesCategory && matchesSearch
            }

            destinationAdapter.submitList(filteredList)

            binding.tvResultCount.text =
                "${filteredList.size} destinasi ditemukan"

            binding.tvResultCount.visibility =
                if (filteredList.isEmpty()) View.GONE else View.VISIBLE
        }

        // Menampilkan semua destinasi saat halaman pertama dibuka
        updateDestinations()

        // Listener pencarian
        binding.etSearchDestination.doAfterTextChanged { editable ->

            searchKeyword = editable?.toString()?.trim() ?: ""
            updateDestinations()
        }

        // Listener filter kategori
        binding.chipGroupFilter.setOnCheckedStateChangeListener { group, checkedIds ->

            val selectedChipId = checkedIds.firstOrNull()

            if (selectedChipId != null) {

                val chip = group.findViewById<Chip>(selectedChipId)

                selectedCategory = chip.text.toString()

                updateDestinations()
            }
        }
    }
}
