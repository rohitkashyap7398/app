package com.example.data

object IgniteDetailsRepository {
    val ignite2Products: List<CourseProduct> = listOf(
        CourseProduct(
            id = "loveable-ai",
            name = "Loveable Ai",
            badge = "PRODUCT 1 • AUTONOMOUS AI BUILDER",
            tagline = "Multi-Agent AI Builder for Prompt-to-Code Generation & Iterative Refinement",
            description = "A Lovable-style AI builder where users describe what they want to build in a prompt, and Planner, Architect, Coder, and Critic agents collaborate to produce, validate, and refine full-stack code workspaces in real time.",
            techStack = listOf(
                "React 19 & Next.js 15",
                "LangChain & LCEL",
                "Zod Schema Validation",
                "Multi-Agent Swarm",
                "WebSockets Streaming",
                "Redis Cache",
                "Monaco Editor",
                "Docker Sandbox"
            ),
            architectureHighlights = listOf(
                ProductArchitectureHighlight("Multi-Agent Swarm", "Planner, Architect, Coder & Critic agents collaborating on one prompt."),
                ProductArchitectureHighlight("Streaming Progressive UI", "Tokens streamed in real time with live file tree and diff view."),
                ProductArchitectureHighlight("Prompt Version History", "Timestamped diff comparison between runs with instant rollback."),
                ProductArchitectureHighlight("Deterministic Validation", "Zod-enforced JSON contracts ensuring clean code output.")
            ),
            modules = listOf(
                ProductModule(1, "Account & Setup", listOf("Email/OAuth signup", "JWT session cookies", "Token revocation & reset flow")),
                ProductModule(2, "Project Workspace", listOf("Create AI workspace", "System metrics dashboard", "Recent projects & safe deletion")),
                ProductModule(3, "Prompt Input", listOf("Markdown/code prompt editor", "Prompt history & templates", "Sampling temperature overrides")),
                ProductModule(4, "AI Agent Collaboration", listOf("Role-based agents (Planner/Architect/Coder)", "Inspect separate reasoning", "Synthesized unified output")),
                ProductModule(5, "Generated Output & Refinement", listOf("Syntax-highlighted live file tree", "Conversational follow-up patches", "Download entire project as ZIP")),
                ProductModule(6, "Research & Guardrails", listOf("Prompt token optimization", "Local Ollama/HuggingFace benchmark", "Prompt injection sanitization"), note = "Independent engineering research extensions included in Cohort 2.0.")
            )
        ),
        CourseProduct(
            id = "pixxo-imagekit",
            name = "Pixxo (ImageKit)",
            badge = "PRODUCT 2 • PRODUCTION MEDIA INFRASTRUCTURE",
            tagline = "High-Performance Media Processing, Dynamic URL Transformations & CloudFront Edge CDN",
            description = "A production media processing and delivery platform capable of resizing, cropping, WebP/AVIF conversion, and video trimming through URL parameters (/tr:w-500,h-300,f-webp/) targeting sub-500ms edge latency via Amazon CloudFront & AWS S3.",
            techStack = listOf(
                "Node.js & Express.js",
                "Sharp Engine",
                "Amazon CloudFront CDN",
                "AWS S3 Storage",
                "Redis Caching & TTL",
                "Docker Containers",
                "FFmpeg Video Pipeline",
                "MongoDB Asset Catalog"
            ),
            architectureHighlights = listOf(
                ProductArchitectureHighlight("Dynamic URL Transformations", "Transform images on-the-fly via URL query and path parameters."),
                ProductArchitectureHighlight("Sub-500ms Edge SLA", "Cached across 400+ Amazon CloudFront edge locations globally."),
                ProductArchitectureHighlight("Intelligent Compression", "Automatic WebP/AVIF conversion saving up to 70% bandwidth."),
                ProductArchitectureHighlight("Production DAM Layer", "Folder hierarchies, signed temporary URLs & RBAC sharing.")
            ),
            modules = listOf(
                ProductModule(1, "Organization & Auth", listOf("Organization API key provisioning", "JWT & HMAC URL signatures", "Billing & bandwidth quota telemetry")),
                ProductModule(2, "Multipart Media Upload", listOf("Chunked image & video uploads", "Background queue processing", "Asset metadata indexing")),
                ProductModule(3, "Sharp Transformation Engine", listOf("Dynamic resize, crop & smart focal point", "Auto WebP/AVIF format negotiation", "Watermarks & blur placeholders")),
                ProductModule(4, "FFmpeg Video Processing", listOf("HLS adaptive streaming segments", "Thumbnail keyframe extraction", "Hardware-accelerated transcoding")),
                ProductModule(5, "Edge CDN & Caching", listOf("CloudFront cache invalidation webhooks", "Redis origin shielding", "Sub-500ms latency monitoring"))
            )
        )
    )

