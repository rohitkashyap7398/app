package com.example.data

import com.example.R

object WebsiteAndCareerRepository {
    val hiringPartners = listOf("AMAZON", "WALMART", "TCS", "RAZORPAY", "MICROSOFT", "NAGARRO", "INFOSYS", "WIPRO", "PAYTM", "CISCO")

    val testimonials: List<Testimonial> = listOf(
        Testimonial("1", "Mudit Prasad Dash", "Full Stack Developer", "TCS", 5.0,
            "TheCodeSpark Technologies Private Limited is an excellent institute for learning coding. The mentors explain every concept in a crystal clear way.", R.drawable.alumni_aarav),
        Testimonial("2", "Pradum", "MERN Stack Developer", "Rapidops", 4.9,
            "Amazing place to learn coding! Mentors are highly skilled and explain every concept with practical production code.", R.drawable.alumni_rohan),
        Testimonial("3", "Honey Atalkar", "Software Engineering Student", "Placed at Walmart", 4.8,
            "Best place to learn coding! Teachers explain every topic step-by-step with real 1-on-1 doubt support.", R.drawable.alumni_ananya),
        Testimonial("4", "Om Singhal", "Backend Developer", "Nagarro", 4.9,
            "Best place to learn offline & online. Built my entire backend and cloud portfolio right here.", R.drawable.alumni_rohan),
        Testimonial("5", "Akash Warade", "MERN Stack Student", "Placed at Wipro", 4.8,
            "Truly transformative 3-month training. Daily live code reviews made technical interviews feel effortless.", R.drawable.alumni_aarav),
        Testimonial("6", "Pragati Nayak", "Junior Web Developer", "Tech Mahindra", 4.7,
            "Supportive peer community and hands-on capstone sprints boosted my engineering confidence from zero.", R.drawable.alumni_kavya),
        Testimonial("7", "Mohd Siraj", "Python & Gen-AI Developer", "Cognizant", 5.0,
            "Industry-focused curriculum and direct founder mentorship. Best tech training campus in Lucknow.", R.drawable.alumni_aarav)
    )

    val faqs: List<FaqItem> = listOf(
        FaqItem("faq-1", "What are the prerequisites for joining a training program?",
            "No prior advanced programming knowledge is required for beginner cohorts. We start from ground-zero logic and build up to full-stack engineering and cloud deployment."),
        FaqItem("faq-2", "Do you provide placement assistance after course completion?",
            "Yes, 100% placement assistance including 1-on-1 resume reviews, GitHub portfolio audits, mock technical/HR interviews, aptitude training, and direct referrals across 50+ hiring partners."),
        FaqItem("faq-3", "What is the duration and timing of the training programs?",
            "Programs range from 45-Day Summer Training and 3–8 Month IGNITE Cohorts to our 100-Day Intensive Bootcamp, with convenient evening and weekend slots."),
        FaqItem("faq-4", "Are the training programs online or offline?",
            "Both! Attend in-person at our Indrapuri / Gomti Nagar Lucknow Tech Campus or join Live Interactive Online cohorts with 24/7 Discord doubt rooms."),
        FaqItem("faq-5", "Will I receive a certificate after completing the course?",
            "Yes! Graduates earn industry-recognized QR-Verified Certificates from TheCodeSpark Technologies Private Limited upon completing milestones and capstone defenses."),
        FaqItem("faq-6", "What is the fee structure and payment options?",
            "Transparent early-bird discounts (up to 50% off), promo codes (like SPARK10 for an instant 10% boost), UPI, and zero-cost installment options."),
        FaqItem("faq-7", "Do you provide hands-on project experience?",
            "Yes! Every student ships 4 to 6 production-ready capstone projects with automated validation, Git workflows, and live cloud hosting."),
        FaqItem("faq-8", "What is the batch size and mentor-to-student ratio?",
            "We cap cohorts at small focused batches maintaining a 1:10 to 1:15 mentor-to-student ratio for immediate live doubt support.")
    )

