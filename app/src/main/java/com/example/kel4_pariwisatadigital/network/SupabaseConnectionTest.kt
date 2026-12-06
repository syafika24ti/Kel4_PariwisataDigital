package com.example.kel4_pariwisatadigital.network

import com.example.kel4_pariwisatadigital.network.SupabaseClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object SupabaseConnectionTest {

    fun testConnection(
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        SupabaseClient.travelPlanApi.getTravelPlans()
            .enqueue(object : Callback<List<com.example.kel4_pariwisatadigital.model.TravelPlan>> {

                override fun onResponse(
                    call: Call<List<com.example.kel4_pariwisatadigital.model.TravelPlan>>,
                    response: Response<List<com.example.kel4_pariwisatadigital.model.TravelPlan>>
                ) {
                    if (response.isSuccessful) {
                        onSuccess("Koneksi Supabase berhasil!")
                    } else {
                        onError("Koneksi gagal. HTTP Code: ${response.code()}")
                    }
                }

                override fun onFailure(
                    call: Call<List<com.example.kel4_pariwisatadigital.model.TravelPlan>>,
                    t: Throwable
                ) {
                    onError("Error: ${t.message}")
                }
            })
    }
    fun testInsertTravelPlan(
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val travelPlan = com.example.kel4_pariwisatadigital.model.TravelPlan(
            title = "Liburan ke Bali",
            destination = "Bali",
            startDate = "2026-12-10",
            endDate = "2026-12-12",
            notes = "Data pengujian Supabase",
            status = "planned"
        )

        SupabaseClient.travelPlanApi.createTravelPlan(travelPlan)
            .enqueue(object : Callback<List<com.example.kel4_pariwisatadigital.model.TravelPlan>> {

                override fun onResponse(
                    call: Call<List<com.example.kel4_pariwisatadigital.model.TravelPlan>>,
                    response: Response<List<com.example.kel4_pariwisatadigital.model.TravelPlan>>
                ) {
                    if (response.isSuccessful) {
                        onSuccess("Data travel plan berhasil ditambahkan!")
                    } else {
                        onError(
                            "Insert gagal. HTTP Code: ${response.code()}\n" +
                                    response.errorBody()?.string()
                        )
                    }
                }

                override fun onFailure(
                    call: Call<List<com.example.kel4_pariwisatadigital.model.TravelPlan>>,
                    t: Throwable
                ) {
                    onError("Error: ${t.message}")
                }
            })
    }
}