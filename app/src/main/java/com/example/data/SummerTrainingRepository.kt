package com.example.data

object SummerTrainingRepository {
    val tracks: List<SummerTrack> = listOf(
        SummerTrack(
            id = "mern-ai",
            shortName = "MERN + GenAI",
            title = "Full Stack Web Engineering (MERN) + Generative AI",
            badge = "MOST POPULAR TRACK",
            idealFor = "B.Tech (CS/IT), BCA, MCA & Diploma students aiming for full-stack software roles",
            stack = listOf("HTML5 & Tailwind CSS", "JavaScript ES6+ & TypeScript", "React 19 + Hooks", "Node.js & Express", "MongoDB + PostgreSQL", "Gemini AI SDK & REST APIs", "Git, GitHub & Cloud Deploy"),
            minorProjects = listOf(
                "Minor Project 1: AI Resume & Portfolio Builder with live PDF export",
                "Minor Project 2: Real-Time Expense & Task Analytics Dashboard with JWT Auth"
            ),
            majorProject = SummerMajorProject(
                name = "Multi-Tenant SaaS & AI Productivity Suite (Live Hosted)",
                desc = "Production-deployed full-stack application with role-based access, database schemas, Gemini AI workflows, and cloud hosting.",
                deliverables = listOf(
                    "Live custom-hosted URL (1-Year Free Hosting)",
                    "Complete GitHub repository with clean commit history",
                    "Hardbound AKTU/BTEUP Project Report + ER/DFD Diagrams"
                )
            ),
            dayPlan = listOf(
                SummerDayPhase("Days 01 – 10", "Web Core, Git & Responsive UI", "Semantic HTML5, Tailwind CSS layouts, JS DOM, async/await & GitHub workflows."),
                SummerDayPhase("Days 11 – 22", "React Architecture & State", "Component composition, React hooks, routing, protected views & Minor Project 1."),
                SummerDayPhase("Days 23 – 34", "Node.js, Databases & GenAI", "Express REST APIs, MongoDB/SQL schemas, JWT auth, Gemini AI streaming & Minor Project 2."),
                SummerDayPhase("Days 35 – 45", "Major Live Project, Hosting & Viva", "Capstone deployment, 1-year live URL setup, hardbound project file & mock viva.")
            )
        ),
        SummerTrack(
            id = "python-django-ai",
            shortName = "Python + AI/ML",
            title = "Python Full Stack (Django / FastAPI) & Applied AI/ML",
            badge = "AI & BACKEND TRACK",
            idealFor = "B.Tech (AI/ML, DS, CS/IT), BCA, MCA & B.Sc CS learners targeting Python & AI roles",
            stack = listOf("Python 3.12 & OOP", "Django MVT & FastAPI", "PostgreSQL & SQLite", "NumPy, Pandas & Scikit-Learn", "RAG & Gemini LLM Pipelines", "REST APIs & Auth", "Cloud Deployment"),
            minorProjects = listOf(
                "Minor Project 1: Automated Student & Attendance Portal with Django ORM",
                "Minor Project 2: Smart Document Q&A & Predictive ML Analytics App"
            ),
            majorProject = SummerMajorProject(
                name = "AI-Powered Smart Campus / Healthcare Portal (Live Hosted)",
                desc = "Full Python backend + Django/React interface integrated with predictive ML scoring and AI document insights hosted live.",
                deliverables = listOf(
                    "Live production API & web dashboard URL",
                    "Trained ML notebook + FastAPI/Django backend repo",
                    "University-format Project Report, Synopsis & Viva PPT"
                )
            ),
            dayPlan = listOf(
                SummerDayPhase("Days 01 – 10", "Python Core, OOP & Git", "Python data structures, OOP modules, virtual envs & GitHub workflows."),
                SummerDayPhase("Days 11 – 22", "Django MVT & Database Design", "Models, ORM queries, authentication, admin customization & Minor Project 1."),
                SummerDayPhase("Days 23 – 34", "Data Science & Applied AI", "Pandas EDA, Scikit-Learn classification, Gemini AI integration & Minor Project 2."),
                SummerDayPhase("Days 35 – 45", "Major Deployment, Report & Viva", "Cloud deployment, hardbound college project file prep & interview drills.")
            )
        ),
        SummerTrack(
            id = "java-springboot",
            shortName = "Java + Spring Boot",
            title = "Java Full Stack (Spring Boot 3) & Placement DSA",
            badge = "ENTERPRISE & MNC TRACK",
            idealFor = "B.Tech & MCA students preparing for TCS, Infosys, Wipro, Accenture & product interviews",
            stack = listOf("Core & Advanced Java", "Collections & DSA Drills", "Spring Boot 3 & Security", "Spring Data JPA & Hibernate", "MySQL / PostgreSQL", "React / Thymeleaf Frontend", "Postman & Cloud Deploy"),
            minorProjects = listOf(
                "Minor Project 1: Role-Based Library & Inventory REST API Engine",
                "Minor Project 2: Banking Ledger & Audit Portal with Spring Security"
            ),
            majorProject = SummerMajorProject(
                name = "Enterprise E-Commerce & Order Microservice Platform",
                desc = "Scalable Java Spring Boot backend with JPA relational mapping, JWT security, invoice export & live storefront.",
                deliverables = listOf(
                    "Deployed Spring Boot backend + MySQL database",
                    "100+ curated Java DSA interview problems solved",
                    "Complete Software Engineering Project File & Diagrams"
                )
            ),
            dayPlan = listOf(
                SummerDayPhase("Days 01 – 10", "Java OOP & Collections Core", "Memory model, OOP pillars, Streams, Collections & DSA foundations."),
                SummerDayPhase("Days 11 – 22", "Spring Boot, JPA & MySQL", "Dependency injection, REST controllers, Hibernate mapping & Minor Project 1."),
                SummerDayPhase("Days 23 – 34", "Spring Security & DSA Sprints", "JWT auth, Arrays/Strings/Trees interview patterns & Minor Project 2."),
                SummerDayPhase("Days 35 – 45", "Capstone Hosting, Report & Mock HR", "Live hosting, Swagger API docs, hardbound report & MNC mocks.")
            )
        ),
        SummerTrack(
            id = "flutter-mobile",
            shortName = "Flutter Apps",
            title = "Cross-Platform Mobile App Development (Flutter & Firebase)",
            badge = "MOBILE APP TRACK",
            idealFor = "Diploma, BCA & B.Tech students building real Android/iOS apps with live APK & backend sync",
            stack = listOf("Dart Programming & OOP", "Flutter Responsive UI", "Provider / Riverpod State", "REST API Integration", "Firebase Auth & Firestore", "Push Notifications & Maps", "Release APK & Hosting"),
            minorProjects = listOf(
                "Minor Project 1: Smart Habit & Study Planner App with Local Storage",
                "Minor Project 2: Live News & Campus Noticeboard App using REST APIs"
            ),
            majorProject = SummerMajorProject(
                name = "On-Demand Service & Booking Mobile App (Android APK + Admin Web)",
                desc = "End-to-end mobile application with real-time booking, Firebase Auth, cloud sync & signed APK.",
                deliverables = listOf(
                    "Signed installable Android APK + Web Admin Panel",
                    "Complete Flutter GitHub repository",
                    "University-ready App Architecture Report & Viva Deck"
                )
            ),
            dayPlan = listOf(
                SummerDayPhase("Days 01 – 10", "Dart Core & Widget Architecture", "Dart null safety, async futures, responsive layouts & navigation."),
                SummerDayPhase("Days 11 – 22", "State Management & APIs", "Clean state management, JSON parsing & Minor Projects 1 & 2."),
                SummerDayPhase("Days 23 – 34", "Firebase, Auth & Real-Time Sync", "Authentication, Firestore collections & real-time notifications."),
                SummerDayPhase("Days 35 – 45", "Release APK, Report & Viva", "Signed APK generation, demo clip, project binding & viva defense.")
            )
        ),
        SummerTrack(
            id = "data-analytics",
            shortName = "Data & Power BI",
            title = "Data Analytics, SQL, Python & Power BI Dashboards",
            badge = "ANALYTICS TRACK",
            idealFor = "B.Tech (CS/IT/DS), BCA, MCA & B.Sc students aiming for Data Analyst & BI roles",
            stack = listOf("Advanced Excel & Power Query", "PostgreSQL & Window CTEs", "Python, Pandas & Matplotlib", "Power BI Desktop & DAX", "Row-Level Security (RLS)", "Statistical KPI Modeling", "Interactive BI Reports"),
            minorProjects = listOf(
                "Minor Project 1: E-Commerce Sales & Cohort Retention SQL Audit",
                "Minor Project 2: Automated HR Attrition & Hiring Funnel Workbook"
            ),
            majorProject = SummerMajorProject(
                name = "Executive Multi-Region Retail & Supply Chain BI Suite",
                desc = "Multi-table PostgreSQL warehouse connected to interactive Power BI dashboards with DAX forecasting.",
                deliverables = listOf(
                    "Published interactive Power BI report link + SQL scripts",
                    "Python EDA notebooks on GitHub",
                    "Formal Analytics Project Report & Case Study Deck"
                )
            ),
            dayPlan = listOf(
                SummerDayPhase("Days 01 – 10", "Excel Mastery & SQL Core", "Power Query, XLOOKUP, PostgreSQL joins & aggregations."),
                SummerDayPhase("Days 11 – 22", "Window CTEs & Python EDA", "Ranking functions, Pandas DataFrames, charts & Minor Project 1."),
                SummerDayPhase("Days 23 – 34", "Power BI, Star Schema & DAX", "Data modeling, CALCULATE/time-intelligence DAX & Minor Project 2."),
                SummerDayPhase("Days 35 – 45", "Major BI Capstone, Report & Viva", "Executive dashboard publishing, college report & analyst mock interviews.")
            )
        )
    )