    val youtubeVideos: List<YoutubeVideo> = listOf(
        YoutubeVideo("yt-1", "How to Get Placed in Tech (No Luck, Just Engineering Skills)", "48.9K Views", "2.2K Likes", "24:18", "Career Roadmap", "https://www.youtube.com/@TheCodeSpark_73", R.drawable.poster_ignite_1),
        YoutubeVideo("yt-2", "Build a Modern SaaS Portfolio Website with React & Tailwind", "82.4K Views", "4.1K Likes", "1:42:00", "Project Tutorial", "https://www.youtube.com/@TheCodeSpark_73", R.drawable.showcase_ai_saas),
        YoutubeVideo("yt-3", "Complete Web Development Roadmap: Zero to Full Stack", "128K Views", "7.9K Likes", "45:10", "Roadmap", "https://www.youtube.com/@TheCodeSpark_73", R.drawable.poster_dev_toolkit),
        YoutubeVideo("yt-4", "Generative AI & LLM Agents with Gemini: Practical Deep Dive", "36.2K Views", "1.9K Likes", "52:40", "Gen AI", "https://www.youtube.com/@TheCodeSpark_73", R.drawable.poster_ai_agents)
    )

    val galleryItems: List<GalleryItem> = listOf(
        GalleryItem("gal-1", "Live Expert Learning Session", "Classes", "Interactive live coding walkthroughs with senior mentors", R.drawable.campus_auditorium),
        GalleryItem("gal-2", "Modern Computer Lab", "Infrastructure", "High-speed fiber lab workstations in Lucknow", R.drawable.campus_conference),
        GalleryItem("gal-3", "Students Collaborating", "Team Work", "48-hour hackathons and peer code reviews", R.drawable.team_portraits),
        GalleryItem("gal-4", "Certificate & Placement Honors", "Achievement", "Celebrating dual-verified milestones and job offers", R.drawable.poster_internship),
        GalleryItem("gal-5", "1-on-1 Mentorship Desk", "Mentoring", "Line-by-line debugging and mock technical panels", R.drawable.rohit_ceo_portrait)
    )

    val founderChatTabs: List<FounderTabContent> = listOf(
        FounderTabContent(
            id = "details", label = "The details", heading = "Get the details right.",
            paragraph = "Built on direct founder mentorship by Mr. Rohit Kashyap—production code, live system design, and interview roadmaps that actually convert offers.",
            messages = listOf(
                ChatMessagePreview("Aryan (Student)", false, "Rohit Sir, which cohort should I start with on Monday?"),
                ChatMessagePreview("Mr. Rohit Kashyap (CEO)", true, "Start with JS fundamentals and DSA logic first—every student ships to production before defense."),
                ChatMessagePreview("Pooja (Placed Alum)", false, "Make sure the PostgreSQL & Next.js dashboard is live!")
            )
        ),
        FounderTabContent(
            id = "ask", label = "Ask anything", heading = "Direct answers, zero fluff.",
            paragraph = "Over 60% of placed learners come from non-CS backgrounds—we teach from absolute scratch with daily 1-on-1 doubt desks.",
            messages = listOf(
                ChatMessagePreview("Rahul (Non-Tech)", false, "I have zero coding background. Can I crack a 10+ LPA role?"),
                ChatMessagePreview("Mr. Rohit Kashyap (CEO)", true, "Yes! Over 60% of our placed alumni started from zero. You build 5 real production SaaS apps."),
                ChatMessagePreview("Stephen (Mentor)", false, "Plus weekly AMA sessions to clear any blocker live.")
            )
        ),
        FounderTabContent(
            id = "missed", label = "Recordings", heading = "Never miss a single lecture.",
            paragraph = "College exams? Every masterclass and code walkthrough is recorded in HD with timestamps and GitHub starter repos.",
            messages = listOf(
                ChatMessagePreview("Ananya (Student)", false, "I had semester exams and missed the Docker session."),
                ChatMessagePreview("Mr. Rohit Kashyap (CEO)", true, "The HD recording and starter repo are already in your Code Studio portal! Tag me in your PR.")
            )
        ),
        FounderTabContent(
            id = "campus", label = "Lucknow Campus", heading = "Indrapuri / Gomti Nagar Lab.",
            paragraph = "Experience our offline tech hub 6 days a week with high-speed fiber workstations and mentors seated right beside you.",
            messages = listOf(
                ChatMessagePreview("Harsh (Lucknow)", false, "Are offline lab seats open for the upcoming batch?"),
                ChatMessagePreview("Mr. Rohit Kashyap (CEO)", true, "Yes Harsh! Visit our Indrapuri / Gomti Nagar hub tomorrow morning—workstation 14 is ready.")
            )
        )
    )

