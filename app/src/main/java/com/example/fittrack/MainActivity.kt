package com.example.fittrack

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

import com.example.fittrack.navigation.AppNavigation
import com.example.fittrack.utils.StepCounterService
import com.example.fittrack.theme.FitTrackTheme

class MainActivity : ComponentActivity() {

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                startStepCounter()
            }
        }

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContent {
            FitTrackTheme {
                AppNavigation()
            }
        }

        requestStepPermission()
    }

    private fun requestStepPermission() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

            if (
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACTIVITY_RECOGNITION
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                startStepCounter()
            } else {
                permissionLauncher.launch(
                    Manifest.permission.ACTIVITY_RECOGNITION
                )
            }

        } else {
            startStepCounter()
        }
    }

    private fun startStepCounter() {

        val intent =
            Intent(
                this,
                StepCounterService::class.java
            )

        ContextCompat.startForegroundService(
            this,
            intent
        )
    }
}