package com.bilgebahce.core.data.review

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

private val Context.reviewDataStore by preferencesDataStore(name = "bilge_review")

/**
 * Keeps, per child profile, the ids of questions answered wrongly.
 * A question leaves the set once it is answered correctly, so mistakes
 * come back in the "Genel Tekrar" game until they are learned.
 * Stored on device only.
 */
@Singleton
class ReviewStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private fun key(profileId: Long) = stringSetPreferencesKey("wrong_$profileId")

    suspend fun wrongIds(profileId: Long): Set<String> =
        context.reviewDataStore.data.first()[key(profileId)] ?: emptySet()

    suspend fun recordAnswer(profileId: Long, questionId: String, correct: Boolean) {
        context.reviewDataStore.edit { prefs ->
            val k = key(profileId)
            val current = prefs[k] ?: emptySet()
            prefs[k] = if (correct) current - questionId else (current + questionId).take(200).toSet()
        }
    }
}