    val roadmapPhases: List<DayRoadmapPhase> = listOf(
        DayRoadmapPhase("Days 01 – 08", "PHASE 01", "Engineering Foundation, Logic & Git Workflow",
            "Setup developer machine, core programming logic & daily GitHub commits.",
            listOf("VS Code & Git workflow setup", "Core syntax & logic drills", "First responsive UI deployed live")),
        DayRoadmapPhase("Days 09 – 20", "PHASE 02", "Core Track Deep-Dive & Database Modeling",
            "Specialize in MERN+AI, Python/Django, Java Spring Boot, Flutter or Data Analytics.",
            listOf("Framework & component architecture", "Relational / NoSQL schema design", "Auth & protected routes")),
        DayRoadmapPhase("Days 21 – 32", "PHASE 03", "2 Minor Live Projects + Generative AI APIs",
            "Build two minor projects with Gemini AI integration reviewed by mentors.",
            listOf("2 live minor projects on GitHub", "AI feature & prompt integration", "1-on-1 mentor code review")),
        DayRoadmapPhase("Days 33 – 40", "PHASE 04", "Major Industrial Capstone & 1-Year Free Hosting",
            "Architect, test, and launch your college-approved Major Live Project on cloud servers.",
            listOf("1 production Major Live Project", "1-Year Free Live Hosting URL", "SSL & mobile responsiveness QA")),
        DayRoadmapPhase("Days 41 – 45", "PHASE 05", "Hardbound College Report, Viva Defense & Placements",
            "Receive university-format Hardbound Report, Synopsis, Dual QR Certificates & mock viva.",
            listOf("Hardbound Project Report + Synopsis", "Dual QR-Verified Certificates", "Mock Viva + Placement Prep"))
    )

