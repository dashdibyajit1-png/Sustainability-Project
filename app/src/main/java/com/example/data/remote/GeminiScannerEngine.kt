package com.example.data.remote

import android.util.Log
import com.example.data.model.DailyEdition
import com.example.data.model.SustainabilityArticle
import com.example.data.model.SustainabilityCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class GeminiScannerEngine {

    private val apiService = GeminiClient.service

    suspend fun scanAndPublishDailyEdition(
        topics: List<String> = listOf("Clean Energy", "Climate Tech", "Circular Economy", "Green Policy", "Biodiversity", "Ocean Health"),
        customFocusQuery: String? = null,
        onProgressUpdate: (phase: String, progress: Float) -> Unit = { _, _ -> }
    ): Pair<DailyEdition, List<SustainabilityArticle>> = withContext(Dispatchers.IO) {
        val todayDate = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val apiKey = GeminiClient.getApiKey()

        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            Log.w("GeminiScannerEngine", "Gemini API key is not configured. Falling back to curated default edition.")
            onProgressUpdate("Synthesizing curated sustainability edition...", 0.9f)
            return@withContext Pair(
                DefaultSustainabilityData.getDefaultTodayEdition(todayDate),
                DefaultSustainabilityData.getDefaultTodayArticles(todayDate)
            )
        }

        try {
            onProgressUpdate("Initiating global sustainability signals scan...", 0.2f)

            val topicListStr = topics.joinToString(", ")
            val focusDirective = if (!customFocusQuery.isNullOrBlank()) {
                "Special scanner focus area requested: \"$customFocusQuery\". Ensure at least one in-depth breaking investigative story covers this focus."
            } else ""

            val prompt = """
                You are EcoPulse AI, an expert investigative sustainability journalist, environmental scientist, and news scanner engine.
                Today's date is $todayDate.
                Scan for recent breakthrough news, innovations, policy actions, and scientific milestones in global sustainability across these categories: $topicListStr.
                $focusDirective

                Generate a complete Daily Sustainability Edition in strict JSON format.
                Follow this exact JSON structure:
                {
                  "issueNumber": 185,
                  "headline": "Lead headline summarizing today's most significant sustainability breakthrough",
                  "editorialSummary": "A punchy, insightful 2-3 sentence executive editorial synthesis of today's global sustainability landscape.",
                  "climateMetricLabel": "Short metric title (e.g. Global Renewable Power Share, Methane Reduction Progress, Reforestation Rate)",
                  "climateMetricValue": "Value with unit (e.g. 48.2% Clean Power, -18% Methane, +2.4M Hectares)",
                  "ecoActionOfTheDay": "One specific, highly practical, high-impact action a person or team can take today.",
                  "articles": [
                    {
                      "title": "Compelling, journalistic article title",
                      "summary": "2-3 sentence executive TL;DR summary explaining what happened and why it matters.",
                      "fullContent": "A detailed 3-4 paragraph article with background, technological/policy mechanics, environmental impact metrics, and future outlook.",
                      "category": "CLEAN_ENERGY", // Choose strictly from: CLEAN_ENERGY, CLIMATE_TECH, CIRCULAR_ECONOMY, GREEN_POLICY, CONSERVATION, OCEAN_NATURE, SUSTAINABLE_CITIES
                      "source": "Realistic publication/organization name (e.g. Global Clean Energy Journal, UNEP News, Climate Tech Wire, Circular Economy Institute)",
                      "impactScore": 92, // Integer 1-100 representing environmental significance
                      "impactType": "Breakthrough Innovation", // E.g. Global Policy Milestone, Circular Breakthrough, Tech Innovation, Deep Decarbonization
                      "keyTakeaways": [
                        "Key quantitative takeaway 1",
                        "Key ecological or societal takeaway 2",
                        "Key economic or adoption takeaway 3"
                      ],
                      "actionableTip": "A direct action recommendation for readers or businesses.",
                      "readTimeMinutes": 4,
                      "tags": ["Solar", "Grid", "Storage"]
                    }
                  ]
                }
                Generate 5 to 7 high-quality, diverse, inspiring and fact-based sustainability articles covering diverse categories.
                Respond with ONLY the raw valid JSON object. No Markdown code blocks or wrapping backticks.
            """.trimIndent()

            onProgressUpdate("Analyzing energy transition and climate data...", 0.5f)

            val request = GeminiRequest(
                contents = listOf(
                    GeminiContent(
                        parts = listOf(GeminiPart(text = prompt)),
                        role = "user"
                    )
                )
            )

            val response = apiService.generateContent(apiKey, request)
            val rawText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""

            onProgressUpdate("Curating and publishing daily edition...", 0.85f)

            val cleanJson = cleanJsonString(rawText)
            val parsedResult = parseEditionJson(cleanJson, todayDate)

            onProgressUpdate("Edition published successfully!", 1.0f)
            return@withContext parsedResult
        } catch (e: Exception) {
            Log.e("GeminiScannerEngine", "Error scanning sustainability news via Gemini API", e)
            onProgressUpdate("Offline mode fallback loaded", 1.0f)
            return@withContext Pair(
                DefaultSustainabilityData.getDefaultTodayEdition(todayDate),
                DefaultSustainabilityData.getDefaultTodayArticles(todayDate)
            )
        }
    }

    suspend fun scanSpecificTopic(
        topicQuery: String
    ): SustainabilityArticle = withContext(Dispatchers.IO) {
        val todayDate = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val apiKey = GeminiClient.getApiKey()

        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext SustainabilityArticle(
                id = "custom_${UUID.randomUUID()}",
                title = "Sustainability Spotlight: $topicQuery",
                summary = "Latest investigative insights and environmental breakthroughs regarding $topicQuery.",
                fullContent = "A focused investigation into $topicQuery reveals accelerated research and commercial deployment across leading eco-innovation hubs.\n\nKey stakeholders are optimizing resource efficiency, circular lifecycle management, and emissions reduction pathways to achieve net-zero targets.",
                category = SustainabilityCategory.CLIMATE_TECH,
                source = "EcoPulse Research Desk",
                publishedDate = "Just Now",
                editionDate = todayDate,
                impactScore = 87,
                impactType = "Investigative Focus",
                keyTakeaways = listOf(
                    "Accelerated commercialization and tech scaling in $topicQuery",
                    "Significantly lowers lifecycle emissions compared to baseline technologies",
                    "Strong multi-sector demand driving green investments"
                ),
                actionableTip = "Explore how $topicQuery solutions can be integrated into your regional sustainability strategy.",
                readTimeMinutes = 3,
                tags = listOf(topicQuery, "Eco Innovation")
            )
        }

        try {
            val prompt = """
                You are EcoPulse AI. Perform a targeted deep-dive scan on this sustainability topic: "$topicQuery".
                Generate a single comprehensive news story in strict JSON:
                {
                  "title": "Compelling journalistic headline about $topicQuery",
                  "summary": "2-3 sentence TL;DR summary",
                  "fullContent": "A rich 3 paragraph article detailing technological innovations, environmental impact, real-world case studies, and future trajectory.",
                  "category": "CLIMATE_TECH", // Choose from: CLEAN_ENERGY, CLIMATE_TECH, CIRCULAR_ECONOMY, GREEN_POLICY, CONSERVATION, OCEAN_NATURE, SUSTAINABLE_CITIES
                  "source": "EcoPulse Intelligence",
                  "impactScore": 90,
                  "impactType": "Deep Tech Spotlight",
                  "keyTakeaways": ["Takeaway 1", "Takeaway 2", "Takeaway 3"],
                  "actionableTip": "Practical takeaway for readers",
                  "readTimeMinutes": 4,
                  "tags": ["$topicQuery", "Innovation"]
                }
                Return ONLY valid JSON.
            """.trimIndent()

            val request = GeminiRequest(
                contents = listOf(
                    GeminiContent(
                        parts = listOf(GeminiPart(text = prompt)),
                        role = "user"
                    )
                )
            )
            val response = apiService.generateContent(apiKey, request)
            val rawText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""
            val cleanJson = cleanJsonString(rawText)
            val jsonObject = JSONObject(cleanJson)

            val takeaways = mutableListOf<String>()
            val takeawaysArr = jsonObject.optJSONArray("keyTakeaways")
            if (takeawaysArr != null) {
                for (i in 0 until takeawaysArr.length()) {
                    takeaways.add(takeawaysArr.getString(i))
                }
            }

            val tags = mutableListOf<String>()
            val tagsArr = jsonObject.optJSONArray("tags")
            if (tagsArr != null) {
                for (i in 0 until tagsArr.length()) {
                    tags.add(tagsArr.getString(i))
                }
            }

            SustainabilityArticle(
                id = "custom_${UUID.randomUUID()}",
                title = jsonObject.optString("title", "Sustainability Spotlight: $topicQuery"),
                summary = jsonObject.optString("summary", "New findings in $topicQuery."),
                fullContent = jsonObject.optString("fullContent", "Detailed article content."),
                category = SustainabilityCategory.fromString(jsonObject.optString("category", "CLIMATE_TECH")),
                source = jsonObject.optString("source", "EcoPulse Intelligence"),
                publishedDate = "Just Now",
                editionDate = todayDate,
                impactScore = jsonObject.optInt("impactScore", 88),
                impactType = jsonObject.optString("impactType", "Targeted Investigation"),
                keyTakeaways = if (takeaways.isNotEmpty()) takeaways else listOf("Key ecological improvement reported", "Deployment accelerating rapidly"),
                actionableTip = jsonObject.optString("actionableTip", "Stay informed on emerging clean solutions."),
                readTimeMinutes = jsonObject.optInt("readTimeMinutes", 3),
                tags = if (tags.isNotEmpty()) tags else listOf(topicQuery),
                timestamp = System.currentTimeMillis()
            )
        } catch (e: Exception) {
            Log.e("GeminiScannerEngine", "Error scanning specific topic", e)
            SustainabilityArticle(
                id = "custom_${UUID.randomUUID()}",
                title = "Spotlight: $topicQuery",
                summary = "Latest sustainability advancements in $topicQuery.",
                fullContent = "Progress in $topicQuery continues to support global decarbonization and ecological restoration targets.",
                category = SustainabilityCategory.CLIMATE_TECH,
                source = "EcoPulse Desk",
                publishedDate = "Just Now",
                editionDate = todayDate,
                impactScore = 85,
                impactType = "Special Report",
                keyTakeaways = listOf("Advances in efficiency", "Lower ecological footprint"),
                actionableTip = "Adopt eco-conscious practices in this field.",
                readTimeMinutes = 3,
                tags = listOf(topicQuery)
            )
        }
    }

    private fun cleanJsonString(raw: String): String {
        var clean = raw.trim()
        if (clean.startsWith("```json")) {
            clean = clean.removePrefix("```json").trim()
        } else if (clean.startsWith("```")) {
            clean = clean.removePrefix("```").trim()
        }
        if (clean.endsWith("```")) {
            clean = clean.removeSuffix("```").trim()
        }
        val firstBrace = clean.indexOf('{')
        val lastBrace = clean.lastIndexOf('}')
        if (firstBrace != -1 && lastBrace != -1 && lastBrace > firstBrace) {
            clean = clean.substring(firstBrace, lastBrace + 1)
        }
        return clean
    }

    private fun parseEditionJson(
        jsonString: String,
        todayDate: String
    ): Pair<DailyEdition, List<SustainabilityArticle>> {
        val root = JSONObject(jsonString)

        val issueNumber = root.optInt("issueNumber", 185)
        val headline = root.optString("headline", "Global Sustainability News Briefing")
        val editorialSummary = root.optString("editorialSummary", "Today's scanned signals across clean energy, biodiversity and climate solutions.")
        val climateMetricLabel = root.optString("climateMetricLabel", "Global Clean Energy Share")
        val climateMetricValue = root.optString("climateMetricValue", "47.5%")
        val ecoActionOfTheDay = root.optString("ecoActionOfTheDay", "Reduce energy consumption during peak grid hours.")

        val articlesList = mutableListOf<SustainabilityArticle>()
        val articlesArr = root.optJSONArray("articles") ?: JSONArray()

        for (i in 0 until articlesArr.length()) {
            val artObj = articlesArr.getJSONObject(i)
            val takeaways = mutableListOf<String>()
            val takArr = artObj.optJSONArray("keyTakeaways")
            if (takArr != null) {
                for (j in 0 until takArr.length()) {
                    takeaways.add(takArr.getString(j))
                }
            }

            val tags = mutableListOf<String>()
            val tagsArr = artObj.optJSONArray("tags")
            if (tagsArr != null) {
                for (j in 0 until tagsArr.length()) {
                    tags.add(tagsArr.getString(j))
                }
            }

            val article = SustainabilityArticle(
                id = "ai_${todayDate}_${i + 1}_${UUID.randomUUID().toString().take(6)}",
                title = artObj.optString("title", "Sustainability Milestone #$i"),
                summary = artObj.optString("summary", "Summary of breakthrough event."),
                fullContent = artObj.optString("fullContent", "Full content description of sustainability progress."),
                category = SustainabilityCategory.fromString(artObj.optString("category", "CLEAN_ENERGY")),
                source = artObj.optString("source", "EcoPulse Daily Wire"),
                publishedDate = "Today • Published Daily",
                editionDate = todayDate,
                impactScore = artObj.optInt("impactScore", 90),
                impactType = artObj.optString("impactType", "Verified Impact"),
                keyTakeaways = if (takeaways.isNotEmpty()) takeaways else listOf("Major efficiency advancement", "Supports net-zero pathway"),
                actionableTip = artObj.optString("actionableTip", "Adopt energy efficient practices."),
                readTimeMinutes = artObj.optInt("readTimeMinutes", 4),
                tags = tags,
                timestamp = System.currentTimeMillis() - (i * 1800000)
            )
            articlesList.add(article)
        }

        if (articlesList.isEmpty()) {
            articlesList.addAll(DefaultSustainabilityData.getDefaultTodayArticles(todayDate))
        }

        val edition = DailyEdition(
            editionDate = todayDate,
            issueNumber = issueNumber,
            headline = headline,
            editorialSummary = editorialSummary,
            climateMetricLabel = climateMetricLabel,
            climateMetricValue = climateMetricValue,
            ecoActionOfTheDay = ecoActionOfTheDay,
            publishedTimestamp = System.currentTimeMillis(),
            articleCount = articlesList.size,
            isPublished = true
        )

        return Pair(edition, articlesList)
    }
}
