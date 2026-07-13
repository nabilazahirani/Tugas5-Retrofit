package com.example.patientapp.model

import com.google.gson.annotations.SerializedName

data class PatientResponse(
    @SerializedName("status")
    val status: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: List<Patient>
)
