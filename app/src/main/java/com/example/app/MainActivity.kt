package com.example.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.app.navigation.AppNavigation
import com.example.app.notifications.NewMaterialWorker
import com.example.app.ui.theme.AppTheme
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    // 1. A launcher to request the notification permission from the user.
    // The result of the user's choice (granted or denied) is handled here.
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // Permission was granted by the user.
            // We can now safely schedule the background worker.
            scheduleMaterialCheck()
        } else {
            // Permission was denied.
            // In a real app, you might show a dialog explaining why the
            // feature is disabled or guide the user to settings.
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 2. Ask for notification permission as soon as the app starts.
        askNotificationPermission()

        setContent {
            AppTheme {
                AppNavigation()
            }
        }
    }

    // 3. This function checks for and requests the POST_NOTIFICATIONS permission.
    private fun askNotificationPermission() {
        // Notification permissions are only required on Android 13 (API 33) and higher.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                // Case 1: Permission has already been granted.
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED -> {
                    // We can go ahead and schedule the worker.
                    scheduleMaterialCheck()
                }

                // Case 2: We should show an educational UI to the user.
                // This is true if the user has denied the permission once before.
                shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS) -> {
                    // In a production app, you would show a dialog here explaining
                    // why you need notifications. For this example, we'll just ask again.
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }

                // Case 3: This is the first time asking, or the user previously
                // denied with "Don't ask again". We just ask for permission directly.
                else -> {
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        } else {
            // On Android versions older than 13, the permission is granted
            // by default at install time, so we can just schedule the worker.
            scheduleMaterialCheck()
        }
    }

    // 4. This function schedules our NewMaterialWorker to run periodically.
    private fun scheduleMaterialCheck() {
        // Create a work request that runs our NewMaterialWorker.
        // The interval is set to 15 minutes, which is the minimum allowed for periodic work.
        val workRequest = PeriodicWorkRequestBuilder<NewMaterialWorker>(15, TimeUnit.MINUTES)
            .build()

        // Enqueue the work with WorkManager.
        // We use enqueueUniquePeriodicWork to prevent scheduling the same work multiple times.
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "NewMaterialCheckWork", // A unique name for this work
            ExistingPeriodicWorkPolicy.KEEP, // If work with this name already exists, keep it and do not schedule a new one.
            workRequest
        )
    }
}