    val facultyMembers: List<FacultyMember> = listOf(
        FacultyMember("fac-rohit", "Mr. Rohit Kashyap", "Founder & Chief Mentor", "Leadership & System Architecture", "Founder & CEO • TheCodeSpark",
            "We do not train students for outdated exams—we forge production software engineers capable of shipping real products from day one.",
            R.drawable.rohit_ceo_portrait, listOf("Full Stack Architecture", "GenAI Systems", "System Design", "Career Strategy")),
        FacultyMember("fac-aadhya", "Aadhya", "Gen-AI & Vector Architectures Lead", "AI & Machine Learning", "AI Engineer • LLM Specialist",
            "AI won't replace software engineers, but engineers who build autonomous agents, RAG pipelines, and intelligent workflows will lead the next decade.",
            R.drawable.faculty_aadhya, listOf("LangChain", "Gemini API", "RAG Pipelines", "Vector DBs")),
        FacultyMember("fac-ishu", "Ishu Sharma", "Placement & Technical Strategy Lead", "Career & Placements", "500+ Placed Tech Engineers",
            "We simulate real interview pressure and live code defenses until answering complex architecture questions becomes second nature.",
            R.drawable.faculty_ishu_sharma, listOf("Mock Interviews", "Resume Audits", "System Design", "Tech Hiring")),
        FacultyMember("fac-nirved", "Nirved Kumar", "Tech Lead & Senior Full Stack Mentor", "Full Stack Engineering", "Ex-SDE • 6+ Yrs Exp",
            "Clean code, strict validation, and observable cloud deployments turn student projects into impressive engineering portfolios.",
            R.drawable.faculty_nirved_kumar, listOf("React / Next.js", "Node.js", "Docker & AWS", "DSA Java"))
    )

    val placedAlumni: List<AlumniPlacement> = listOf(
        AlumniPlacement("Aarav Verma", "AMAZON", "₹30 LPA", R.drawable.alumni_aarav),
        AlumniPlacement("Rohan Tiwari", "RAZORPAY", "₹21 LPA", R.drawable.alumni_rohan),
        AlumniPlacement("Kavya Nair", "CISCO", "₹19 LPA", R.drawable.alumni_kavya),
        AlumniPlacement("Ananya Gupta", "AIRTEL", "₹16 LPA", R.drawable.alumni_ananya)
    )

    val bootcampModules: List<BootcampModule> = listOf(
        BootcampModule("01", "Frontend Foundations", "MODULE 01", "Frontend Architecture, HTML5, Tailwind CSS & Modern JS", "06+ Projects", "Month 1",
            "Master responsive UI systems, semantic HTML5, Flexbox/Grid, async JS, DOM internals & Git workflows.",
            listOf("JS ES6+, Event Loop, Closures & Async/Await", "Tailwind Design Systems & Component Architecture", "REST APIs & Lighthouse Optimization"),
            "UI Engineering & Git Workflows", listOf("Pixel-accurate mobile-first UIs", "Clean Git branching & PR reviews", "WCAG AA Accessibility")),
        BootcampModule("02", "React & Next.js", "MODULE 02", "React 19, TypeScript & Full-Stack Next.js App Router", "07+ Projects", "Month 2",
            "Build type-safe SSR/SSG production frontends with Hooks, Zustand, Zod validation & SEO.",
            listOf("React 19 Components & Custom Hooks", "Strict TypeScript, Generics & Zod", "Next.js App Router & Server Actions"),
            "State Architecture & Testing", listOf("Optimistic UI state syncing", "Secure JWT cookie auth flows", "Bundle optimization")),
        BootcampModule("03", "Backend Engineering", "MODULE 03", "Node.js, Express, MongoDB & PostgreSQL", "08+ Projects", "Month 3",
            "Design scalable REST APIs, JWT/RBAC security flows, ACID transactions & database indexing.",
            listOf("Node.js Event Loop & Streams", "Express Middleware & Error Handlers", "JWT Auth, RBAC & Rate Limiting"),
            "Database Design & Aggregations", listOf("Mongoose & SQL Indexing/Aggregations", "ACID Transactions", "Staging DB Migrations")),
        BootcampModule("04", "DevOps & Cloud", "MODULE 04", "Docker Containers, AWS Infrastructure & CI/CD", "05+ Projects", "Month 4",
            "Containerize full-stack systems, configure NGINX proxies, automate GitHub Actions & deploy on AWS.",
            listOf("Linux Admin, SSH & NGINX Proxies", "Multi-stage Docker & Compose", "AWS EC2, S3, CloudFront & CI/CD"),
            "Observability & Zero-Downtime", listOf("Automated lint-test-deploy CI", "TLS SSL termination", "Structured logs & alerts")),
        BootcampModule("05", "Scaling & System Design", "MODULE 05", "High-Level System Design, Redis & Microservices", "06+ Projects", "Month 5",
            "Architect fault-tolerant backends with Redis caching, message queues, load balancing & HLD studies.",
            listOf("Redis Caching, Pub/Sub & Rate Limiters", "Kafka/BullMQ Job Queues", "DB Sharding, Replicas & CAP Theorem"),
            "Enterprise Case Studies & Interviews", listOf("URL Shortener, Chat & Payment HLD", "GenAI RAG Vector Architecture", "1-on-1 Mock Rounds Until Offer"))
    )

