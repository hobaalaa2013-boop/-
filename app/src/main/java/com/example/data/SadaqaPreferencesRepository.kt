package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.TasbihTarget
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.sadaqaDataStore: DataStore<Preferences> by preferencesDataStore(name = "sadaqa_jariya_prefs")

data class PersistedSadaqaPrefs(
    val tasbihCurrentCount: Int = 0,
    val tasbihTotalCount: Long = 0L,
    val tasbihRounds: Int = 0,
    val selectedDhikrIndex: Int = 0,
    val tasbihTarget: TasbihTarget = TasbihTarget.THIRTY_THREE,
    val hapticsEnabled: Boolean = true,
    val duaCounts: Map<String, Int> = emptyMap(),
    val bookmarkedIdeaIds: Set<String> = emptySet(),
)

class SadaqaPreferencesRepository(private val context: Context) {

    private object Keys {
        val TASBIH_CURRENT = intPreferencesKey("tasbih_current")
        val TASBIH_TOTAL = longPreferencesKey("tasbih_total")
        val TASBIH_ROUNDS = intPreferencesKey("tasbih_rounds")
        val SELECTED_DHIKR = intPreferencesKey("selected_dhikr_index")
        val TASBIH_TARGET = stringPreferencesKey("tasbih_target")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val DUA_COUNTS = stringPreferencesKey("dua_counts_serialized")
        val BOOKMARKED_IDEAS = stringSetPreferencesKey("bookmarked_idea_ids")
    }

    val preferencesFlow: Flow<PersistedSadaqaPrefs> = context.sadaqaDataStore.data.map { prefs ->
        val targetName = prefs[Keys.TASBIH_TARGET] ?: TasbihTarget.THIRTY_THREE.name
        val target = TasbihTarget.entries.firstOrNull { it.name == targetName } ?: TasbihTarget.THIRTY_THREE
        PersistedSadaqaPrefs(
            tasbihCurrentCount = prefs[Keys.TASBIH_CURRENT] ?: 0,
            tasbihTotalCount = prefs[Keys.TASBIH_TOTAL] ?: 0L,
            tasbihRounds = prefs[Keys.TASBIH_ROUNDS] ?: 0,
            selectedDhikrIndex = prefs[Keys.SELECTED_DHIKR] ?: 0,
            tasbihTarget = target,
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true,
            duaCounts = deserializeCounts(prefs[Keys.DUA_COUNTS].orEmpty()),
            bookmarkedIdeaIds = prefs[Keys.BOOKMARKED_IDEAS] ?: emptySet(),
        )
    }

    suspend fun saveTasbih(current: Int, total: Long, rounds: Int) {
        context.sadaqaDataStore.edit { prefs ->
            prefs[Keys.TASBIH_CURRENT] = current
            prefs[Keys.TASBIH_TOTAL] = total
            prefs[Keys.TASBIH_ROUNDS] = rounds
        }
    }

    suspend fun saveSelectedDhikr(index: Int) {
        context.sadaqaDataStore.edit { prefs ->
            prefs[Keys.SELECTED_DHIKR] = index
        }
    }

    suspend fun saveTasbihTarget(target: TasbihTarget) {
        context.sadaqaDataStore.edit { prefs ->
            prefs[Keys.TASBIH_TARGET] = target.name
        }
    }

    suspend fun saveHapticsEnabled(enabled: Boolean) {
        context.sadaqaDataStore.edit { prefs ->
            prefs[Keys.HAPTICS_ENABLED] = enabled
        }
    }

    suspend fun saveDuaCounts(counts: Map<String, Int>) {
        context.sadaqaDataStore.edit { prefs ->
            prefs[Keys.DUA_COUNTS] = serializeCounts(counts)
        }
    }

    suspend fun saveBookmarkedIdeas(ids: Set<String>) {
        context.sadaqaDataStore.edit { prefs ->
            prefs[Keys.BOOKMARKED_IDEAS] = ids
        }
    }

    private fun serializeCounts(map: Map<String, Int>): String =
        map.entries.joinToString(separator = ";") { "${it.key}=${it.value}" }

    private fun deserializeCounts(raw: String): Map<String, Int> {
        if (raw.isBlank()) return emptyMap()
        return buildMap {
            raw.split(";").forEach { entry ->
                val parts = entry.split("=", limit = 2)
                if (parts.size == 2) {
                    val value = parts[1].toIntOrNull()
                    if (value != null && value >= 0) {
                        put(parts[0], value)
                    }
                }
            }
        }
    }
}
