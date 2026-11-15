package com.example.kel4_pariwisatadigital.data

import com.example.kel4_pariwisatadigital.model.DestinationModel

object DestinationData {

    fun getAllDestinations(): List<DestinationModel> {
        return listOf(
            // --- 5 DESTINASI KATEGORI BEACH ---
            DestinationModel(
                name = "Pantai Kelingking",
                location = "Nusa Penida, Bali",
                category = "Beach",
                rating = "4.9",
                price = "Rp 25.000",
                imageUrl = "https://images.unsplash.com/photo-1518548419970-58e3b4079ab2?auto=format&fit=crop&w=800&q=80",
                description = "Pantai ikonik dengan tebing karst menyerupai bentuk T-Rex yang menjorok ke laut biru jernih di Nusa Penida.",
                temperature = "29°C"
            ),
            DestinationModel(
                name = "Pantai Pink",
                location = "Pulau Komodo, NTT",
                category = "Beach",
                rating = "4.8",
                price = "Rp 50.000",
                imageUrl = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=800&q=80",
                description = "Salah satu dari tujuh pantai berpasir merah muda di dunia dengan terumbu karang yang memukau untuk snorkeling.",
                temperature = "30°C"
            ),
            DestinationModel(
                name = "Pantai Tanjung Tinggi",
                location = "Belitung, Bangka Belitung",
                category = "Beach",
                rating = "4.7",
                price = "Rp 15.000",
                imageUrl = "https://images.unsplash.com/photo-1519046904884-53103b34b206?auto=format&fit=crop&w=800&q=80",
                description = "Pantai berpasir putih halus yang dikelilingi formasi batu granit raksasa nan eksotis dan air laut yang tenang.",
                temperature = "31°C"
            ),
            DestinationModel(
                name = "Raja Ampat Wayag",
                location = "Raja Ampat, Papua Barat",
                category = "Beach",
                rating = "5.0",
                price = "Rp 500.000",
                imageUrl = "https://images.unsplash.com/photo-1516690561799-46d8f74f9abf?auto=format&fit=crop&w=800&q=80",
                description = "Gugusan pulau karst kecil di tengah perairan biru kehijauan dengan keanekaragaman hayati laut terbaik di dunia.",
                temperature = "28°C"
            ),
            DestinationModel(
                name = "Pantai Ora",
                location = "Pulau Seram, Maluku",
                category = "Beach",
                rating = "4.8",
                price = "Rp 35.000",
                imageUrl = "https://images.unsplash.com/photo-1506929562872-bb421503ef21?auto=format&fit=crop&w=800&q=80",
                description = "Surga tersembunyi dengan penginapan kayu di atas air jernih berlatar perbukitan hijau Taman Nasional Manusela.",
                temperature = "29°C"
            ),

            // --- 5 DESTINASI KATEGORI MOUNTAIN ---
            DestinationModel(
                name = "Gunung Bromo",
                location = "Probolinggo, Jawa Timur",
                category = "Mountain",
                rating = "4.9",
                price = "Rp 34.000",
                imageUrl = "https://images.unsplash.com/photo-1588668214407-6ea9a6d8c272?auto=format&fit=crop&w=800&q=80",
                description = "Gunung berapi aktif yang terkenal dengan panorama matahari terbit dari Penanjakan dan hamparan lautan pasir.",
                temperature = "14°C"
            ),
            DestinationModel(
                name = "Gunung Prau",
                location = "Dieng, Jawa Tengah",
                category = "Mountain",
                rating = "4.8",
                price = "Rp 30.000",
                imageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=800&q=80",
                description = "Destinasi pendakian ramah pemula dengan padang savana luas dan pemandangan golden sunrise berlatar Gunung Sindoro-Sumbing.",
                temperature = "12°C"
            ),
            DestinationModel(
                name = "Gunung Rinjani",
                location = "Lombok, NTB",
                category = "Mountain",
                rating = "4.9",
                price = "Rp 150.000",
                imageUrl = "https://images.unsplash.com/photo-1454496522488-7a8e488e8606?auto=format&fit=crop&w=800&q=80",
                description = "Gunung berapi tertinggi kedua di Indonesia yang memeluk keindahan Danau Segara Anak di dalam kalderanya.",
                temperature = "11°C"
            ),
            DestinationModel(
                name = "Kawah Ijen",
                location = "Banyuwangi, Jawa Timur",
                category = "Mountain",
                rating = "4.8",
                price = "Rp 20.000",
                imageUrl = "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=800&q=80",
                description = "Kawah danau asam berwarna hijau toska yang terkenal dengan fenomena langka api biru (blue fire) pada dini hari.",
                temperature = "13°C"
            ),
            DestinationModel(
                name = "Gunung Kerinci",
                location = "Jambi & Sumatera Barat",
                category = "Mountain",
                rating = "4.8",
                price = "Rp 25.000",
                imageUrl = "https://images.unsplash.com/photo-1519681393784-d120267933ba?auto=format&fit=crop&w=800&q=80",
                description = "Puncak tertinggi di Pulau Sumatera yang dikelilingi hutan hujan tropis lebat dan perkebunan teh Kayu Aro.",
                temperature = "13°C"
            )
        )
    }
}