    val bootcampProjects: List<BootcampProject> = listOf(
        BootcampProject("AI Powered Business Dashboard", "PROJECT REPO 01", "Live Production Deployments", "CI/CD • Docker • AWS S3", "Defended in Final Jury Evaluation",
            "Real-world SaaS dashboard with RBAC authentication, revenue forecasting, role views & PDF report exports."),
        BootcampProject("Collaboration SaaS", "PROJECT REPO 02", "Real-Time Multi-User Engine", "WebSockets • Redis • Next.js 15", "Stress Tested 500+ Concurrent Sockets",
            "Shared team workspace with live cursors, conflict-free Kanban boards, audit logs & webhook alerts."),
        BootcampProject("Quick-Commerce Platform", "PROJECT REPO 03", "Distributed Order & Payment System", "Node.js • MongoDB ACID • Razorpay", "Zero-Downtime Inventory Engine",
            "Storefront and rider dispatch console with real-time stock locking, geo-routing & idempotent webhooks."),
        BootcampProject("AI-Powered Resume Reviewer", "PROJECT REPO 04", "Grounded Gemini RAG + AST Pipeline", "Gemini SDK • pgvector • TypeScript", "Live Streaming ATS Critique Engine",
            "Structured ATS scoring, GitHub repo checks, skill-gap extraction & personalized interview prep.")
    )