    val dsaJavaCohort: DsaJavaCohort = DsaJavaCohort(
        title = "Data Structures & Algorithms in Java | Cohort 3.0",
        subtitle = "Complete Coding Journey – From Basics to Placement Level Mastery (30 Modules)",
        overviewHighlights = listOf(
            "350+ video solutions covering critical product-company placement problems",
            "25+ reusable coding patterns for unseen interview problems",
            "Advanced DSA: Graphs, Dynamic Programming, Trees, Tries, Heaps & Sliding Window",
            "300 Concept MCQs + 100+ weekly programming assignments",
            "24/7 Mentor Doubt Desk on Discord + Weekly Online Contests"
        ),
        bonusSheets = listOf(
            "Company-focused sheets: Google, Amazon, Microsoft & Walmart",
            "Service-based & product-based Top 100 repeated interview problems"
        ),
        topics = listOf(
            DsaTopicModule(1, "Basics of Programming & Control Flow", "MODULES 1–3", listOf("Data types, Scanner/Print, Operators, Loops & Pattern Printing"),
                listOf(
                    DsaProblem(1, "Swap two numbers (with & without 3rd variable)", "Easy", "Swap Pattern"),
                    DsaProblem(2, "Electricity bill & slab-based discount engine", "Medium", "Conditional Slabs"),
                    DsaProblem(3, "Strong & Automorphic number verification", "Medium", "Digit Extraction"),
                    DsaProblem(4, "Mirrored triangle, V & X nested patterns", "Medium", "Nested Loops")
                )),
            DsaTopicModule(2, "Arrays, Searching, Sorting & 2D Matrices", "MODULES 4–8", listOf("1D/2D Arrays, Two-Pointer, Prefix Sum, Bubble/Insertion/Selection, Binary Search"),
                listOf(
                    DsaProblem(5, "Left rotation by K & negative partitioning", "Medium", "Two-Pointer"),
                    DsaProblem(6, "Count subarrays with given target sum", "Medium", "Prefix Sum"),
                    DsaProblem(7, "Rotate Image 90° & Set Matrix Zeroes", "Medium", "In-Place Matrix"),
                    DsaProblem(8, "Search in a 2D Sorted Matrix", "Medium", "Binary Search")
                )),
            DsaTopicModule(3, "OOP, Strings & Java Collections", "MODULES 9–13", listOf("Big-O complexity, Encapsulation, StringBuilder, HashMap, HashSet, TreeMap"),
                listOf(
                    DsaProblem(9, "Anagram verification & word frequency sorting", "Medium", "Hashing + Sorting"),
                    DsaProblem(10, "Capitalize first & last character of every word", "Medium", "String Manipulation"),
                    DsaProblem(11, "First letter to appear twice & Pangram check", "Easy", "HashSet"),
                    DsaProblem(12, "Sort the People & Most Frequent Even Element", "Medium", "HashMap + Frequency")
                )),
            DsaTopicModule(4, "Linked Lists, Stacks, Queues & Sliding Window", "MODULES 14–19", listOf("Fast-Slow pointers, Monotonic Stack, Circular Queue, Variable Sliding Window"),
                listOf(
                    DsaProblem(13, "Detect & remove cycle in Linked List", "Medium", "Floyd Tortoise-Hare"),
                    DsaProblem(14, "LRU Cache with Doubly Linked List & HashMap", "Hard", "Cache Architecture"),
                    DsaProblem(15, "Next Greater Element & Largest Rectangle in Histogram", "Hard", "Monotonic Stack"),
                    DsaProblem(16, "Longest Substring Without Repeating Characters", "Medium", "Sliding Window")
                )),
            DsaTopicModule(5, "Recursion, Backtracking, Trees & Heaps", "MODULES 20–25", listOf("N-Queens, Sudoku Solver, BST, LCA, Vertical View, Top-K Heap"),
                listOf(
                    DsaProblem(17, "N-Queens & Sudoku Backtracking Solver", "Hard", "Backtracking"),
                    DsaProblem(18, "Lowest Common Ancestor & Diameter of Binary Tree", "Medium", "DFS Tree"),
                    DsaProblem(19, "Validate BST & Kth Smallest Element", "Medium", "Inorder Traversal"),
                    DsaProblem(20, "Merge K Sorted Lists & Median from Data Stream", "Hard", "Dual Heap")
                )),
            DsaTopicModule(6, "Tries, Graphs & Dynamic Programming", "MODULES 26–30", listOf("Trie Prefix Search, Topological Sort, Dijkstra, DSU, Knapsack, LCS & LIS"),
                listOf(
                    DsaProblem(21, "Implement Trie (Prefix Tree) & Word Dictionary", "Medium", "Trie"),
                    DsaProblem(22, "Course Schedule (Topological Sort / Kahn's BFS)", "Medium", "Directed Acyclic Graph"),
                    DsaProblem(23, "Dijkstra Shortest Path & Disjoint Set Union MST", "Hard", "Greedy Graph"),
                    DsaProblem(24, "0/1 Knapsack, Coin Change & Edit Distance", "Hard", "Dynamic Programming")
                ))
        )
    )

