package com.example.kel4_pariwisatadigital.api

import com.example.kel4_pariwisatadigital.model.ItineraryItem
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface ItineraryApi {

    // GET: Mengambil checklist berdasarkan plan_id
    @GET("rest/v1/itinerary_items")
    fun getItineraryItems(
        @Query("select") select: String = "*",
        @Query("plan_id") planId: String
    ): Call<List<ItineraryItem>>

    // CREATE: Menambahkan item checklist
    @POST("rest/v1/itinerary_items")
    @Headers("Prefer: return=representation")
    fun createItineraryItem(
        @Body item: ItineraryItem
    ): Call<List<ItineraryItem>>

    // UPDATE: Mengubah status checklist
    @PATCH("rest/v1/itinerary_items")
    @Headers("Prefer: return=representation")
    fun updateItineraryItem(
        @Query("id") id: String,
        @Body item: ItineraryItem
    ): Call<List<ItineraryItem>>

    // DELETE: Menghapus item checklist
    @DELETE("rest/v1/itinerary_items")
    fun deleteItineraryItem(
        @Query("id") id: String
    ): Call<Void>
}