    val classroomCourses: List<ClassroomCourse> = listOf(
        ClassroomCourse(
            id = "ignite-1",
            title = "IGNITE 1.0 – Your Gateway to a Job-Ready Tech Career",
            enrolledDate = "Enrolled Sep 17, 2025",
            enrolledTimestamp = 20250917,
            badge = "FULL STACK + GENAI",
            progressPercent = 18.4f,
            modulesCompleted = 2,
            totalModules = 9,
            subModulesCompleted = 24,
            totalSubModules = 130,
            score = "86.4% / 100%",
            imageRes = R.drawable.poster_ignite_1,
            isLiveRecording = true,
            codeTitle = "React 19 Server Action · Validation & Persistence",
            codeSnippet = "async function submitDoubtAction(formData) {\n  const query = String(formData.get('query') ?? '').trim();\n  if (!query) return { ok: false, error: 'Prompt required' };\n  await db.doubts.create({ data: { query, cohort: 'IGNITE-1' } });\n  return { ok: true };\n}",
            starterFile = "IGNITE-1-Module-14-Starter.zip",
            slidesFile = "IGNITE-1-React-Server-Actions.pdf",
            modules = listOf(
                ClassroomModule("intro", "Onboarding & Environment Setup", listOf(
                    ClassroomLesson("Welcome & Onboarding to TheCodeSpark Technologies", "12m"),
                    ClassroomLesson("Setting up IDE, Terminal & Git Keys", "25m")
                )),
                ClassroomModule("core", "Full-Stack React 19 & TypeScript", listOf(
                    ClassroomLesson("Browser Critical Rendering Path", "52m"),
                    ClassroomLesson("React 19 Compiler, Server Actions & Type-Safe Forms", "1h 15m"),
                    ClassroomLesson("Distributed State Patterns with Zustand", "58m")
                )),
                ClassroomModule("backend", "Node.js Microservices & PostgreSQL", listOf(
                    ClassroomLesson("REST API Design, Rate Limiting & JWT Auth", "1h 05m"),
                    ClassroomLesson("PostgreSQL Indexing & Query Optimization", "1h 20m")
                )),
                ClassroomModule("genai", "GenAI Pipelines & Production Deployment", listOf(
                    ClassroomLesson("Streaming LLM Responses with Structured Outputs", "1h 10m"),
                    ClassroomLesson("Dockerized Cloud Run CI/CD Pipeline", "48m")
                ))
            )
        ),
        ClassroomCourse(
            id = "summer-training",
            title = "45-Day Summer Industrial Training – 5 Tech Tracks, GenAI & Live Projects",
            enrolledDate = "Enrolled May 15, 2026 • Active Batch",
            enrolledTimestamp = 20260515,
            badge = "45 DAYS SUMMER TRAINING",
            progressPercent = 42.8f,
            modulesCompleted = 3,
            totalModules = 7,
            subModulesCompleted = 18,
            totalSubModules = 42,
            score = "88.5% / 100%",
            imageRes = R.drawable.poster_summer_training,
            isLiveRecording = true,
            codeTitle = "GenAI Streaming Endpoint · Express + TypeScript",
            codeSnippet = "app.post('/api/project-mentor', async (req, res) => {\n  const { track, prompt } = req.body;\n  if (!prompt?.trim()) return res.status(400).json({ error: 'Empty prompt' });\n  const guidance = await aiClient.generateReview({ track, prompt });\n  res.json({ track, guidance });\n});",
            starterFile = "Summer-Training-5Tracks-Kit.zip",
            slidesFile = "Summer-Training-GenAI-Deployment.pdf",
            modules = listOf(
                ClassroomModule("intro", "Track Orientation & Blueprint", listOf(
                    ClassroomLesson("5-Track Architecture & Project Scoping", "18m"),
                    ClassroomLesson("GitHub Branching Strategy for Team Sprints", "32m")
                )),
                ClassroomModule("core", "Modern UI & API Integration", listOf(
                    ClassroomLesson("Responsive Component Architecture in Tailwind v4", "46m"),
                    ClassroomLesson("Live REST API Integration & Error Handling", "1h 04m")
                )),
                ClassroomModule("genai", "GenAI Feature Lab & Hosting", listOf(
                    ClassroomLesson("Prompt Workflows & Server-Side AI Routes", "1h 12m"),
                    ClassroomLesson("Live Production Hosting & Domain SSL Setup", "40m")
                ))
            )
        ),
        ClassroomCourse(
            id = "apprenticeship",
            title = "Apprenticeship Program: Corporate Production Engineering & Stipend Track",
            enrolledDate = "Enrolled Jul 01, 2026 • Corporate Track",
            enrolledTimestamp = 20260701,
            badge = "6 MONTHS APPRENTICESHIP",
            progressPercent = 25.0f,
            modulesCompleted = 2,
            totalModules = 6,
            subModulesCompleted = 12,
            totalSubModules = 48,
            score = "92.0% / 100%",
            imageRes = R.drawable.poster_apprenticeship,
            isLiveRecording = false,
            codeTitle = "Production PR Check · Typed Latency Middleware",
            codeSnippet = "export function auditLatency(req, res, next) {\n  const start = performance.now();\n  res.on('finish', () => {\n    metrics.record(req.path, res.statusCode, Math.round(performance.now() - start));\n  });\n  next();\n}",
            starterFile = "Apprenticeship-Sprint4-Service.zip",
            slidesFile = "Apprenticeship-Production-Runbook.pdf",
            modules = listOf(
                ClassroomModule("intro", "Corporate Engineering Foundations", listOf(
                    ClassroomLesson("Corporate GitFlow, Jira Sprints & Code Ownership", "28m"),
                    ClassroomLesson("PR Review Standards & Automated Testing", "42m")
                )),
                ClassroomModule("core", "Production Services & Observability", listOf(
                    ClassroomLesson("Zero-Downtime Database Migrations", "55m"),
                    ClassroomLesson("Latency Profiling, Structured Logs & Alerts", "1h 08m")
                ))
            )
        )
    )

    val studioNotifications: List<StudioNotification> = listOf(
        StudioNotification(1, "ignite-1", "IGNITE 1.0", "Live Architecture Review at 7:00 PM", "React 19 Server Actions & PostgreSQL production schema walkthrough", "Today · 7:00 PM"),
        StudioNotification(2, "summer-training", "Summer Training", "Project Deployment Checkpoints Open", "Submit your live hosted GenAI project URL for mentor evaluation", "Yesterday"),
        StudioNotification(3, "apprenticeship", "Apprenticeship", "Sprint 4 Code Review Feedback Ready", "Mentor remarks added to your PR #18 microservices repository", "2d ago")
    )

