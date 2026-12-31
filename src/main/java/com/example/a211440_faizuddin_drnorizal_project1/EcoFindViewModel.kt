package com.example.a211440_faizuddin_drnorizal_project1

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class EcoFindViewModel : ViewModel() {

    var userData by mutableStateOf(UserData())
        private set

    var recycleLogs by mutableStateOf(listOf<RecycleLog>())
        private set

    var reports by mutableStateOf(listOf<IssueReport>())
        private set

    fun updateUserName(newName: String) {
        userData = userData.copy(userName = newName)
    }

    fun updateUserState(newState: String) {
        userData = userData.copy(userState = newState)
    }


    fun setDarkMode(enabled: Boolean) {
        userData = userData.copy(darkMode = enabled)
    }

    fun calculateEarnings(counts: Map<String, Int>): Double =
        recycleCategories.sumOf { (counts[it.name] ?: 0) * it.ratePerItem }

    fun logRecycling(counts: Map<String, Int>) {
        val items = counts.values.sum()
        if (items <= 0) return
        val earned = calculateEarnings(counts)
        val summary = recycleCategories
            .filter { (counts[it.name] ?: 0) > 0 }
            .joinToString(", ") { "${counts[it.name]} ${it.name}" }

        recycleLogs = listOf(RecycleLog(summary, items, earned)) + recycleLogs
        userData = userData.copy(
            totalRecycled = userData.totalRecycled + items,
            totalEarned = userData.totalEarned + earned
        )
    }

    fun logVisit() {
        userData = userData.copy(totalVisits = userData.totalVisits + 1)
    }

    fun addReport(report: IssueReport) {
        reports = listOf(report) + reports
    }
}