    val ignite3Capstones: List<DataAnalyticsCapstone> = listOf(
        DataAnalyticsCapstone(
            "capstone-retail",
            "Retail & E-commerce Revenue & Cohort Intelligence",
            "E-Commerce / Retail",
            "Sales, profitability matrix, customer retention cohorts & multi-page Power BI executive dashboard.",
            listOf("Python", "Pandas", "SQL", "Power BI", "DAX"),
            listOf("CLV & Cohort Retention Matrix", "Basket Profitability Breakdown", "Multi-Page Interactive Power BI Report")
        ),
        DataAnalyticsCapstone(
            "capstone-hr",
            "Enterprise Workforce & HR Attrition Analytics",
            "Human Resources / Operations",
            "Hiring funnel conversion, attrition risk scoring & Dynamic Row-Level Security (RLS) Power BI reporting.",
            listOf("Excel", "Power BI", "DAX", "Scikit-Learn"),
            listOf("Department Turnover Benchmark", "Attrition Risk Model", "Dynamic RLS Secured BI Report")
        ),
        DataAnalyticsCapstone(
            "capstone-finance",
            "Financial KPI, Variance & Forecasting",
            "Finance & Accounting",
            "Budget vs actual variance tracking, star-schema model & ARIMA / Holt-Winters revenue forecast.",
            listOf("Advanced Excel", "Power Query", "Time Intelligence DAX", "statsmodels"),
            listOf("Star-Schema Financial Model", "TOTALYTD & YoY Growth DAX", "Revenue Forecast Briefing")
        ),
        DataAnalyticsCapstone(
            "capstone-marketing",
            "Marketing Campaign ROI, CAC & A/B Testing",
            "Marketing & Growth",
            "Channel attribution, funnel conversion, ROAS tracking & Z/T-Test statistical A/B experiments.",
            listOf("Python", "SciPy Hypothesis Tests", "Seaborn", "SQL Windows"),
            listOf("Channel Funnel Audit", "p-Value & Confidence Interval Report", "Executive A/B Test Memo")
        ),
        DataAnalyticsCapstone(
            "capstone-operations",
            "Engineering Operations, IoT Sensors & Defects",
            "Manufacturing & Operations",
            "Production yield, OEE efficiency, sensor telemetry cleaning & downtime anomaly detection.",
            listOf("NumPy", "Pandas", "Matplotlib", "SQL", "Power BI"),
            listOf("Sensor Log Anomaly Cleaner", "OEE Tracking Dashboard", "Downtime Root-Cause Report")
        ),
        DataAnalyticsCapstone(
            "capstone-pipeline",
            "End-to-End Automated ETL Analytics Pipeline",
            "Data Engineering",
            "Automated REST API ingestion in Python, validation, PostgreSQL warehouse views & Power BI scheduled refresh.",
            listOf("Python Requests", "PostgreSQL", "SQL Views", "Power BI Refresh"),
            listOf("Automated API ETL Script", "Normalized Analytical Warehouse", "Data Lineage & Audit Logging")
        )
    )

