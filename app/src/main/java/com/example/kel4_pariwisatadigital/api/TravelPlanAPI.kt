package com.example.kel4_pariwisatadigital.api

import com.example.kel4_pariwisatadigital.model.TravelPlan
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface TravelPlanApi {

    // Mengambil semua rencana perjalanan
    @GET("rest/v1/travel_plans")
    @Headers("Prefer: return=representation")
    fun getTravelPlans(
        @Query("select") select: String = "*"
    ): Call<List<TravelPlan>>

    // Menambahkan rencana perjalanan
    @POST("rest/v1/travel_plans")
    @Headers("Prefer: return=representation")
    fun createTravelPlan(
        @Body travelPlan: TravelPlan
    ): Call<List<TravelPlan>>

    // Mengubah rencana perjalanan
    @PATCH("rest/v1/travel_plans")
    @Headers("Prefer: return=representation")
    fun updateTravelPlan(
        @Query("id") id: String,
        @Body travelPlan: TravelPlan
    ): Call<List<TravelPlan>>

    // Menghapus rencana perjalanan
    @DELETE("rest/v1/travel_plans")
    fun deleteTravelPlan(
        @Query("id") id: String
    ): Call<Void>
}