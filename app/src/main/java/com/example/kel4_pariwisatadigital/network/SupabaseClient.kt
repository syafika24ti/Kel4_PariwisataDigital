
package com.example.kel4_pariwisatadigital.network

import com.example.kel4_pariwisatadigital.api.ItineraryApi
import com.example.kel4_pariwisatadigital.api.TravelPlanApi
import com.example.kel4_pariwisatadigital.config.SupabaseConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SupabaseClient {

    private val loggingInterceptor =
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .addInterceptor { chain ->
            val originalRequest = chain.request()

            val request = originalRequest.newBuilder()
                .addHeader("apikey", SupabaseConfig.API_KEY)
                .addHeader("Content-Type", "application/json")
                .build()

            chain.proceed(request)
        }
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(SupabaseConfig.BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // API untuk tabel travel_plans
    val travelPlanApi: TravelPlanApi =
        retrofit.create(TravelPlanApi::class.java)

    // API untuk tabel itinerary_items
    val itineraryApi: ItineraryApi =
        retrofit.create(ItineraryApi::class.java)
}
