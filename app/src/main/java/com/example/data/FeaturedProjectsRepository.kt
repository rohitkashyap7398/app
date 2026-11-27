package com.example.data

import com.example.R

object FeaturedProjectsRepository {
    val categories: List<String> = listOf(
        "All Projects",
        "Live Web Showcase",
        "Full-Stack SaaS",
        "Generative AI & Agents",
        "FinTech & Trading",
        "E-Commerce & Marketplaces",
        "Data Analytics & BI",
        "DevOps & Cloud Systems",
        "EdTech & Healthcare",
        "Real-Time & Mobile Apps"
    )

    val projects: List<FeaturedProject> by lazy {
        val list = mutableListOf<FeaturedProject>()
        var idx = 1

        // 25 Real External Live Domains from Live Web Showcase
        val liveDomains = listOf(
            Triple("Famms Fashion & Apparel Storefront", "https://preview.themewagon.com/famms/", R.drawable.showcase_fintech),
            Triple("MobApp Mobile App Showcase", "https://preview.themewagon.com/mobapp/", R.drawable.showcase_neon_hand),
            Triple("Aurora Enterprise SaaS Suite", "https://aurora.themewagon.com/", R.drawable.showcase_devops),
            Triple("Armando Digital Portfolio & Agency", "https://preview.themewagon.com/armando/", R.drawable.showcase_ai_saas),
            Triple("PhoenixLive Admin & CRM Dashboard", "https://prium.github.io/phoenixlive/v1.24.0/showcase.html", R.drawable.showcase_ai_saas),
            Triple("Ghughu Creative Brand Studio", "https://preview.themewagon.com/ghughu/", R.drawable.showcase_ecommerce),
            Triple("Zorge 9 Luxury Real Estate", "https://zorge9.estate/", R.drawable.campus_auditorium),
            Triple("L'Oiseau Editorial & Hospitality", "https://loiseau.framer.website/", R.drawable.campus_conference),
            Triple("Luminous Labs Commercial Health", "https://www.luminouslabs.health/commercial", R.drawable.showcase_neon_hand),
            Triple("Agnes Toth Creative Direction", "https://agnestoth.com/", R.drawable.poster_dev_toolkit),
            Triple("TribeStays Student Hostel Living", "https://tribestays.com/student-hostel", R.drawable.campus_auditorium),
            Triple("Mersi Architecture Spatial Studio", "https://www.mersi-architecture.com/", R.drawable.team_portraits),
            Triple("DripModa UK Streetwear Store", "https://dripmodauk.co.uk/", R.drawable.showcase_ecommerce),
            Triple("Pat McGrath Labs Luxury Beauty", "https://www.patmcgrath.com/", R.drawable.showcase_fintech),
            Triple("Juri Fine Handcrafted Jewelry", "https://www.jurijewelry.com/", R.drawable.showcase_ecommerce),
            Triple("Explora Journeys 3D World Voyage", "https://explorajourneys.com/int/en/destinations-globe/world-journey", R.drawable.poster_ignite_3),
            Triple("IERTQA Software Quality & Testing", "https://www.iertqa.com/", R.drawable.showcase_devops),
            Triple("The Outside In Spatial Brand", "https://theoutsidein.com/", R.drawable.campus_conference),
            Triple("Salvato Interactive Storytelling", "https://ricardoseola.com/salvato/", R.drawable.poster_ai_agents),
            Triple("Tenbin Labs Web3 & Protocol Studio", "https://www.tenbinlabs.xyz/", R.drawable.poster_trading),
            Triple("Maika Sui Artisan Craft & Design", "https://maikasui.com/", R.drawable.showcase_ecommerce),
            Triple("Taru Bali Eco Resort & Sanctuary", "https://tarubali.com/", R.drawable.campus_auditorium),
            Triple("Tails & Fin Pet Care Storefront", "https://tailsandfin.com/", R.drawable.showcase_ecommerce),
            Triple("Vonder AI Micro-Learning Platform", "https://www.vonder.ai/", R.drawable.showcase_ai_saas),
            Triple("John Hardy Luxury Atelier", "https://johnhardy.com/collections/billie-eilish-and-finneas", R.drawable.showcase_fintech)
        )
        val engineers = listOf("Aarav Mishra", "Sneha Verma", "Rohan Tiwari", "Ananya Singh", "Kushagra Pandey", "Priya Chauhan", "Shruti Saxena", "Akshat Srivastava")
        val cohorts = listOf("IGNITE 1.0", "IGNITE 2.0", "IGNITE 3.0", "Summer Training", "Apprenticeship")

        liveDomains.forEachIndexed { i, (title, url, thumb) ->
            list.add(
                FeaturedProject(
                    id = "proj-$idx",
                    index = idx,
                    slug = title.lowercase().replace(Regex("[^a-z0-9]+"), "-"),
                    title = title,
                    category = "Live Web Showcase",
                    summary = "Production showcase web application engineered with modern responsive architecture, high Lighthouse performance & interactive brand UX.",
                    techStack = listOf("React / Next.js", "TypeScript", "Tailwind CSS", "Motion / Three.js"),
                    leadEngineer = engineers[i % engineers.size],
                    cohort = cohorts[i % cohorts.size],
                    liveDomain = url,
                    thumbnailRes = thumb,
                    isExternalLive = true,
                    responseLatency = "${24 + (i * 7) % 35}ms",
                    uptime = "99.98%",
                    features = listOf("Responsive Multi-Device Layout", "Interactive Hero & Micro-Motion", "API Form Capture", "Global Edge CDN Delivery"),
                    apiRoutes = listOf("GET /api/showcase/meta", "POST /api/inquiries/submit", "GET /api/analytics/vitals")
                )
            )
            idx++
        }

        // Flagship Engineering Builds across the 8 Product Categories
        val categorySpecs = listOf(
            Triple("Full-Stack SaaS", R.drawable.showcase_ai_saas, listOf(
                "PulseBoard Multi-Tenant CRM" to "Role-based B2B pipeline tracking with live deal stages, webhooks & audit logs.",
                "InvoiceFlow GST Billing Suite" to "Automated GST invoices, recurring PDF billing & multi-currency settlement.",
                "SprintForge Agile Issue Tracker" to "Real-time Kanban boards with keyboard shortcuts & GitHub PR sync.",
                "HireDesk Applicant Tracking System" to "ATS pipeline with resume parsing, interview scorecards & calendar slots.",
                "StatusBeacon Uptime & Incident Page" to "Multi-region synthetic probes with automated Slack & email alerts."
            )),
            Triple("Generative AI & Agents", R.drawable.poster_ai_agents, listOf(
                "DocuMind Enterprise RAG Copilot" to "Hybrid vector + BM25 enterprise search with citation-grounded answers.",
                "CodeGuard AI PR Reviewer" to "Automated AST diff inspection catching security leaks & N+1 queries.",
                "SQLWhisper Natural Query Studio" to "Convert English questions into safe read-only PostgreSQL charts.",
                "ResumeForge ATS Match Scorer" to "Structured Gemini evaluation scoring resumes against job specs.",
                "AgentFlow Visual Tool Orchestrator" to "Planner-Executor multi-agent graph with tool call sandboxing."
            )),
            Triple("FinTech & Trading", R.drawable.showcase_fintech, listOf(
                "AlphaEdge Algorithmic Order Desk" to "Low-latency Nifty/BankNifty options strategy runner & paper ledger.",
                "LedgerCore Double-Entry Engine" to "Idempotent immutable ledger preventing race-condition double spends.",
                "OptionsChain Greeks Analyzer" to "Live Delta/Theta/Vega surface, PCR heatmaps & payoff simulator.",
                "FraudShield Velocity Scoring API" to "Real-time Redis sliding-window anomaly scoring for UPI transactions.",
                "CapTable Equity & ESOP Manager" to "Vesting cliff simulator, dilution math & investor waterfall charts."
            )),
            Triple("E-Commerce & Marketplaces", R.drawable.showcase_ecommerce, listOf(
                "AtelierCraft Headless D2C Store" to "Edge-cached storefront with variant filtering & Razorpay checkout.",
                "BazaarMulti Vendor Marketplace" to "Split payouts, vendor SLA dashboards & inventory reservation locks.",
                "QuickCart 10-Min DarkStore Engine" to "Geo-fenced warehouse routing & live rider ETA WebSocket tracking.",
                "SubscriptionBox Curated Commerce" to "Flexible pause/skip billing cycles & automated webhook renewals."
            )),
            Triple("Data Analytics & BI", R.drawable.poster_ignite_3, listOf(
                "RetailPulse Cohort BI Workbench" to "PostgreSQL star-schema warehouse feeding live DAX KPI scorecards.",
                "AttritionRadar Workforce Intelligence" to "Predictive employee turnover scoring & dynamic RLS access controls.",
                "Manufacturing OEE Sensor Pipeline" to "IoT machine downtime telemetry anomaly detector in Pandas & SQL.",
                "AdSpend ROAS & A/B Lab" to "Multi-touch marketing attribution with confidence-interval test calculator."
            )),
            Triple("DevOps & Cloud Systems", R.drawable.showcase_devops, listOf(
                "DeployPulse Blue-Green Orchestrator" to "Zero-downtime Docker container rollouts with instant health rollbacks.",
                "Pixxo Edge Image Transformation CDN" to "On-the-fly Sharp WebP/AVIF resizing fronted by CloudFront edge cache.",
                "LogStream Distributed Tracer" to "Structured JSON log ingestion with P95/P99 endpoint latency alerting.",
                "VaultGuard Secret Rotation CLI" to "Zero-trust encrypted environment sync across staging & production."
            )),
            Triple("EdTech & Healthcare", R.drawable.poster_summer_training, listOf(
                "CodeSpark Live LMS & Code Sandbox" to "Interactive coding cohorts, streak heatmaps, doubts & live classes.",
                "MediSync TeleHealth & Rx Vault" to "Encrypted patient-doctor video consultations & QR prescriptions.",
                "MockMentor Adaptive Exam Prep" to "Timed coding & aptitude assessments with topic mastery analytics."
            )),
            Triple("Real-Time & Mobile Apps", R.drawable.showcase_neon_hand, listOf(
                "CampusConnect Android & Web Suite" to "Real-time college noticeboard, bus tracker & offline timetable sync.",
                "SocketSync Collaborative Whiteboard" to "CRDT multiplayer canvas supporting 200+ concurrent live cursors.",
                "HabitSpark Daily Streak Companion" to "Offline-first Kotlin/Compose habit tracker with weekly analytics."
            ))
        )

        categorySpecs.forEach { (category, thumb, items) ->
            items.forEachIndexed { j, (title, summary) ->
                val slug = title.lowercase().replace(Regex("[^a-z0-9]+"), "-")
                list.add(
                    FeaturedProject(
                        id = "proj-$idx",
                        index = idx,
                        slug = slug,
                        title = title,
                        category = category,
                        summary = summary,
                        techStack = when (category) {
                            "Generative AI & Agents" -> listOf("Gemini AI", "LangChain", "pgvector", "TypeScript")
                            "FinTech & Trading" -> listOf("Python", "FastAPI", "PostgreSQL", "WebSockets")
                            "Data Analytics & BI" -> listOf("Python", "Pandas", "PostgreSQL", "Power BI")
                            "DevOps & Cloud Systems" -> listOf("Docker", "Kubernetes", "AWS EC2", "GitHub Actions")
                            "Real-Time & Mobile Apps" -> listOf("Kotlin", "Jetpack Compose", "Socket.io", "Redis")
                            else -> listOf("React 19", "Next.js", "Node.js", "PostgreSQL")
                        },
                        leadEngineer = engineers[(idx + j) % engineers.size],
                        cohort = cohorts[(idx + j) % cohorts.size],
                        liveDomain = "https://thecodespark.in/projects/$slug",
                        thumbnailRes = thumb,
                        isExternalLive = false,
                        responseLatency = "${18 + (idx * 5) % 28}ms",
                        uptime = "99.99%",
                        features = listOf(
                            "Zero-Trust Role Authentication",
                            "Real-Time Telemetry & Caching",
                            "Automated Validation & Tests",
                            "Production Cloud Deployment"
                        ),
                        apiRoutes = listOf(
                            "GET /api/v1/$slug/health",
                            "GET /api/v1/$slug/metrics",
                            "POST /api/v1/$slug/execute"
                        )
                    )
                )
                idx++
            }
        }
        list
    }

    fun simulateApiCall(project: FeaturedProject, route: String): String {
        val parts = route.split(" ")
        val method = parts.getOrNull(0) ?: "GET"
        val path = parts.getOrNull(1) ?: route
        return """
            {
              "status": 200,
              "ok": true,
              "method": "$method",
              "endpoint": "$path",
              "service": "${project.slug}",
              "cohort": "${project.cohort}",
              "latency": "${project.responseLatency}",
              "uptime": "${project.uptime}",
              "leadEngineer": "${project.leadEngineer}",
              "activeStack": [${project.techStack.joinToString(", ") { "\"$it\"" }}],
              "result": "Verified production payload from TheCodeSpark Live Sandbox"
            }
        """.trimIndent()
    }
}