    val leaderboardRanks = listOf(
        Triple(1, "Aarav Sharma", "34.80k"),
        Triple(2, "Priya Verma", "32.15k"),
        Triple(3, "Rohan Tiwari", "30.40k"),
        Triple(4, "Ananya Gupta", "29.65k"),
        Triple(5, "Kushagra Pandey", "28.90k"),
        Triple(6, "Shruti Singh", "28.20k")
    )

    val offlineTracks: List<OfflineTrackCard> = listOf(
        OfflineTrackCard("web-dev", "web", "Full Stack Web Development with Gen AI", "VS CODE • REACT 19",
            "Learn in a distraction-free Lucknow lab with senior mentors guiding every line of code.", "Ali, Harsh & Sarthak", R.drawable.campus_conference),
        OfflineTrackCard("data-science", "python", "Python Data Science & Gen AI", "NUMPY • PYTORCH • LLM",
            "Master mathematical modeling, ETL data pipelines, ML scoring & autonomous AI agents.", "Devendra & Data Specialists", R.drawable.poster_ignite_3),
        OfflineTrackCard("campus-placement", "java", "Campus Placement & DSA Track", "DSA IN JAVA • APTITUDE",
            "Crack product interviews with 450+ LeetCode patterns, mock drives & whiteboard drills.", "Ankur & Placement Cell", R.drawable.poster_java_dsa)
    )

    val differenceSheets: List<DifferenceSheet> = listOf(
        DifferenceSheet("learn-by-building", "Learn By Building",
            "No boring slides—ship 10+ real-world production projects with hands-on mentorship from Day 1.",
            listOf("10+ Real-World Production Projects", "25,000+ Enrolled Students Community", "90 Days Structured Program • 100+ Placements"),
            "25,000+ Enrolled Students • 90 Days Program", R.drawable.campus_auditorium),
        DifferenceSheet("strong-community", "Strong Community Backing",
            "Join peer coding clubs, weekend hackathons & collaborative growth culture in Lucknow.",
            listOf("TheCodeSpark Technologies Private Limited Studio Culture", "After-Hours Peer Code Reviews", "Team Hackathons & Live Demos"),
            "Keep Learning With Peer Code Reviews", R.drawable.team_portraits),
        DifferenceSheet("job-focused", "Job-Focused Learning",
            "Every lab aligns directly with modern engineering interviews & real hiring partner tests.",
            listOf("Interview-Aligned System Architecture", "Aarav Verma • Placed at Amazon (₹30 LPA)", "Indrapuri / Gomti Nagar On-Campus Hiring Cell"),
            "Aarav Verma • Placed at Amazon • ₹30 LPA", R.drawable.alumni_aarav)
    )

    val campusJourneySteps: List<JourneyStep> = listOf(
        JourneyStep("01", "Beginner Foundation", "Start from absolute zero with strong logic and problem-solving habits."),
        JourneyStep("02", "Industry-Focused Training", "Structured hands-on daily labs—every concept backed by shipped code."),
        JourneyStep("03", "Learn From Industry Experts", "Direct in-person mentorship from engineers working on real cloud systems."),
        JourneyStep("04", "Build Real-World Products", "Ship scalable full-stack, AI & analytics products instead of clone scripts."),
        JourneyStep("05", "Real Industrial Experience", "Agile sprints, PR reviews, testing & production cloud deployments.")
    )

