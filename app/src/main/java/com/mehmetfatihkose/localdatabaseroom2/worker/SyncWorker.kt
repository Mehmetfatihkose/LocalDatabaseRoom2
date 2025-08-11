package com.mehmetfatihkose.localdatabaseroom2.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.mehmetfatihkose.localdatabaseroom2.data.repository.UserRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val userRepository: UserRepository
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val users = userRepository.fetchUsersFromApi()
            userRepository.saveUsersToCache(users)
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}