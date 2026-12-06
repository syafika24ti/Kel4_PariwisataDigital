package com.example.kel4_pariwisatadigital.model

import com.google.gson.annotations.SerializedName

data class TravelPlan(

    @SerializedName("id")
    val id: String? = null,

    @SerializedName("user_id")
    val userId: String? = null,

    @SerializedName("title")
    val title: String,

    @SerializedName("destination")
    val destination: String,

    @SerializedName("start_date")
    val startDate: String,

    @SerializedName("end_date")
    val endDate: String,

    @SerializedName("notes")
    val notes: String? = null,

    @SerializedName("status")
    val status: String = "planned"
)