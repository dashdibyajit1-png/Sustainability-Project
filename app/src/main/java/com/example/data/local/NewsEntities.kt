package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.DailyEdition
import com.example.data.model.SustainabilityArticle
import com.example.data.model.SustainabilityCategory

@Entity(tableName = "sustainability_articles")
data class NewsEntity(
    @PrimaryKey val id: String,
    val title: String,
    val summary: String,
    val fullContent: String,
    val category: String,
    val source: String,
    val publishedDate: String,
    val editionDate: String,
    val impactScore: Int,
    val impactType: String,
    val keyTakeaways: List<String>,
    val actionableTip: String,
    val readTimeMinutes: Int,
    val isBookmarked: Boolean,
    val sourceUrl: String,
    val tags: List<String>,
    val timestamp: Long
) {
    fun toDomain(): SustainabilityArticle = SustainabilityArticle(
        id = id,
        title = title,
        summary = summary,
        fullContent = fullContent,
        category = SustainabilityCategory.fromString(category),
        source = source,
        publishedDate = publishedDate,
        editionDate = editionDate,
        impactScore = impactScore,
        impactType = impactType,
        keyTakeaways = keyTakeaways,
        actionableTip = actionableTip,
        readTimeMinutes = readTimeMinutes,
        isBookmarked = isBookmarked,
        sourceUrl = sourceUrl,
        tags = tags,
        timestamp = timestamp
    )

    companion object {
        fun fromDomain(article: SustainabilityArticle): NewsEntity = NewsEntity(
            id = article.id,
            title = article.title,
            summary = article.summary,
            fullContent = article.fullContent,
            category = article.category.name,
            source = article.source,
            publishedDate = article.publishedDate,
            editionDate = article.editionDate,
            impactScore = article.impactScore,
            impactType = article.impactType,
            keyTakeaways = article.keyTakeaways,
            actionableTip = article.actionableTip,
            readTimeMinutes = article.readTimeMinutes,
            isBookmarked = article.isBookmarked,
            sourceUrl = article.sourceUrl,
            tags = article.tags,
            timestamp = article.timestamp
        )
    }
}

@Entity(tableName = "daily_editions")
data class DailyEditionEntity(
    @PrimaryKey val editionDate: String,
    val issueNumber: Int,
    val headline: String,
    val editorialSummary: String,
    val climateMetricLabel: String,
    val climateMetricValue: String,
    val ecoActionOfTheDay: String,
    val publishedTimestamp: Long,
    val articleCount: Int,
    val isPublished: Boolean
) {
    fun toDomain(): DailyEdition = DailyEdition(
        editionDate = editionDate,
        issueNumber = issueNumber,
        headline = headline,
        editorialSummary = editorialSummary,
        climateMetricLabel = climateMetricLabel,
        climateMetricValue = climateMetricValue,
        ecoActionOfTheDay = ecoActionOfTheDay,
        publishedTimestamp = publishedTimestamp,
        articleCount = articleCount,
        isPublished = isPublished
    )

    companion object {
        fun fromDomain(edition: DailyEdition): DailyEditionEntity = DailyEditionEntity(
            editionDate = edition.editionDate,
            issueNumber = edition.issueNumber,
            headline = edition.headline,
            editorialSummary = edition.editorialSummary,
            climateMetricLabel = edition.climateMetricLabel,
            climateMetricValue = edition.climateMetricValue,
            ecoActionOfTheDay = edition.ecoActionOfTheDay,
            publishedTimestamp = edition.publishedTimestamp,
            articleCount = edition.articleCount,
            isPublished = edition.isPublished
        )
    }
}