    val eligibilityMatrix: List<EligibilityItem> = listOf(
        EligibilityItem("B.Tech / B.E.", "CS, IT, AI & ML, Data Science, IoT, Cybersecurity & ECE", "2nd, 3rd & Final Year (4th/6th/8th Sem)", "AKTU, MMMUT, HBTU & All Universities NOC Compliant"),
        EligibilityItem("Diploma / Polytechnic", "Computer Science (CS), IT & Electronics", "2nd & Final Year Summer Training", "BTEUP 45-Day Mandatory Industrial Training Format"),
        EligibilityItem("BCA & MCA", "Computer Applications & Software Systems", "All Semesters + Minor/Major Project", "Lucknow University, IGNOU & Private Universities Approved"),
        EligibilityItem("B.Sc (IT / CS) & Freshers", "IT, Computer Science & Aspiring Developers", "Undergraduates & Recent Graduates", "100% Practical Track + Verified Experience Credential")
    )

    val deliverablesKit: List<DeliverableKitItem> = listOf(
        DeliverableKitItem("CREDENTIAL 01", "Dual QR-Verified Certificates", "Official 45-Day Industrial Summer Training Certificate + Live Project Completion Certificate with unique QR verification IDs."),
        DeliverableKitItem("DOCUMENTATION 02", "Hardbound Project Report + Synopsis", "University-format Report (ER Diagrams, DFDs, Use-Case, Testing Screenshots & Code) + Synopsis + Viva PPT."),
        DeliverableKitItem("DEPLOYMENT 03", "1-Year Free Cloud Project Hosting", "Live hosted URLs for your Major & Minor projects for 1 full year — demo real apps instead of localhost."),
        DeliverableKitItem("PORTFOLIO 04", "GitHub Portfolio & ATS Resume Upgrade", "Pinned GitHub repositories, LinkedIn headline optimization & ATS-reviewed engineering resume."),
        DeliverableKitItem("LEARNING PORTAL 05", "1-Year LMS + 24/7 Discord Doubt Desk", "HD lecture recordings, starter code, interview sheets & 24/7 mentor help even after 45 days."),
        DeliverableKitItem("CAREER FAST-TRACK 06", "Apprenticeship Interviews & Merit Awards", "Top performers qualify directly for Paid Apprenticeship interviews, merit scholarships & welcome goodies.")
    )

