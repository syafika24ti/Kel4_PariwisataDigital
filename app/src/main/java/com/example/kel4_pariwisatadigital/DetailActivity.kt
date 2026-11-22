
package com.example.kel4_pariwisatadigital.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AlertDialog
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.kel4_pariwisatadigital.R
import com.example.kel4_pariwisatadigital.data.AppDatabase
import com.example.kel4_pariwisatadigital.data.entity.FavoriteEntity
import com.example.kel4_pariwisatadigital.databinding.ActivityDetailBinding
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var database: AppDatabase

    private var favoriteMenuItem: MenuItem? = null
    private var isFavorite = false
    private var isFavoriteUpdating = false

    private lateinit var destName: String
    private lateinit var destLocation: String
    private lateinit var destRating: String
    private lateinit var destPrice: String
    private var destImage: String? = null
    private lateinit var destDescription: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getInstance(this)

        // Mengatur Toolbar
        setSupportActionBar(binding.toolbar)

        supportActionBar?.apply {
            title = "Detail Destinasi"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // Menerima data destinasi
        destName = intent.getStringExtra("EXTRA_NAME")
            ?: "Nama Destinasi"

        destLocation = intent.getStringExtra("EXTRA_LOCATION")
            ?: "Lokasi"

        destRating = intent.getStringExtra("EXTRA_RATING")
            ?: "0.0"

        destPrice = intent.getStringExtra("EXTRA_PRICE")
            ?: "Rp 0"

        destImage = intent.getStringExtra("EXTRA_IMAGE")

        destDescription = intent.getStringExtra("EXTRA_DESCRIPTION")
            ?: "Belum ada deskripsi destinasi."

        // Menampilkan data destinasi
        binding.tvDetailName.text = destName
        binding.tvDetailLocation.text = destLocation
        binding.tvDetailRating.text = "⭐ $destRating"
        binding.tvDetailPrice.text = destPrice
        binding.tvDetailDescription.text = destDescription

        // Menampilkan gambar
        Glide.with(this)
            .load(destImage)
            .centerCrop()
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(binding.ivDetailImage)

        // Memeriksa status favorit dari Room Database
        checkFavoriteStatus()

        // Fitur navigasi Google Maps
        binding.btnRute.setOnClickListener {

            val mapUri = Uri.parse(
                "geo:0,0?q=${Uri.encode(destName)}"
            )

            val mapIntent = Intent(
                Intent.ACTION_VIEW,
                mapUri
            )

            mapIntent.setPackage(
                "com.google.android.apps.maps"
            )

            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                Toast.makeText(
                    this,
                    "Google Maps tidak terinstall",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Fitur Booking
        binding.btnBooking.setOnClickListener {

            val bookingIntent = Intent(
                this,
                WebViewActivity::class.java
            )

            bookingIntent.putExtra(
                "EXTRA_URL",
                "https://indonesia.travel"
            )

            startActivity(bookingIntent)
        }
    }

    // Memeriksa apakah destinasi sudah menjadi favorit
    private fun checkFavoriteStatus() {
        lifecycleScope.launch {
            try {
                val favorites = database.favoriteDao().getAll()

                isFavorite = favorites.any {
                    it.destinationName == destName
                }

                updateFavoriteIcon()

            } catch (e: Exception) {
                Toast.makeText(
                    this@DetailActivity,
                    "Gagal memeriksa status favorit",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // Menampilkan menu Toolbar
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.detail_menu, menu)

        favoriteMenuItem = menu?.findItem(R.id.action_add_favorite)

        updateFavoriteIcon()

        return true
    }

    // Mengubah ikon berdasarkan status favorit
    private fun updateFavoriteIcon() {
        favoriteMenuItem?.setIcon(
            if (isFavorite) {
                R.drawable.ic_favorite_filled
            } else {
                R.drawable.ic_favorite_outline
            }
        )

        favoriteMenuItem?.title =
            if (isFavorite) "Hapus dari Favorit"
            else "Simpan Favorit"
    }

    // Mengatur aksi setiap menu Toolbar
    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when (item.itemId) {

            android.R.id.home -> {
                finish()
                true
            }

            // Fitur Share
            R.id.action_share -> {
                Toast.makeText(
                    this,
                    "Membagikan destinasi...",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            // Fitur About
            R.id.action_about -> {
                Toast.makeText(
                    this,
                    "Aplikasi TravelGO! v1.0",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            // Fitur Tambah dan Hapus Favorit
            R.id.action_add_favorite -> {
                toggleFavorite()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    // Menambah atau menghapus destinasi dari favorit
    private fun toggleFavorite() {

        if (isFavoriteUpdating) return

        isFavoriteUpdating = true

        lifecycleScope.launch {
            try {
                val favoriteDao = database.favoriteDao()

                val existingFavorite = favoriteDao.getAll()
                    .find {
                        it.destinationName == destName
                    }

                if (existingFavorite != null) {

                    // Menghapus dari Room Database
                    favoriteDao.delete(existingFavorite)

                    isFavorite = false
                    updateFavoriteIcon()

                    showFavoriteDialog(
                        "Dihapus dari Favorit",
                        "$destName berhasil dihapus dari daftar favorit."
                    )

                } else {

                    // Menyimpan ke Room Database
                    val favorite = FavoriteEntity(
                        destinationName = destName,
                        location = destLocation,
                        rating = destRating,
                        imageUrl = destImage.orEmpty()
                    )

                    favoriteDao.insert(favorite)

                    isFavorite = true
                    updateFavoriteIcon()

                    showFavoriteDialog(
                        "Berhasil Ditambahkan!",
                        "$destName berhasil disimpan ke daftar favorit."
                    )
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@DetailActivity,
                    "Gagal memperbarui favorit: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()

            } finally {
                isFavoriteUpdating = false
            }
        }
    }

    // Menampilkan pop-up setelah perubahan favorit
    private fun showFavoriteDialog(
        title: String,
        message: String
    ) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}
