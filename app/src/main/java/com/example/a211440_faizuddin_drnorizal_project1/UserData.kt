package com.example.a211440_faizuddin_drnorizal_project1

data class UserData(
    val userName: String = "Eco Explorer",
    val userState: String = "",
    val totalRecycled: Int = 0,
    val totalVisits: Int = 0,
    val totalEarned: Double = 0.0,
    val darkMode: Boolean = false
)

data class RecycleCategory(
    val name: String,
    val emoji: String,
    val ratePerItem: Double
)

data class RecycleLog(
    val summary: String,
    val items: Int,
    val earned: Double
)

data class IssueReport(
    val type: String,
    val location: String,
    val description: String
)

data class RecyclingCentre(
    val name: String,
    val state: String,
    val distanceKm: Double,
    val hours: String
)

val recycleCategories = listOf(
    RecycleCategory("Plastic bottle", "🧴", 0.05),
    RecycleCategory("Paper / newspaper", "📰", 0.03),
    RecycleCategory("Aluminium can", "🥫", 0.10),
    RecycleCategory("Glass bottle", "🍾", 0.08)
)

val sampleCentres = listOf(
    RecyclingCentre("Alam Flora Recycling Centre", "Selangor", 2.4, "9:00 AM – 6:00 PM"),
    RecyclingCentre("Shah Alam Green Hub", "Selangor", 5.1, "8:00 AM – 5:00 PM"),
    RecyclingCentre("KL Eco Drop-off Point", "Kuala Lumpur", 3.2, "9:00 AM – 7:00 PM"),
    RecyclingCentre("Bukit Jalil Recycle Station", "Kuala Lumpur", 6.8, "8:30 AM – 5:30 PM"),
    RecyclingCentre("Johor Bahru Recycling Centre", "Johor", 4.0, "9:00 AM – 6:00 PM"),
    RecyclingCentre("Georgetown Green Point", "Pulau Pinang", 2.9, "9:00 AM – 5:00 PM"),
    RecyclingCentre("Ipoh Eco Centre", "Perak", 3.7, "8:00 AM – 5:00 PM"),
    RecyclingCentre("Kuching Recycle Hub", "Sarawak", 5.5, "9:00 AM – 5:00 PM"),
    RecyclingCentre("Kota Kinabalu Eco Station", "Sabah", 4.6, "9:00 AM – 6:00 PM"),
    RecyclingCentre("Melaka Green Centre", "Melaka", 3.3, "9:00 AM – 5:30 PM"),
    RecyclingCentre("Putrajaya Recycling Point", "Putrajaya", 2.2, "8:00 AM – 6:00 PM")
)
