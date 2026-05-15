package com.example.nammarastehealth.backend

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun addRoad(road: Road) {
        firestore.collection("roads")
            .add(road)
            .await()
    }

    suspend fun addDamageReport(report: DamageReport) {
        firestore.collection("damage_reports")
            .add(report)
            .await()
    }

    suspend fun getRoads(): List<Road> {
        val snapshot = firestore.collection("roads")
            .get()
            .await()
        return snapshot.documents.mapNotNull {
            it.toObject(Road::class.java)
        }
    }

    // ✅ ADD THIS NEW FUNCTION HERE
    suspend fun getDamageReports(): List<DamageReport> {
        val snapshot = firestore.collection("damage_reports")
            .get()
            .await()
        return snapshot.documents.mapNotNull {
            it.toObject(DamageReport::class.java)
        }
    }

}  // ← closing brace of the class