    val ignite3Modules: List<ModuleItem> = listOf(
        ModuleItem(0, "PHASE 0", "Welcome to Data Analytics & Problem Framing", "Core workflow (Ask → Collect → Clean → Analyze → Visualize → Decide), KPI design & REST API sources.", listOf("Descriptive, Diagnostic, Predictive & Prescriptive", "KPIs vs Raw Metrics & REST APIs")),
        ModuleItem(1, "PHASE 1", "Python (Basics to Advanced & Analytics)", "Variables, data structures, comprehensions, OOP, dunder methods, file CRUD, regex & requests.", listOf("Lists, Tuples, Sets, Dicts & Comprehensions", "OOP, Exceptions, Requests & Jupyter Notebooks")),
        ModuleItem(2, "PHASE 2", "Maths That Matters (Statistics & Inference)", "Central tendency, IQR outliers, Z-scores, Bayes' theorem, Z/T/Chi-Square/ANOVA & A/B testing.", listOf("Normal Distribution, Z-Scores & Bayes", "p-Values, Hypothesis Testing & Confidence Intervals")),
        ModuleItem(3, "PHASE 3", "Data Analysis (NumPy & Pandas Wrangling)", "Vectorization, broadcasting, loc/iloc, cleaning nulls, GroupBy, joins, time series & memory tuning.", listOf("NumPy Broadcasting & Ufuncs", "Pandas GroupBy, Joins, Resampling & Melt")),
        ModuleItem(4, "PHASE 4", "Data Visualisation (Matplotlib & Seaborn)", "Figure/Axes API, histograms, KDE, box/violin plots, heatmaps & executive anti-slop storytelling.", listOf("Relational, Distribution & Heatmap Plots", "Context → Insight → Evidence → Recommendation")),
        ModuleItem(5, "PHASE 5", "SQL Mastery with PostgreSQL", "Relational joins, subqueries, Window Functions (ROW_NUMBER, RANK, LAG/LEAD), CTEs & query tuning.", listOf("Joins, Aggregations & Recursive CTEs", "Window Functions & Query Execution Plans")),
        ModuleItem(6, "PHASE 6", "Advanced Excel & Power Query Intelligence", "XLOOKUP, dynamic arrays, pivot dashboards, Power Query M transformations & macro workflows.", listOf("XLOOKUP & Dynamic Array Formulas", "Power Query Cleaning & Pivot Dashboards")),
        ModuleItem(7, "PHASE 7", "Power BI Prodigy (Star Schema & DAX)", "Dimensional modeling, CALCULATE, time-intelligence DAX, RLS security & Microsoft Fabric publishing.", listOf("Fact & Dimension Star Schema", "DAX Time Intelligence & Dynamic RLS")),
        ModuleItem(8, "PHASE 8", "Applied Machine Learning for Analysts", "Feature engineering, linear/logistic regression, random forests, clustering & scikit-learn pipelines.", listOf("Regression & Classification Models", "ROC-AUC, Precision-Recall & K-Means")),
        ModuleItem(9, "PHASE 9", "Data Engineering & Automated ETL Pipelines", "API extraction, Parquet storage, PostgreSQL schemas, data quality checks & scheduled refreshes.", listOf("ETL vs ELT & Parquet Optimization", "Automated Data Quality & Lineage Logs")),
        ModuleItem(10, "PHASE 10", "Generative AI Copilot for Data Analysts", "Natural language-to-SQL workflows, automated insight memos & LLM-assisted Python EDA.", listOf("AI-Assisted SQL & Anomaly Summaries", "Verification Against Hallucinations")),
        ModuleItem(11, "PHASE 11", "6 End-to-End Industry Capstones", "Build and defend Retail, HR, Finance, Marketing, Engineering Ops & ETL portfolio projects.", listOf("Real Multi-Table Business Datasets", "Executive Presentation & GitHub Docs")),
        ModuleItem(12, "PHASE 12", "Interview Prep, SQL Drills & Placement Cell", "Live SQL case studies, Power BI whiteboard modeling, ATS resume & mock analyst interviews.", listOf("Top 100 SQL & Business Case Drills", "Portfolio Review & Partner Referrals"))
    )
}
