package com.example.data.model

enum class SustainabilityCategory(
    val displayName: String,
    val iconName: String,
    val colorHex: Long
) {
    ALL("All Signals", "AllInclusive", 0xFF10B981),
    CLEAN_ENERGY("Clean Energy", "Bolt", 0xFFF59E0B),
    CLIMATE_TECH("Climate Tech", "Memory", 0xFF0284C7),
    CIRCULAR_ECONOMY("Circular Economy", "Autorenew", 0xFF10B981),
    GREEN_POLICY("Policy & Carbon", "Gavel", 0xFF8B5CF6),
    CONSERVATION("Forest & Biodiversity", "Park", 0xFF059669),
    OCEAN_NATURE("Oceans & Water", "WaterDrop", 0xFF0D9488),
    SUSTAINABLE_CITIES("Eco Mobility & Cities", "DirectionsBus", 0xFFEC4899);

    companion object {
        fun fromString(value: String): SustainabilityCategory {
            return entries.find { it.name.equals(value, ignoreCase = true) || it.displayName.equals(value, ignoreCase = true) } ?: CLEAN_ENERGY
        }
    }
}

data class SustainabilityArticle(
    val id: String,
    val title: String,
    val summary: String,
    val fullContent: String,
    val category: SustainabilityCategory,
    val source: String,
    val publishedDate: String,
    val editionDate: String,
    val impactScore: Int, // 0 - 100
    val impactType: String, // e.g. "Breakthrough", "Policy Action", "Global Milestone"
    val keyTakeaways: List<String>,
    val actionableTip: String,
    val readTimeMinutes: Int,
    val isBookmarked: Boolean = false,
    val sourceUrl: String = "https://unep.org/news",
    val tags: List<String> = emptyList(),
    val timestamp: Long = System.currentTimeMillis()
)

data class DailyEdition(
    val editionDate: String, // e.g. "2026-08-29"
    val issueNumber: Int,
    val headline: String,
    val editorialSummary: String,
    val climateMetricLabel: String,
    val climateMetricValue: String,
    val ecoActionOfTheDay: String,
    val publishedTimestamp: Long,
    val articleCount: Int,
    val isPublished: Boolean = true
)

data class ScanTopic(
    val id: String,
    val name: String,
    val isEnabled: Boolean,
    val queryKeyword: String
)

data class PublishingStatus(
    val isScanning: Boolean = false,
    val currentScanPhase: String = "",
    val scanProgress: Float = 0f,
    val lastPublishTime: Long = 0L,
    val nextScheduledPublishTime: Long = 0L,
    val autoPublishDaily: Boolean = true,
    val totalArticlesScanned: Int = 0,
    val streakDays: Int = 1
)
