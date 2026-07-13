package com.example.patientapp.model

import com.google.gson.annotations.SerializedName

data class Patient(
    @SerializedName("id")
    val id: Int,
    @SerializedName("nama")
    val name: String,
    @SerializedName("alamat")
    val address: String,
    @SerializedName("no_hp")
    val phone: String
)
