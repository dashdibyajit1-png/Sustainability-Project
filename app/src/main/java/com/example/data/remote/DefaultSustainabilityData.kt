package com.example.data.remote

import com.example.data.model.DailyEdition
import com.example.data.model.SustainabilityArticle
import com.example.data.model.SustainabilityCategory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DefaultSustainabilityData {

    fun getTodayDateString(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    fun getFormattedDisplayDate(): String {
        return SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.US).format(Date())
    }

    fun getDefaultTodayEdition(dateString: String = getTodayDateString()): DailyEdition {
        return DailyEdition(
            editionDate = dateString,
            issueNumber = 184,
            headline = "Global Renewable Capacity Surpasses Fossil Power in Key Grids",
            editorialSummary = "Today's daily sustainability scan highlights historic breakthroughs in next-generation sodium-ion grid storage, landmark EU biodiversity corridors, and circular textile innovations replacing petroleum synthetics.",
            climateMetricLabel = "Global Clean Grid Share",
            climateMetricValue = "46.8% Today",
            ecoActionOfTheDay = "Audit home thermal efficiency: lowering your thermostat by 1°C reduces annual heating footprint by up to 300kg CO₂.",
            publishedTimestamp = System.currentTimeMillis(),
            articleCount = 6,
            isPublished = true
        )
    }

    fun getDefaultTodayArticles(dateString: String = getTodayDateString()): List<SustainabilityArticle> {
        val now = System.currentTimeMillis()
        return listOf(
            SustainabilityArticle(
                id = "art_${dateString}_1",
                title = "Next-Gen Sodium-Ion Grid Storage Reaches Industrial Commercial Scale",
                summary = "A breakthrough in cobalt- and lithium-free sodium battery infrastructure enables long-duration grid stabilization at 40% lower cost than conventional lithium cells.",
                fullContent = "Energy transition operators across Europe and North America have commissioned the largest multi-gigawatt-hour sodium-ion battery complex to date. Unlike traditional lithium-ion chemistries that rely on scarce mineral extraction and volatile supply chains, sodium-ion technology utilizes abundant earth minerals, drastically reducing lifecycle carbon emissions and mining impact.\n\nEngineers confirmed the installation demonstrated 94% round-trip efficiency during extreme temperature variations. This breakthrough unlocks decentralized renewable balancing for regional wind and solar farms, preventing clean energy curtailment and ensuring continuous clean power supply overnight.",
                category = SustainabilityCategory.CLEAN_ENERGY,
                source = "Global Energy Review",
                publishedDate = "Today • 08:30 AM",
                editionDate = dateString,
                impactScore = 96,
                impactType = "Breakthrough Innovation",
                keyTakeaways = listOf(
                    "40% cost reduction compared to conventional lithium grid storage systems",
                    "Completely eliminates reliance on cobalt, nickel, and rare-earth supply chains",
                    "Prevents renewable energy curtailment during peak daylight and windy hours"
                ),
                actionableTip = "Advocate for municipal community solar storage initiatives in your local energy co-op.",
                readTimeMinutes = 4,
                sourceUrl = "https://iea.org/reports/clean-energy-progress",
                tags = listOf("Energy Storage", "Sodium-Ion", "Grid Resilience", "Clean Power"),
                timestamp = now - 3600000 * 2
            ),
            SustainabilityArticle(
                id = "art_${dateString}_2",
                title = "Global Treaty Ratified: 30% of High Seas Oceans Granted Full Marine Sanctuary Status",
                summary = "Over 80 coastal nations have formalized enforcement protocols protecting international ocean corridors from industrial seabed mining and unsustainable trawling.",
                fullContent = "In a historic milestone for global ocean conservation, international delegates have ratified binding conservation zones covering key marine biodiversity hotspots. Covering over 12 million square kilometers of high seas, the treaty establishes zero-extraction zones, satellite surveillance against illegal fishing, and comprehensive ecological restoration corridors.\n\nMarine biologists emphasize that protected open ocean ecosystems serve as the planet's primary blue carbon sink, absorbing approximately 25% of all anthropogenic carbon emissions and stabilizing global weather systems.",
                category = SustainabilityCategory.OCEAN_NATURE,
                source = "UNEP Ocean Gazette",
                publishedDate = "Today • 07:15 AM",
                editionDate = dateString,
                impactScore = 98,
                impactType = "Global Policy Milestone",
                keyTakeaways = listOf(
                    "Over 12 million square kilometers of international waters under full protection",
                    "Blue carbon sequestration protected from deep-sea mineral dredging",
                    "Real-time AI satellite tracking mandated for commercial maritime fleets"
                ),
                actionableTip = "Choose certified sustainable seafood (MSC certified) and support marine conservation trusts.",
                readTimeMinutes = 5,
                sourceUrl = "https://unep.org/marine-treaty",
                tags = listOf("Ocean Conservation", "Blue Carbon", "Marine Sanctuaries", "Biodiversity"),
                timestamp = now - 3600000 * 3
            ),
            SustainabilityArticle(
                id = "art_${dateString}_3",
                title = "Enzymatic Plastic Recycling Factory Recovers 99% Virgin-Quality PET from Mixed Waste",
                summary = "Industrial bio-recycling facilities achieve full circularity for colored and multi-layer plastics previously destined for landfills and incineration.",
                fullContent = "A new industrial biotechnology complex has entered full commercial production, deploying engineered bacterial enzymes that break down complex polyethylene terephthalate (PET) into its core monomers in less than 16 hours. \n\nThe resulting purified monomers can be re-polymerized into food-grade, virgin-equivalent polymers indefinitely without mechanical degradation. Life-cycle assessments indicate an 80% reduction in carbon footprint compared to petrochemical plastic manufacturing.",
                category = SustainabilityCategory.CIRCULAR_ECONOMY,
                source = "Circular Economy Insights",
                publishedDate = "Today • 06:45 AM",
                editionDate = dateString,
                impactScore = 91,
                impactType = "Circular Breakthrough",
                keyTakeaways = listOf(
                    "Deconstructs complex plastic polymers back to pure molecular building blocks in 16 hours",
                    "Reduces virgin plastic manufacturing emissions by up to 80%",
                    "Handles contaminated, dyed, and mixed polyester textiles seamlessly"
                ),
                actionableTip = "Support apparel brands using 100% closed-loop circular polyester and avoid fast fashion disposables.",
                readTimeMinutes = 3,
                sourceUrl = "https://ellenmacarthurfoundation.org",
                tags = listOf("Plastic Recycling", "Enzyme Bio-Tech", "Circular Economy", "Zero Waste"),
                timestamp = now - 3600000 * 4
            ),
            SustainabilityArticle(
                id = "art_${dateString}_4",
                title = "Metropolitan Transit Fleet Converts 10,000 Buses to Solid-State Electric & Hydrogen",
                summary = "Major urban hubs announce rapid decarbonization of public transport, slashing urban smog by 62% in trial districts.",
                fullContent = "Urban transit authorities across 15 global mega-cities have fast-tracked bus electrification programs, deploying next-generation electric and green hydrogen buses equipped with regenerative braking. \n\nAir quality sensors documented an immediate 62% plunge in particulate matter (PM2.5) and nitrous oxides along main transit arteries. Cities are funding the expansion through congestion pricing and green municipal bonds.",
                category = SustainabilityCategory.SUSTAINABLE_CITIES,
                source = "Urban Eco Mobility",
                publishedDate = "Today • 05:30 AM",
                editionDate = dateString,
                impactScore = 88,
                impactType = "Urban Decarbonization",
                keyTakeaways = listOf(
                    "Over 10,000 diesel public transit vehicles retired ahead of schedule",
                    "62% reduction in hazardous urban particulate matter (PM2.5)",
                    "Grid integration provides bidirectional vehicle-to-grid (V2G) backup"
                ),
                actionableTip = "Incorporate electrified public transit, cycling, or walking for daily urban commuting.",
                readTimeMinutes = 4,
                sourceUrl = "https://c40.org/clean-transit",
                tags = listOf("Electric Buses", "Clean Air", "Smart Cities", "V2G"),
                timestamp = now - 3600000 * 5
            ),
            SustainabilityArticle(
                id = "art_${dateString}_5",
                title = "Agroforestry Project Restores 500,000 Hectares of Degraded Farmland",
                summary = "Regenerative soil practices combining shade-tolerant crops and native canopy trees boost farmer crop yields by 35% while capturing carbon.",
                fullContent = "A cooperative network of over 40,000 smallholder farmers has completed the regeneration of half a million hectares of depleted agricultural land. By integrating native nitrogen-fixing trees, perennial cover crops, and microbial biochar soil amendments, the project has restored water retention by 45%.\n\nSatellite soil moisture analysis confirmed that the agroforestry canopy protects sensitive crops during heatwaves, reducing water irrigation needs by nearly half.",
                category = SustainabilityCategory.CONSERVATION,
                source = "Regenerative Agriculture Journal",
                publishedDate = "Today • 04:15 AM",
                editionDate = dateString,
                impactScore = 89,
                impactType = "Ecosystem Restoration",
                keyTakeaways = listOf(
                    "500,000 hectares restored with native multi-tier canopy cover",
                    "Farmer yields increased by 35% while eliminating synthetic chemical runoff",
                    "Soil carbon sequestration rate multiplied 4x over conventional tilling"
                ),
                actionableTip = "Prioritize purchasing food certified with regenerative organic and shade-grown standards.",
                readTimeMinutes = 3,
                sourceUrl = "https://fao.org/agroforestry",
                tags = listOf("Regenerative Agriculture", "Soil Health", "Agroforestry", "Carbon Sink"),
                timestamp = now - 3600000 * 6
            ),
            SustainabilityArticle(
                id = "art_${dateString}_6",
                title = "Direct Air Carbon Capture Facility Powered Entirely by Geothermal Energy Goes Online",
                summary = "New mega-facility permanently mineralizes captured atmospheric CO2 into basalt rock formations with verifiable permanent storage.",
                fullContent = "Engineers have officially powered on the world's highest-capacity geothermal direct air capture (DAC) complex. The facility pulls ambient air through modular filter matrices, extracts carbon dioxide, and injects it deep underground into porous volcanic basalt, where natural chemical reactions turn the gas into solid stone within two years.\n\nBecause the entire process is energized by 100% baseload geothermal power, the facility achieves a net negative carbon efficiency of 92%.",
                category = SustainabilityCategory.CLIMATE_TECH,
                source = "Climate Tech Review",
                publishedDate = "Today • 03:00 AM",
                editionDate = dateString,
                impactScore = 94,
                impactType = "Deep Tech Milestone",
                keyTakeaways = listOf(
                    "Operates with zero fossil fuel inputs via dedicated geothermal wells",
                    "Permanently binds atmospheric CO2 into solid carbonate stone",
                    "Verified 92% net carbon removal efficiency from ambient atmosphere"
                ),
                actionableTip = "Follow carbon removal standards and advocate for strict additionality rules in carbon offset registries.",
                readTimeMinutes = 4,
                sourceUrl = "https://climateremoval.org",
                tags = listOf("Carbon Capture", "Geothermal", "Mineralization", "Climate Tech"),
                timestamp = now - 3600000 * 7
            )
        )
    }
}