    val careerRoles: List<CareerRole> = listOf(
        CareerRole("bde-executive", "Business Development Executive (BDE)", "Business Development", "bde", "open-roles", "Lucknow Campus", "Full-Time", "0–3 Years", "₹4.2L – ₹7.5L / yr + Incentives",
            listOf("B2C & B2B Growth", "Campus Partnerships", "Pipeline Ownership", "Demo Closing"),
            "Drive student cohort enrollments, build college MoUs across UP & convert leads via consultative demos.",
            listOf("Uncapped monthly incentives", "Lead campus outreach workshops", "Team Lead track within 12 months")),
        CareerRole("calling-executive", "Calling Executive / Tele-Sales Associate", "Calling & Tele-Sales", "calling", "open-roles", "Lucknow Campus", "Full-Time", "0–2 Years", "₹2.6L – ₹4.5L / yr + Incentives",
            listOf("Outbound Calling", "Lead Qualification", "CRM Follow-Ups", "Hindi & English"),
            "Connect with incoming student enquiries, qualify career goals, book campus visits & maintain clean CRM logs.",
            listOf("Warm inbound leads + campaigns", "Weekly conversion bonuses", "Structured call playbooks")),
        CareerRole("admission-counsellor", "Admission Counsellor", "Admissions & Counselling", "counselor", "open-roles", "Lucknow Campus", "Full-Time", "1–4 Years", "₹3.6L – ₹6.5L / yr + Bonus",
            listOf("Student Counselling", "Career Roadmapping", "Batch Enrollments", "Parent Consultations"),
            "Guide college students & graduates in picking Full Stack, AI or DSA cohorts with transparent roadmaps.",
            listOf("1-on-1 campus & video counselling", "Scholarship & fee plan advisory", "Close collaboration with mentors")),
        CareerRole("fullstack-developer", "Full Stack Developer (React, Node.js & TS)", "Full Stack Engineering", "fullstack", "open-roles", "Hybrid", "Full-Time", "1–4 Years", "₹8.0L – ₹16.0L / yr",
            listOf("React", "Next.js", "Node.js", "TypeScript", "PostgreSQL"),
            "Architect and ship features for TheCodeSpark learning portal, assessment sandboxes & client platforms.",
            listOf("End-to-end feature ownership", "Direct work with leadership", "Fast production release cycles")),
        CareerRole("fullstack-mentor", "Senior Full Stack Engineer & Mentor", "Full Stack Engineering", "fullstack", "mentorship", "Hybrid", "Full-Time", "2–5 Years", "₹10L – ₹16L / yr",
            listOf("React", "Node.js", "System Design", "Docker", "Code Reviews"),
            "Lead live cohort builds, review student PRs & mentor engineers deploying production apps.",
            listOf("Teach React/Express/Cloud workflows", "Guide capstones & mock interviews")),
        CareerRole("ai-ml-instructor", "Applied AI & GenAI Lead Instructor", "Engineering & Mentorship", "mentorship", "mentorship", "Remote", "Full-Time", "2+ Years", "₹12L – ₹18L / yr",
            listOf("Python", "PyTorch", "RAG", "LLMs", "FastAPI"),
            "Design hands-on AI agent workflows, LLM evaluation labs & mentor learners building AI systems.",
            listOf("Build GenAI & RAG curricula", "Mentor advanced AI capstones")),
        CareerRole("placement-manager", "Corporate Placement & Hiring Lead", "Placement & Growth", "bde", "open-roles", "Lucknow Campus", "Full-Time", "2–6 Years", "₹7L – ₹11L / yr",
            listOf("Tech Recruiting", "Employer Relations", "Mock Drives", "Account Growth"),
            "Build hiring partnerships with SaaS startups & MNCs across Bengaluru, NCR, Pune & remote teams.",
            listOf("Organize drives with 180+ partners", "Coordinate recruiter shortlists")),
        CareerRole("frontend-intern", "Frontend React & UI Intern", "Internships", "internships", "internships", "Remote", "Internship", "0–1 Year", "₹15,000 – ₹22,000 / mo",
            listOf("React", "TypeScript", "Tailwind CSS", "Motion"),
            "Ship interactive UI components, student dashboards & project templates with senior engineers.",
            listOf("PPO pathway after 3–6 months", "Daily senior code reviews")),
        CareerRole("devops-intern", "Full Stack & Cloud Production Intern", "Internships", "internships", "internships", "Hybrid", "Internship", "0–1 Year", "₹18,000 – ₹25,000 / mo",
            listOf("Node.js", "Linux", "Docker", "PostgreSQL", "CI/CD"),
            "Assist with deployment pipelines, automated health monitoring & backend APIs.",
            listOf("Production cloud scaling experience", "PPO conversion for top performers")),
        CareerRole("dsa-ta", "DSA & Problem-Solving Teaching Assistant", "Campus Team", "mentorship", "mentorship", "Lucknow Campus", "Part-Time / Weekend", "Strong DSA Record", "₹25,000 – ₹45,000 / mo",
            listOf("C++ / Java", "Algorithms", "Graphs", "Dynamic Programming"),
            "Run live doubt clinics, debug submissions & elevate student contest problem-solving.",
            listOf("Lead weekend DSA labs", "Review student submissions 1-on-1"))
    )
}
