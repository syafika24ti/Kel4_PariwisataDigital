
package com.example.kel4_pariwisatadigital.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.kel4_pariwisatadigital.R
import com.example.kel4_pariwisatadigital.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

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

        // Menerima data dari SearchFragment
        val destName =
            intent.getStringExtra("EXTRA_NAME") ?: "Nama Destinasi"

        val destLocation =
            intent.getStringExtra("EXTRA_LOCATION") ?: "Lokasi"

        val destRating =
            intent.getStringExtra("EXTRA_RATING") ?: "0.0"

        val destPrice =
            intent.getStringExtra("EXTRA_PRICE") ?: "Rp 0"

        val destImage =
            intent.getStringExtra("EXTRA_IMAGE")

        val destDescription =
            intent.getStringExtra("EXTRA_DESCRIPTION")
                ?: "Belum ada deskripsi destinasi."

        // Menampilkan data destinasi
        binding.tvDetailName.text = destName
        binding.tvDetailLocation.text = destLocation
        binding.tvDetailRating.text = "⭐ $destRating"
        binding.tvDetailPrice.text = destPrice
        binding.tvDetailDescription.text = destDescription

        // Menampilkan gambar destinasi
        Glide.with(this)
            .load(destImage)
            .centerCrop()
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(binding.ivDetailImage)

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

    override fun onCreateOptionsMenu(menu: android.view.Menu?): Boolean {
        menuInflater.inflate(R.menu.detail_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when (item.itemId) {

            android.R.id.home -> {
                finish()
                true
            }

            R.id.action_share -> {
                Toast.makeText(
                    this,
                    "Membagikan destinasi...",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            R.id.action_about -> {
                Toast.makeText(
                    this,
                    "Aplikasi TravelGO! v1.0",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}
