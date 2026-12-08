package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ternakku.navigasi.PetaNavigasi
import com.example.ternakku.repositori.AplikasiTernak
import com.example.ternakku.ui.TemaTernak

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = (application as AplikasiTernak).container.repository
        setContent {
            TemaTernak {
                PetaNavigasi(repository)
            }
        }
    }
}
