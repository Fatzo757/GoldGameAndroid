package com.example.retrogolf.firebase

import android.content.Context
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings

object FirebaseManager {
    fun initialize(context: Context) {
        if (FirebaseApp.getApps(context).isEmpty()) {
            val options = FirebaseOptions.Builder()
                .setApiKey("AIzaSyD0nUukvCU8EUqjRry7JTPlrYAWDlBCIeg")
                .setApplicationId("1:420998138069:android:6f67380302c619f1327a5c") // Manually adjusted for Android
                .setProjectId("gen-lang-client-0866862855")
                .build()
            
            FirebaseApp.initializeApp(context, options)
        }
    }

    val auth: FirebaseAuth
        get() = FirebaseAuth.getInstance()

    val firestore: FirebaseFirestore
        get() = FirebaseFirestore.getInstance().apply {
            // Use the specific database ID if needed
            // For now, default is fine as the projectId is set
        }
}
