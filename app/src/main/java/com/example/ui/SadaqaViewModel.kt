package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.SadaqaContent
import com.example.data.SadaqaPreferencesRepository
import com.example.model.DuaCategory
import com.example.model.SadaqaUiState
import com.example.model.TasbihTarget
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SadaqaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = SadaqaPreferencesRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(SadaqaUiState())
    val uiState: StateFlow<SadaqaUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.preferencesFlow.collect { prefs ->
                _uiState.update { current ->
                    val safeIndex = prefs.selectedDhikrIndex
                        .coerceIn(0, SadaqaContent.dhikrPhrases.lastIndex)
                    current.copy(
                        isLoaded = true,
                        duaCounts = prefs.duaCounts,
                        tasbihCurrentCount = prefs.tasbihCurrentCount,
                        tasbihTotalCount = prefs.tasbihTotalCount,
                        tasbihRounds = prefs.tasbihRounds,
                        selectedDhikrIndex = safeIndex,
                        tasbihTarget = prefs.tasbihTarget,
                        hapticsEnabled = prefs.hapticsEnabled,
                        bookmarkedIdeaIds = prefs.bookmarkedIdeaIds,
                    )
                }
            }
        }
    }

    fun selectDuaCategory(category: DuaCategory) {
        _uiState.update { it.copy(selectedDuaCategory = category) }
    }

    fun incrementDuaCount(duaId: String, targetCount: Int) {
        val currentMap = _uiState.value.duaCounts
        val existing = currentMap[duaId] ?: 0
        if (existing >= targetCount) return
        val updatedMap = currentMap + (duaId to (existing + 1))
        _uiState.update { it.copy(duaCounts = updatedMap) }
        viewModelScope.launch {
            repository.saveDuaCounts(updatedMap)
        }
    }

    fun resetDuaCount(duaId: String) {
        val updatedMap = _uiState.value.duaCounts - duaId
        _uiState.update { it.copy(duaCounts = updatedMap) }
        viewModelScope.launch {
            repository.saveDuaCounts(updatedMap)
        }
    }

    fun resetAllDuas() {
        _uiState.update { it.copy(duaCounts = emptyMap()) }
        viewModelScope.launch {
            repository.saveDuaCounts(emptyMap())
        }
    }

    fun incrementTasbih(): Boolean {
        val state = _uiState.value
        val target = state.tasbihTarget.count
        var nextCurrent = state.tasbihCurrentCount + 1
        val nextTotal = state.tasbihTotalCount + 1L
        var nextRounds = state.tasbihRounds
        var reachedRound = false

        if (target != null && nextCurrent >= target) {
            nextCurrent = 0
            nextRounds += 1
            reachedRound = true
        }

        _uiState.update {
            it.copy(
                tasbihCurrentCount = nextCurrent,
                tasbihTotalCount = nextTotal,
                tasbihRounds = nextRounds,
                targetReachedBannerVisible = reachedRound || it.targetReachedBannerVisible,
            )
        }

        viewModelScope.launch {
            repository.saveTasbih(nextCurrent, nextTotal, nextRounds)
            if (reachedRound) {
                delay(2200L)
                _uiState.update { it.copy(targetReachedBannerVisible = false) }
            }
        }
        return reachedRound
    }

    fun resetTasbihRound() {
        val total = _uiState.value.tasbihTotalCount
        val rounds = _uiState.value.tasbihRounds
        _uiState.update {
            it.copy(tasbihCurrentCount = 0, targetReachedBannerVisible = false)
        }
        viewModelScope.launch {
            repository.saveTasbih(0, total, rounds)
        }
    }

    fun resetTasbihAll() {
        _uiState.update {
            it.copy(
                tasbihCurrentCount = 0,
                tasbihTotalCount = 0L,
                tasbihRounds = 0,
                targetReachedBannerVisible = false,
            )
        }
        viewModelScope.launch {
            repository.saveTasbih(0, 0L, 0)
        }
    }

    fun selectDhikr(index: Int) {
        val safeIndex = index.coerceIn(0, SadaqaContent.dhikrPhrases.lastIndex)
        _uiState.update {
            it.copy(
                selectedDhikrIndex = safeIndex,
                tasbihCurrentCount = 0,
                targetReachedBannerVisible = false,
            )
        }
        viewModelScope.launch {
            repository.saveSelectedDhikr(safeIndex)
            repository.saveTasbih(0, _uiState.value.tasbihTotalCount, _uiState.value.tasbihRounds)
        }
    }

    fun selectTasbihTarget(target: TasbihTarget) {
        _uiState.update {
            it.copy(
                tasbihTarget = target,
                tasbihCurrentCount = 0,
                targetReachedBannerVisible = false,
            )
        }
        viewModelScope.launch {
            repository.saveTasbihTarget(target)
            repository.saveTasbih(0, _uiState.value.tasbihTotalCount, _uiState.value.tasbihRounds)
        }
    }

    fun toggleHaptics() {
        val next = !_uiState.value.hapticsEnabled
        _uiState.update { it.copy(hapticsEnabled = next) }
        viewModelScope.launch {
            repository.saveHapticsEnabled(next)
        }
    }

    fun toggleCharityBookmark(ideaId: String) {
        val current = _uiState.value.bookmarkedIdeaIds
        val updated = if (current.contains(ideaId)) current - ideaId else current + ideaId
        _uiState.update { it.copy(bookmarkedIdeaIds = updated) }
        viewModelScope.launch {
            repository.saveBookmarkedIdeas(updated)
        }
    }
}
