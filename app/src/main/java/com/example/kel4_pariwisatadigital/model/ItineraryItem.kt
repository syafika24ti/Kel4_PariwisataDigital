package com.example.kel4_pariwisatadigital.model

import com.google.gson.annotations.SerializedName

data class ItineraryItem(
    @SerializedName("id") val id: String? = null,
    @SerializedName("plan_id") val planId: String,
    @SerializedName("item_name") val itemName: String,
    @SerializedName("is_checked") val isChecked: Boolean = false,
    @SerializedName("quantity") val quantity: Int = 1,
    @SerializedName("notes") val notes: String? = null
)