package com.example.nammarastehealth.backend

data class DamageReport(

    val reportId: String = "",

    val roadName: String = "",

    val description: String = "",

    val timestamp: Long = System.currentTimeMillis()
)