    val trainingModes: List<TrainingModeItem> = listOf(
        TrainingModeItem(
            id = "offline",
            badge = "OFFLINE IN-CAMPUS • LUCKNOW",
            title = "TheCodeSpark Tech Campus (Indrapuri / Gomti Nagar, Lucknow)",
            subtitle = "Daily face-to-face coding labs with founder mentorship and collaborative sprints.",
            points = listOf(
                "Air-conditioned smart coding labs with dual-screen guidance",
                "Small 1:15 mentor-to-student lab ratio (never crowded halls)",
                "Verified PG / Hostel assistance near campus for outstation students",
                "Official college training confirmation / NOC letter issued immediately"
            )
        ),
        TrainingModeItem(
            id = "online",
            badge = "LIVE HYBRID • PAN-INDIA ONLINE",
            title = "Live Interactive Online Cohort (Zoom + Discord Lab)",
            subtitle = "Join from anywhere in India with live screen-share debugging & full HD recordings.",
            points = listOf(
                "Live daily coding sessions — zero pre-recorded filler",
                "Instant screen-share doubt resolution on Discord",
                "1-Year HD cloud recording access during college exams",
                "Digital + Courier-ready Project Report PDF & Dual QR Certificates"
            )
        )
    )

    val batchTimings: List<BatchTimingItem> = listOf(
        BatchTimingItem("Morning Lab", "08:30 AM – 11:00 AM", "Offline & Live Online"),
        BatchTimingItem("Mid-Day Lab", "11:30 AM – 02:00 PM", "Offline Campus (Lucknow)"),
        BatchTimingItem("Afternoon Lab", "02:30 PM – 05:00 PM", "Offline & Live Online"),
        BatchTimingItem("Evening Cohort", "06:30 PM – 09:00 PM", "Live Online Interactive")
    )

    val summerFaqs: List<CategorizedFaq> = listOf(
        CategorizedFaq("Eligibility & NOC", "Will TheCodeSpark provide a Training Letter / NOC for my college before joining?",
            "Yes! Immediately after registration, you receive an official signed Confirmation & Joining Letter on TheCodeSpark Technologies Private Limited letterhead accepted by AKTU, BTEUP & Lucknow University."),
        CategorizedFaq("Eligibility & NOC", "I have zero coding confidence. Can I still join the 45-Day Summer Training?",
            "Absolutely. Days 1 to 8 cover fundamentals and clean Git workflows before entering your track specialization."),
        CategorizedFaq("Tracks & Projects", "How is TheCodeSpark 45-Day Summer Training better than other Lucknow institutes?",
            "Instead of crowded 150-seat halls, you code daily in a 1:15 mentor ratio, integrate Generative AI workflows, and deploy 2 Minor + 1 Major Live Project with 1-Year Free Hosting."),
        CategorizedFaq("Tracks & Projects", "Can I switch or choose among the 5 tech tracks?",
            "Yes! Pick between MERN + GenAI, Python + AI/ML, Java Spring Boot, Flutter Apps, or Data & Power BI during registration or Week 1 orientation."),
        CategorizedFaq("Report & Certificates", "Are Hardbound Report, Synopsis & Certificates included in ₹3,999?",
            "Yes. Both QR-Verified Certificates, Hardbound Project Report & Synopsis, 1-Year Hosting & 1-Year LMS access are included with zero hidden charges."),
        CategorizedFaq("Campus & Fees", "Do you assist with PG/Hostel in Lucknow or group discounts?",
            "Yes! We connect outstation trainees with safe verified PGs near campus, and groups of 3+ friends receive an extra Group Scholarship discount.")
    )
}
