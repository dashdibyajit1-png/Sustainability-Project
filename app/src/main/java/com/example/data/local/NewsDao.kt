package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM sustainability_articles WHERE editionDate = :date ORDER BY timestamp DESC")
    fun getArticlesForEdition(date: String): Flow<List<NewsEntity>>

    @Query("SELECT * FROM sustainability_articles ORDER BY timestamp DESC")
    fun getAllArticles(): Flow<List<NewsEntity>>

    @Query("SELECT * FROM sustainability_articles WHERE isBookmarked = 1 ORDER BY timestamp DESC")
    fun getBookmarkedArticles(): Flow<List<NewsEntity>>

    @Query("SELECT * FROM sustainability_articles WHERE category = :category ORDER BY timestamp DESC")
    fun getArticlesByCategory(category: String): Flow<List<NewsEntity>>

    @Query("SELECT * FROM sustainability_articles WHERE title LIKE '%' || :query || '%' OR summary LIKE '%' || :query || '%' OR fullContent LIKE '%' || :query || '%'")
    fun searchArticles(query: String): Flow<List<NewsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<NewsEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: NewsEntity)

    @Query("UPDATE sustainability_articles SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun setBookmark(id: String, isBookmarked: Boolean)

    @Query("SELECT COUNT(*) FROM sustainability_articles")
    suspend fun getTotalArticleCount(): Int

    // Daily Editions
    @Query("SELECT * FROM daily_editions ORDER BY editionDate DESC")
    fun getAllEditions(): Flow<List<DailyEditionEntity>>

    @Query("SELECT * FROM daily_editions WHERE editionDate = :date LIMIT 1")
    suspend fun getEditionByDate(date: String): DailyEditionEntity?

    @Query("SELECT * FROM daily_editions ORDER BY editionDate DESC LIMIT 1")
    suspend fun getLatestEdition(): DailyEditionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEdition(edition: DailyEditionEntity)
}
