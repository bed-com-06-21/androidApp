package com.example.app.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class NewMaterialWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val seenMaterialsManager = SeenMaterialsManager(context)
        val notificationManager = MaterialNotificationManager(context)

        try {
            val seenMaterials = seenMaterialsManager.getSeenMaterialIds()
            val allRemoteMaterials = RemoteMaterialSource.getLatestMaterials()
            val newMaterials = allRemoteMaterials.filter { it !in seenMaterials }

            if (newMaterials.isNotEmpty()) {
                val subscribedSubject = UserProfileManager.getSubscribedSubject(context)

                newMaterials.forEach { newMaterialFile ->
                    val materialSubject = UserProfileManager.getSubjectFromFileName(newMaterialFile)

                    if (subscribedSubject == null || materialSubject == subscribedSubject) {
                        notificationManager.showNewMaterialNotification(
                            subject = materialSubject,
                            materialTitle = newMaterialFile.replace("_", " ").replace(".pdf", "")
                        )

                        seenMaterialsManager.addSeenMaterial(newMaterialFile)
                    }
                }
            }

            return Result.success()

        } catch (e: Exception) {
            e.printStackTrace()
            return Result.failure()
        }
    }
}
