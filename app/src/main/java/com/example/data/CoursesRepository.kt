package com.example.data

import com.example.R

object CoursesRepository {
    val allCourses: List<Course> by lazy {
        listOf(
            Course(
                id = "ignite-1",
                codeName = "IGNITE 1.0",
                title = "IGNITE 1.0 – Your Gateway to a Job-Ready Tech Career",
                subtitle = "Master Full Stack Web Development + Generative AI, Data Structures & Algorithms (DSA), DevOps & Web3, and System Design through real-world engineering builds.",
                kicker = "IGNITE 1.0 LIVE • THECODESPARK TECHNOLOGIES PRIVATE LIMITED",
                price = 5999,
                originalPrice = 11999,
                discountBadge = "50% OFF",
                duration = "260+ Hours",
                hours = "260+ Hours",
                modulesCount = "9 Master Episodes",
                questionsCount = "1k+ Questions",
                tags = listOf("Job Ready", "Full Stack + GenAI", "DSA", "DevOps & Web3", "System Design"),
                weeksBadge = "20 Weeks",
                enrolledCount = "100+ Enrolled",
                isLive = true,
                isPopular = true,
                isComingSoon = false,
                statusText = "LIVE NOW • Admissions Open",
                posterRes = R.drawable.poster_ignite_1,
                instructorRes = R.drawable.rohit_portrait,
                instructorName = "Mr. Rohit Kashyap (Founder & CEO)",
                prerequisites = CoursePrerequisites(
                    level = "Beginner to Job Ready",
                    duration = "20 Weeks",
                    schedule = "Mon–Sat (8:30 PM)",
                    language = "Hinglish",
                    classType = "Live Classes",
                    highlights = listOf(
                        "Access to Industry Ready Curriculum (9 Complete Episodes)",
                        "DSA with JavaScript + Quantitative & Logical Reasoning",
                        "Generative AI, LangChain, Agentic AI & MCP Servers",
                        "1-on-1 Mentor Session & 24/7 Discord Support"
                    )
                ),
                comparisonPoints = ComparisonPoints(
                    positive = listOf(
                        "Daily Live, Interactive Sessions By Industry Experts",
                        "Complete Placement Ecosystem (Full Stack, DSA, GenAI, Aptitude)",
                        "Instant Doubt Resolution Via Discord & 1-on-1 Mentors",
                        "Production Cloud Deployment on AWS EC2 & NGINX"
                    ),
                    negative = listOf(
                        "Mostly Pre-Recorded Or Outdated Content",
                        "Limited To A Single Domain With No Holistic Prep",
                        "No Real Exposure To AI-Driven Workflows",
                        "Academic Toy Projects Without Cloud Hosting"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "EPISODE 1 - CODE", "Foundations, Internet Architecture & Dev Environment",
                        "Web 1.0 to 3.0, TCP 3-way handshake vs UDP, HTTP/HTTPS SSL/TLS, DNS, proxies, and VS Code setup.",
                        listOf("Domain Names, IP/MAC, DNS & Client-Server cycle", "TCP 3-Way Handshake vs UDP & HTTP Status Codes", "SSL/TLS Encryption, Proxies, VPN & VS Code Setup")),
                    ModuleItem(2, "EPISODE 2 - STAGE", "HTML5, CSS3, SASS, Responsive Design & Modern JS",
                        "Semantic HTML5, Flexbox & Grid, 3D transforms, SASS, ES6+ JS, DOM, Async/Await & Git/GitHub.",
                        listOf("Semantic HTML5, Forms & Box Model Mastery", "Flexbox, CSS Grid, Fluid clamp() & SASS/SCSS", "JS Closures, DOM Events, OOP, Async/Await & Git")),
                    ModuleItem(3, "EPISODE 3 - COMMIT", "React, Redux Toolkit, Motion, SEO & Three.js",
                        "React 19 SPAs, Virtual DOM, Hooks, Redux Toolkit, React Router, performance tuning & 3D graphics.",
                        listOf("Virtual DOM, Hooks, Custom Hooks & Context API", "React Router, Redux Toolkit (RTK) & Dynamic Forms", "React.memo, Lazy Loading, SEO & Three.js Scenes")),
                    ModuleItem(4, "EPISODE 4 - PUSH", "Node.js, Express, MongoDB, WebSockets & Redis",
                        "MVC architecture, REST APIs, Multer/ImageKit uploads, MongoDB aggregations, JWT RBAC, Socket.io & Redis.",
                        listOf("Express MVC, Middleware, Multer & ImageKit APIs", "MongoDB Indexing & Aggregation Pipelines", "JWT + Google OAuth, Socket.io Rooms, Redis & Jest")),
                    ModuleItem(5, "EPISODE 5 - MERGE", "Generative AI, LangChain, MCP, PWA, DevOps & AWS",
                        "LangChain AI apps, MCP multi-agent servers, PWAs, Docker microservices, Next.js SSR & AWS EC2.",
                        listOf("LangChain Gemini AI Assistants & MCP Servers", "PWAs, Docker Microservices, RabbitMQ & Next.js", "AWS EC2 Deployment, NGINX & Custom Domain SSL")),
                    ModuleItem(6, "EPISODE 6 - DSA", "Data Structures & Algorithms in JavaScript",
                        "Big-O analysis, two-pointers, sorting, binary search, hashing, linked lists, stacks, queues & BSTs.",
                        listOf("Big-O Complexity, Two-Pointers, Sliding Window & Kadane", "Merge/Quick/Cyclic Sort & 2D Matrix Binary Search", "Linked Lists, Stacks, Queues, Backtracking & Binary Trees")),
                    ModuleItem(7, "EPISODE 7 - APTITUDE", "Quantitative Aptitude & Placement Problem Solving",
                        "Percentages, Profit/Loss, SI/CI, Time & Work, Speed/Trains/Boats, Permutations & Probability.",
                        listOf("Percentages, Profit/Loss, SI/CI & Number System", "Time & Work, Pipes, Trains, Boats & Probability", "AP/GP Progressions, Clocks & Calendar Shortcuts")),
                    ModuleItem(8, "EPISODE 8 - REASONING", "Placement Logical Reasoning & Deductive Logic",
                        "Direction sense, blood relations, Venn syllogisms, seating arrangements & sequence recognition.",
                        listOf("Direction Sense & Blood Relation Trees", "Categorical Syllogisms & Linear/Circular Seating")),
                    ModuleItem(9, "EPISODE 9 - VERBAL", "Verbal Reasoning & Corporate English Mastery",
                        "Sentence ordering, grammatical error identification and syntax refinement for screening rounds.",
                        listOf("Paragraph Sequencing & Sentence Improvement", "Grammar Spotting & Placement Screening MCQs"))
                )
            ),
            Course(
                id = "ignite-2",
                codeName = "IGNITE 2.0",
                title = "Future-Ready Developer Program: Full Stack + GenAI + DSA Java + System Design",
                subtitle = "Complete job-ready mastery across 9 episodes featuring live scalable products Loveable Ai & Pixxo (ImageKit), DSA in Java Cohort 3.0, Cloud DevOps & LLD/HLD.",
                kicker = "PRODUCTS: LOVEABLE AI + PIXXO (IMAGEKIT) • DSA IN JAVA | COHORT 3.0",
                price = 7999,
                originalPrice = 16999,
                discountBadge = "53% OFF",
                duration = "8 Months",
                hours = "350+ Hours",
                modulesCount = "9 Master Episodes",
                questionsCount = "1.5k+ Questions",
                tags = listOf("Job Ready AI", "Loveable Ai", "Pixxo CDN", "DSA in Java", "System Design"),
                weeksBadge = "32 Weeks",
                enrolledCount = "70+ Enrolled",
                isLive = false,
                isPopular = true,
                isComingSoon = true,
                statusText = "Coming Soon • Pre-Book Open",
                posterRes = R.drawable.poster_ignite_2,
                instructorRes = R.drawable.rohit_portrait,
                instructorName = "Mr. Rohit Kashyap (Founder & CEO)",
                prerequisites = CoursePrerequisites(
                    level = "Zero to Industry Ready Developer",
                    duration = "32 Weeks (8 Months)",
                    schedule = "Mon–Sat (8:00 PM Live) + 1-on-1 Code Reviews",
                    language = "Hindi / Hinglish",
                    classType = "Live Intensive Cohort + Doubt Support",
                    highlights = listOf(
                        "Products Built: Loveable Ai + Pixxo (ImageKit)",
                        "Data Structures & Algorithms in Java | Cohort 3.0 (30 Modules)",
                        "Generative AI Engineering (LLMs, Zod, RAG & Agent Swarms)",
                        "Production DevOps (Docker, AWS EC2, ALB, CloudFront CDN)",
                        "System Design (LLD & HLD with 12 Real-World Case Studies)"
                    )
                ),
                comparisonPoints = ComparisonPoints(
                    positive = listOf(
                        "Full Stack + GenAI + DSA in Java + Aptitude + DevOps + System Design",
                        "Real Scalable Products: Loveable Ai + Pixxo (ImageKit) deployed live",
                        "350+ live hours & 1,500+ coding challenges with Founder reviews",
                        "Placement-focused Quant, Logical & Verbal Reasoning included"
                    ),
                    negative = listOf(
                        "Generic recorded tutorials with outdated stack",
                        "Zero GenAI, Vector DB or Multi-Agent Swarm exposure",
                        "No Aptitude, DevOps or HLD/LLD interview prep"
                    )
                ),
                productsBreakdown = IgniteDetailsRepository.ignite2Products,
                dsaJavaCohort = IgniteDetailsRepository.dsaJavaCohort,
                modules = listOf(
                    ModuleItem(1, "EPISODE 1", "Fundamental (Web Protocols, HTML5, CSS, SASS, Tailwind & TS)",
                        "Browser rendering (CSSOM, Reflow/Repaint), Flexbox/Grid, Tailwind, JS internals, Async & TypeScript.",
                        listOf("TCP/UDP, HTTP/HTTPS & Browser Render Tree", "SASS, Flexbox, Grid, Tailwind & Motion", "JS Execution Context, Async/Await & TypeScript")),
                    ModuleItem(2, "EPISODE 2", "React, Frontend Architecture & Next.js",
                        "Virtual DOM, custom hooks, TanStack Query, Zustand/Redux Toolkit, Next.js App Router & Server Actions.",
                        listOf("React Hooks, Compound Components & Zod Forms", "TanStack Query, Zustand & Redux Toolkit", "Next.js App Router, SSR/SSG/ISR & Server Actions")),
                    ModuleItem(3, "EPISODE 3", "Node.js, MongoDB & Backend Architecture",
                        "Express MVC, Pixxo/ImageKit media pipelines, MongoDB aggregations, JWT + OAuth, Socket.io & Redis.",
                        listOf("Express Middleware, Multer & ImageKit APIs", "MongoDB Indexing & Aggregation Pipelines", "JWT/OAuth 2.0, Socket.io, Redis & Jest")),
                    ModuleItem(4, "EPISODE 4", "Generative AI Engineering & Autonomous Agents",
                        "LLM token budgeting, structured JSON with Zod, tool calling, streaming UI, RAG Vector DBs & LangChain swarms.",
                        listOf("Structured JSON Outputs with Zod & Tool Calling", "Embeddings, Vector DBs & Production RAG", "LangChain Swarms: Planner, Architect & Critic")),
                    ModuleItem(5, "EPISODE 5", "Production Systems, Infrastructure & DevOps",
                        "Linux admin, Docker Compose, AWS EC2, Security Groups, Application Load Balancers, CloudFront & CI/CD.",
                        listOf("Docker Multi-Stage Builds & Compose", "AWS EC2, Security Groups, ALB & CloudFront CDN", "GitHub Actions CI/CD Pipelines")),
                    ModuleItem(6, "EPISODE 6", "Scaling, Reliability, Microservices & Web3",
                        "API Gateway, RabbitMQ Pub/Sub, AWS ECS & ECR, Fargate, CloudWatch observability & Web3 basics.",
                        listOf("API Gateway & RabbitMQ Event-Driven Services", "AWS ECR/ECS Fargate & CloudWatch Logs", "Rate Limiting, DDoS Hardening & Web3 Intro")),
                    ModuleItem(7, "EPISODE 7", "Data Structures & Algorithms (Java / JS)",
                        "Big-O, Two-pointers, Sliding window, Sorting, Binary Search, Hashing, Linked Lists, Backtracking & Trees.",
                        listOf("Arrays, Sorting, Binary Search & Hashing", "Linked Lists, Stacks, Queues & Backtracking", "Binary Trees & BST Interview Patterns")),
                    ModuleItem(8, "EPISODE 8", "Aptitude, Quantitative & Logical Reasoning",
                        "Percentages, Profit/Loss, Time & Work, Motion, Probability, Syllogisms, Seating & Verbal drills.",
                        listOf("Quant Speed Math, Ratios & Probability", "Syllogisms, Arrangements & Verbal Reasoning")),
                    ModuleItem(9, "EPISODE 9", "System Design (LLD & HLD with 12 Case Studies)",
                        "SOLID, GoF patterns, machine coding (Parking Lot, Uber, BookMyShow), Sharding, CDN & URL Shortener.",
                        listOf("SOLID Principles & GoF Design Patterns", "Machine Coding: Parking Lot, BookMyShow & Uber", "HLD Case Studies: Sharding, Redis & Chat Scale"))
                )
            ),
            Course(
                id = "ignite-3",
                codeName = "IGNITE 3.0",
                title = "IGNITE 3.0: Complete Data Analytics & Engineering",
                subtitle = "From raw process and production data to actionable decisions. 13 Phases covering Python, Statistics, NumPy/Pandas, SQL Mastery, Power BI, ML & 6 Industry Capstones.",
                kicker = "13 PHASES • PYTHON • SQL • POWER BI • STATS & ML • 6 CAPSTONES",
                price = 4999,
                originalPrice = 9999,
                discountBadge = "50% OFF",
                duration = "6 Months",
                hours = "240+ Hours",
                modulesCount = "13 Comprehensive Phases",
                questionsCount = "1.2k+ Exercises",
                tags = listOf("Data Analytics", "Power BI", "SQL Mastery", "Python", "6 Capstones"),
                weeksBadge = "24 Weeks",
                enrolledCount = "120+ Enrolled",
                isLive = true,
                isPopular = true,
                isComingSoon = false,
                statusText = "Admissions Open • Batch Starting Soon",
                posterRes = R.drawable.poster_ignite_3,
                instructorRes = R.drawable.rohit_portrait,
                instructorName = "Mr. Rohit Kashyap (Founder & CEO)",
                prerequisites = CoursePrerequisites(
                    level = "Zero Coding to Industry Ready",
                    duration = "24 Weeks (6 Months)",
                    schedule = "Mon–Fri (8:00 PM Live) + Lab Drills",
                    language = "Hindi / Hinglish",
                    classType = "Live Intensive Cohort + 24/7 Doubt Desk",
                    highlights = listOf(
                        "13 Structured Phases from Foundations to Data Engineering",
                        "Python (Basics to OOP, REST APIs, Regex & Jupyter)",
                        "Statistics, Hypothesis Testing & A/B Experiments",
                        "PostgreSQL Window Functions, CTEs & Power BI DAX",
                        "6 End-to-End Industry Capstones (Retail, HR, Finance, Ops, ETL)"
                    )
                ),
                capstonesBreakdown = IgniteDetailsRepository.ignite3Capstones,
                comparisonPoints = ComparisonPoints(
                    positive = listOf(
                        "Complete 13-Phase journey across Python, SQL, Power BI & ML",
                        "6 portfolio capstones with live dashboards & executive memos",
                        "Real engineering telemetry, sensor logs & ETL warehouse pipelines",
                        "SQL problem-solving mock interviews & 24/7 Discord desk"
                    ),
                    negative = listOf(
                        "Toy Excel tutorials without database modeling",
                        "Missing SQL window functions & CTE rigor",
                        "No statistical A/B testing or confidence intervals"
                    )
                ),
                modules = IgniteDetailsRepository.ignite3Modules
            ),
            Course(
                id = "ignite-4",
                codeName = "IGNITE 4.0",
                title = "IGNITE 4.0: Java & DSA Domination",
                subtitle = "Zero-to-advanced Java programming and Data Structures & Algorithms with 500+ LeetCode problems, graph algorithms, and dynamic programming patterns.",
                kicker = "JAVA • LOGIC BUILDING • DEEP LEARNING DSA",
                price = 4236,
                originalPrice = 8472,
                discountBadge = "50% OFF",
                duration = "5 Months",
                hours = "180+ Hours",
                modulesCount = "8 Master Modules",
                questionsCount = "500+ LeetCode",
                tags = listOf("Java Core", "DSA Mastery", "LeetCode 500+", "Graph Theory", "DP"),
                weeksBadge = "20 Weeks",
                enrolledCount = "85+ Enrolled",
                isLive = false,
                isPopular = false,
                isComingSoon = true,
                statusText = "Pre-Registration Open • Batch 4.0",
                posterRes = R.drawable.poster_java_dsa,
                instructorRes = R.drawable.faculty_nirved_kumar,
                instructorName = "Senior Java & DSA Lead",
                prerequisites = CoursePrerequisites(
                    level = "Beginner to Product Interviews",
                    duration = "20 Weeks (5 Months)",
                    schedule = "Mon–Sat (7:30 PM Live)",
                    language = "Hinglish",
                    classType = "Live Coding + Weekly Contests",
                    highlights = listOf(
                        "Complete JVM Memory Model, OOP & Java Collections",
                        "500+ curated LeetCode & interview coding problems",
                        "Graphs, Trees, Heaps & Dynamic Programming Mastery",
                        "Mock Technical Interviews & Company Coding Rounds"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "MODULE 1", "Java Fundamentals & OOP Architecture", "JVM internals, memory model, OOP pillars & Collections Framework.", listOf("Stack vs Heap & Garbage Collection", "Interfaces, Abstract Classes & Collections")),
                    ModuleItem(2, "MODULE 2", "Arrays, Two-Pointers & Sliding Window", "Prefix sums, fast/slow pointers, sliding window & Kadane's algorithm.", listOf("Fixed/Variable Sliding Windows", "Two-Pointer Partitioning & Kadane")),
                    ModuleItem(3, "MODULE 3", "Searching, Sorting & Binary Search", "Merge/Quick sort & binary search on monotonic answer spaces.", listOf("Binary Search on Answer", "Rotated Sorted Array & 2D Search")),
                    ModuleItem(4, "MODULE 4", "Stacks, Queues & Monotonic Structures", "Next Greater Element, Min Stack & LRU Cache implementation.", listOf("Monotonic Stack Patterns", "O(1) LRU Cache Design")),
                    ModuleItem(5, "MODULE 5", "Recursion & Backtracking", "Recursion trees, subsets, N-Queens, Sudoku Solver & pruning.", listOf("Permutations & Combinations", "N-Queens & Word Search")),
                    ModuleItem(6, "MODULE 6", "Trees, BST & Priority Queues", "Traversals, tree views, LCA, BST validation & Heap patterns.", listOf("BFS/DFS Tree Traversals & LCA", "Top-K & Median Stream Heaps")),
                    ModuleItem(7, "MODULE 7", "Graphs, Shortest Paths & DSU", "BFS/DFS, Kahn's Topological Sort, Dijkstra, Kruskal MST & DSU.", listOf("Cycle Detection & Topological Sort", "Dijkstra Shortest Path & Disjoint Set")),
                    ModuleItem(8, "MODULE 8", "Dynamic Programming Mastery", "Memoization, Tabulation, 0/1 Knapsack, LCS, LIS & Matrix Chain.", listOf("1D/2D Grid DP & Knapsack Variants", "String Edit Distance & LIS O(n log n)"))
                )
            ),
            Course(
                id = "ignite-5",
                codeName = "IGNITE 5.0",
                title = "IGNITE 5.0: Cloud DevOps & System Design",
                subtitle = "Enterprise cloud engineering, Docker, Kubernetes orchestration, Terraform IaC, AWS infrastructure, and high-level system design.",
                kicker = "DEVOPS • KUBERNETES • AWS CLOUD • SYSTEM DESIGN",
                price = 5999,
                originalPrice = 11999,
                discountBadge = "50% OFF",
                duration = "4 Months",
                hours = "140+ Hours",
                modulesCount = "6 Master Modules",
                questionsCount = "50+ Cloud Scenarios",
                tags = listOf("DevOps", "Kubernetes", "AWS", "Docker", "System Design"),
                weeksBadge = "16 Weeks",
                enrolledCount = "95+ Enrolled",
                isLive = false,
                isPopular = true,
                isComingSoon = true,
                statusText = "Pre-Registration Open • Batch 5.0",
                posterRes = R.drawable.campus_conference,
                instructorRes = R.drawable.faculty_nirved_kumar,
                instructorName = "Nirved Kumar • Lead Cloud Architect",
                prerequisites = CoursePrerequisites(
                    level = "Intermediate Developers",
                    duration = "16 Weeks (4 Months)",
                    schedule = "Sat–Sun (Weekend Intensive Lab)",
                    language = "Hinglish",
                    classType = "Hands-On Terminal & Cloud Labs",
                    highlights = listOf(
                        "Linux Server Admin, Docker Multi-Stage & Compose",
                        "Kubernetes Pods, Services, Ingress & HPA Autoscaling",
                        "AWS Cloud (EC2, VPC, RDS, CloudFront) & Terraform IaC",
                        "CI/CD GitHub Actions, Prometheus & Grafana Observability"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "MODULE 1", "Linux Administration & Shell Automation", "SSH hardening, permissions, systemd & automated bash scripts.", listOf("chmod/chown, SSH & systemd", "Cron Jobs & Shell Tooling")),
                    ModuleItem(2, "MODULE 2", "Docker Containerization & Multi-Stage Builds", "Layer caching, Docker Compose stacks & alpine hardening.", listOf("Multi-Stage Dockerfiles", "Compose Multi-Service Networks")),
                    ModuleItem(3, "MODULE 3", "Kubernetes Orchestration & Clusters", "Deployments, Services, Ingress TLS, Helm & HPA autoscaling.", listOf("kubectl, Deployments & ConfigMaps", "Ingress Controllers & HPA")),
                    ModuleItem(4, "MODULE 4", "AWS Cloud & Terraform IaC", "VPC subnets, EC2, S3, RDS & modular Terraform state.", listOf("VPC Routing & IAM Least Privilege", "Terraform State & Modules")),
                    ModuleItem(5, "MODULE 5", "CI/CD Automation & Observability", "GitHub Actions blue-green releases, Prometheus & Grafana.", listOf("Zero-Downtime CI/CD Pipelines", "Prometheus Metrics & Grafana")),
                    ModuleItem(6, "MODULE 6", "System Design: Scalability & Load Balancing", "NGINX proxies, CloudFront CDN, DB sharding & read-replicas.", listOf("ALB & Reverse Proxy Tuning", "Sharding, Replication & Pooling"))
                )
            ),
            Course(
                id = "ignite-6",
                codeName = "APPRENTICESHIP",
                title = "Apprenticeship Program: Corporate Production Engineering & Stipend Track",
                subtitle = "6-Month real-industry corporate apprenticeship. Ship production client features in Agile sprints and earn verified experience letters with stipend assistance.",
                kicker = "APPRENTICESHIP • TRAINING • REAL WORK EXPERIENCE • PLACEMENT",
                price = 5000,
                originalPrice = 10000,
                discountBadge = "50% OFF",
                duration = "6 Months",
                hours = "300+ Hours",
                modulesCount = "6 Live Sprints",
                questionsCount = "Client Deliverables",
                tags = listOf("Apprenticeship", "Stipend Track", "Live Client Projects", "Placement"),
                weeksBadge = "24 Weeks",
                enrolledCount = "110+ Apprentices",
                isLive = false,
                isPopular = false,
                isComingSoon = true,
                statusText = "Admissions Open • Limited Seats",
                posterRes = R.drawable.poster_apprenticeship,
                instructorRes = R.drawable.faculty_ishu_sharma,
                instructorName = "Ishu Sharma • Corporate Program Director",
                prerequisites = CoursePrerequisites(
                    level = "Graduates & Final Year Engineers",
                    duration = "24 Weeks (6 Months)",
                    schedule = "Mon–Fri (Corporate Hours & Standups)",
                    language = "English / Hindi",
                    classType = "Real Corporate Engineering Apprenticeship",
                    highlights = listOf(
                        "Work on live client repositories with senior PR reviews",
                        "Daily Agile standups, sprint planning & JIRA tracking",
                        "Monthly stipend assistance & performance bonuses",
                        "Official Experience Letter & 80+ partner referrals"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "SPRINT 1", "Onboarding & Monorepo Navigation", "Corporate Git workflows, Docker dev setup & first PRs.", listOf("Branch Protection & PR Standards", "Dockerized Dev Environment")),
                    ModuleItem(2, "SPRINT 2", "Feature Development & TDD", "Building user features, Jest/Cypress tests & WCAG polish.", listOf("Unit/Integration API Tests", "Component Accessibility & Refactoring")),
                    ModuleItem(3, "SPRINT 3", "Performance Optimization & DB Tuning", "EXPLAIN ANALYZE profiling, Redis caching & bundle splitting.", listOf("Query Plan Optimization", "Redis Cache Invalidation")),
                    ModuleItem(4, "SPRINT 4", "Production Deployment & Monitoring", "Staging sign-off, AWS blue-green release & Sentry alerts.", listOf("Blue-Green Production Releases", "Telemetry & Error Triage")),
                    ModuleItem(5, "SPRINT 5", "Code Review & RFC Architecture", "Writing design RFCs, security audits & stakeholder demos.", listOf("Authoring Technical RFCs", "Dependency & Security Audits")),
                    ModuleItem(6, "SPRINT 6", "Placement Drive & Offer Conversion", "Metric-driven resumes, senior mocks & partner referrals.", listOf("Impact-Driven Resume Audit", "Direct Hiring Partner Interviews"))
                )
            ),
            Course(
                id = "ai-agents",
                codeName = "AI AGENTS",
                title = "Autonomous AI Agents & Full-Stack LLM Engineering",
                subtitle = "Build multi-agent swarms, hybrid RAG pipelines, structured Gemini tool calling, vector databases, and streaming AI web applications.",
                kicker = "AUTONOMOUS AI AGENTS • LANGCHAIN • VECTOR DB • FULL-STACK LLMS",
                price = 4999,
                originalPrice = 9999,
                discountBadge = "50% OFF",
                duration = "4 Months",
                hours = "150+ Hours",
                modulesCount = "6 Agent Modules",
                questionsCount = "30+ Production Agents",
                tags = listOf("LangChain", "Gemini API", "Vector DB", "Multi-Agent", "RAG"),
                weeksBadge = "16 Weeks",
                enrolledCount = "90+ Enrolled",
                isLive = false,
                isPopular = true,
                isComingSoon = true,
                statusText = "Coming Soon • Pre-Booking Open",
                posterRes = R.drawable.poster_ai_agents,
                instructorRes = R.drawable.faculty_aadhya,
                instructorName = "Aadhya & AI Systems Lab",
                prerequisites = CoursePrerequisites(
                    level = "Beginner to AI Systems Engineer",
                    duration = "16 Weeks (4 Months)",
                    schedule = "Tue–Sat (8:00 PM Live)",
                    language = "Hinglish",
                    classType = "Live AI Architecture & Agent Coding",
                    highlights = listOf(
                        "Autonomous multi-step AI agents with tool use & memory",
                        "Production RAG with pgvector, Pinecone & reranking",
                        "Strict JSON outputs, function calling & SSE streaming",
                        "Automated eval frameworks, guardrails & latency tuning"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "MODULE 1", "LLM Foundations & Structured Outputs", "Tokens, context limits, JSON schemas & deterministic routing.", listOf("Gemini SDK Architecture", "Strict JSON Schema Contracts")),
                    ModuleItem(2, "MODULE 2", "Production RAG & Vector Databases", "Chunking, hybrid semantic/keyword search & citation grounding.", listOf("pgvector & Pinecone Indexing", "Reranking & Anti-Hallucination")),
                    ModuleItem(3, "MODULE 3", "Function Calling & MCP Tool Agents", "Safe tool sandboxing, ReAct loops & human-in-the-loop gates.", listOf("Deterministic Tool Schemas", "ReAct Planning & Retry Budgets")),
                    ModuleItem(4, "MODULE 4", "Multi-Agent Swarms & LangGraph", "Supervisor, router & specialist agents sharing persistent state.", listOf("Stateful Graph Orchestration", "Short & Long-Term Agent Memory")),
                    ModuleItem(5, "MODULE 5", "Streaming Voice, Vision & Agent UIs", "SSE token streaming, multimodal parsing & real-time UI rooms.", listOf("Optimistic Streaming Interfaces", "Multimodal Document & Image Q&A")),
                    ModuleItem(6, "MODULE 6", "AI Evals, Guardrails & Cloud Scaling", "LLM-as-a-judge benchmarks, injection defense & tracing.", listOf("Automated Eval Pipelines", "Guardrails & Cost Telemetry"))
                )
            ),
            Course(
                id = "dev-toolkit",
                codeName = "DEV TOOLKIT",
                title = "Complete Developer Toolkit: Polyglot Languages + AI IDE Workflow",
                subtitle = "Master fluency across Python, C++, JS, TypeScript, Java & Go alongside VS Code, IntelliJ, Cursor, Windsurf & automated CI/CD.",
                kicker = "LANGUAGES • CODE EDITORS • AI CODING TOOLS • WORKFLOW",
                price = 4999,
                originalPrice = 9999,
                discountBadge = "50% OFF",
                duration = "3 Months",
                hours = "120+ Hours",
                modulesCount = "6 Toolkit Modules",
                questionsCount = "40+ Workflow Drills",
                tags = listOf("Polyglot", "VS Code & Cursor", "AI Coding", "Git & CI"),
                weeksBadge = "12 Weeks",
                enrolledCount = "105+ Enrolled",
                isLive = false,
                isPopular = true,
                isComingSoon = true,
                statusText = "Coming Soon • Pre-Booking Open",
                posterRes = R.drawable.poster_dev_toolkit,
                instructorRes = R.drawable.rohit_portrait,
                instructorName = "Mr. Rohit Kashyap & Tooling Leads",
                prerequisites = CoursePrerequisites(
                    level = "Students & Working Developers",
                    duration = "12 Weeks (3 Months)",
                    schedule = "Mon–Fri (8:00 PM Live)",
                    language = "Hinglish",
                    classType = "Live IDE & AI Workflow Labs",
                    highlights = listOf(
                        "Polyglot fluency: Python, JS/TS, Java, C++ & Go",
                        "Pro debugging in VS Code, IntelliJ IDEA & Terminal",
                        "Safe AI workflow with Cursor, Windsurf & Copilot",
                        "Code → Build → Test → Docker → CI/CD shipping speed"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "MODULE 1", "Polyglot Core (6 Languages)", "Comparing type systems, memory & package tools across Python, TS, Java, C++ & Go.", listOf("npm, pip, maven & go mod", "Strict Type Systems Comparison")),
                    ModuleItem(2, "MODULE 2", "IDE Mastery: VS Code, IntelliJ & Neovim", "Multi-cursor editing, breakpoints, profilers & devcontainers.", listOf("Integrated Debuggers & Snippets", "Keyboard-First Refactoring")),
                    ModuleItem(3, "MODULE 3", "AI Coding Assistants & Diff Review", "Context engineering in Cursor/Copilot & catching subtle regressions.", listOf("Multi-File AI Refactoring", "Automated Test Generation")),
                    ModuleItem(4, "MODULE 4", "Git Rebasing & Terminal Multiplexing", "Interactive rebase, cherry-pick, PR templates & zsh scripting.", listOf("Clean Git History & Conflicts", "CLI Productivity & SSH Keys")),
                    ModuleItem(5, "MODULE 5", "Build, Lint, Tests & Docker", "Vite bundling, ESLint hooks, Playwright E2E & Docker parity.", listOf("Zero-Drift Devcontainers", "Pre-Commit & Test Automation")),
                    ModuleItem(6, "MODULE 6", "Ship & Scale: CI/CD Pipelines", "GitHub Actions workflows, secrets hygiene & release rollbacks.", listOf("Preview & Prod Deployments", "Error Telemetry & Rollbacks"))
                )
            ),
            Course(
                id = "summer-training",
                codeName = "SUMMER TRAINING",
                title = "45-Day Summer Industrial Training – 5 Tech Tracks, GenAI & Live Hosted Projects",
                subtitle = "India's most practical 45-Day Summer Industrial Training for B.Tech, Diploma, BCA & MCA learners (Lucknow Campus + Live Online) with 2 Minor + 1 Major Live Hosted Project.",
                kicker = "45 DAYS INDUSTRIAL SUMMER TRAINING • 5 TRACKS • HARD-BOUND REPORT + DUAL CERT",
                price = 3999,
                originalPrice = 7999,
                discountBadge = "50% OFF",
                duration = "45 Days",
                hours = "120+ Hours",
                modulesCount = "7 Modules • 5 Tracks",
                questionsCount = "2 Minor + 1 Major",
                tags = listOf("45 Days Industrial", "5 Tech Tracks", "Live Hosted", "Dual Cert"),
                weeksBadge = "45 Days",
                enrolledCount = "220+ Students",
                isLive = true,
                isPopular = true,
                isComingSoon = false,
                statusText = "Admissions Open • 45-Day Summer Batch",
                posterRes = R.drawable.poster_summer_training,
                instructorRes = R.drawable.rohit_portrait,
                instructorName = "Mr. Rohit Kashyap & Campus Engineering Leads",
                prerequisites = CoursePrerequisites(
                    level = "B.Tech / Diploma / BCA / MCA / B.Sc IT",
                    duration = "45 Days Intensive",
                    schedule = "Morning, Mid-Day, Afternoon & Evening Batches (Mon–Sat)",
                    language = "Hinglish",
                    classType = "Offline (Lucknow Tech Campus) & Live Hybrid Online",
                    highlights = listOf(
                        "5 Core Tracks: MERN+GenAI, Python/Django+AI, Java Spring Boot, Flutter, or Data/Power BI",
                        "2 Minor + 1 Major Production Project with 1-Year Free Cloud Hosting URL",
                        "Hardbound University Project Report, Synopsis, Viva PPT & NOC Letter",
                        "Dual QR-Verified Certificates accepted by AKTU, BTEUP & LU"
                    )
                ),
                comparisonPoints = ComparisonPoints(
                    positive = listOf(
                        "1:15 small-batch mentorship with daily Founder code reviews",
                        "5 modern industry tracks upgraded with GenAI & cloud deploy",
                        "2 Minor + 1 Major Live Hosted Project (1-Year Free Hosting)",
                        "Hardbound College Report + Dual QR-Verified Certificates"
                    ),
                    negative = listOf(
                        "Crowded 150-student halls with zero individual guidance",
                        "Outdated HTML templates with zero AI or real backend",
                        "Extra hidden fees for project files or training certificates"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "DAYS 01–06 • MODULE 1", "Programming Core, Logic & Git/GitHub", "Clean syntax, problem-solving drills, VS Code & college NOC issuance.", listOf("VS Code & Terminal Setup", "Core Logic & OOP Foundations", "GitHub Portfolio & NOC Letter")),
                    ModuleItem(2, "DAYS 07–14 • MODULE 2", "Modern Frontend & Responsive UI Architecture", "Semantic HTML5, Tailwind CSS grids, ES6+ JS & React components.", listOf("Flexbox, Grid & Tailwind CSS", "ES6+ Async/Await & Fetch", "Live GitHub Mini-UI Deploy")),
                    ModuleItem(3, "DAYS 15–22 • MODULE 3", "Core Track Specialization", "MERN, Python Django, Java Spring Boot, Flutter widgets or Power BI DAX.", listOf("Track-Specific API / App Engine", "REST Validation & Error States", "Minor Project #1 Mentor Review")),
                    ModuleItem(4, "DAYS 23–28 • MODULE 4", "Database Modeling, Auth & Security", "PostgreSQL/MongoDB schemas, JWT auth, RBAC & Postman QA.", listOf("SQL Joins / MongoDB Modeling", "JWT & bcrypt Role Security", "Minor Project #2 Completed")),
                    ModuleItem(5, "DAYS 29–34 • MODULE 5", "Generative AI Integration & Smart Workflows", "Upgrade projects with Gemini / LLM APIs, summaries & semantic search.", listOf("Gemini Structured JSON & Chat", "Prompt Safety & Rate Limits", "Streaming AI UX Polish")),
                    ModuleItem(6, "DAYS 35–40 • MODULE 6", "Major Live Project & 1-Year Free Hosting", "Architect, test & deploy Major Capstone with live SSL URL.", listOf("ER/DFD Architecture Diagrams", "1-Year Free Cloud Hosting URL", "Recruiter README & Demo Video")),
                    ModuleItem(7, "DAYS 41–45 • MODULE 7", "Hardbound Report, Viva Defense & Placements", "University-format project report, dual QR certificates & mock interviews.", listOf("Hardbound Report + Synopsis", "Dual QR-Verified Certificates", "ATS Resume & Apprenticeship Fast-Track"))
                )
            ),
            Course(
                id = "winter-training",
                codeName = "WINTER TRAINING",
                title = "Winter Training Program – Software Engineering, DSA & Hackathon Lab",
                subtitle = "Accelerated 4–6 weeks winter coding bootcamp focused on DSA problem solving, backend engineering, hackathon prototyping, and college project readiness.",
                kicker = "WINTER TRAINING • DSA + DEVELOPMENT • HACKATHON LAB",
                price = 3999,
                originalPrice = 7999,
                discountBadge = "50% OFF",
                duration = "6 Weeks",
                hours = "100+ Hours",
                modulesCount = "5 Focused Modules",
                questionsCount = "200+ Drills",
                tags = listOf("Winter Training", "Python/Java/Web", "DSA & Logic", "Hackathon"),
                weeksBadge = "6 Weeks",
                enrolledCount = "160+ Students",
                isLive = true,
                isPopular = false,
                isComingSoon = false,
                statusText = "Admissions Open • Winter Cohort",
                posterRes = R.drawable.poster_winter_training,
                instructorRes = R.drawable.faculty_aadhya,
                instructorName = "Aadhya & Core DSA Mentors",
                prerequisites = CoursePrerequisites(
                    level = "Semester Break / College Students",
                    duration = "4–6 Weeks Accelerated",
                    schedule = "Mon–Sat (Live Lab Sessions)",
                    language = "Hinglish",
                    classType = "Live Practical Labs + Hackathon Sprints",
                    highlights = listOf(
                        "Fast-track semester-break mastery of DSA + Full Stack/Python",
                        "48-hour weekend hackathon with live leaderboard & awards",
                        "College minor/major project report & SRS documentation",
                        "Verified Winter Training Certificate"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "MODULE 1", "Algorithmic Logic & DSA Sprint", "Two-pointers, sliding window, stacks, queues & hash maps.", listOf("Complexity Optimization", "Arrays, Strings & Hashing")),
                    ModuleItem(2, "MODULE 2", "Full Stack / Python Service Architecture", "MVC structuring, CRUD+Auth APIs & relational modeling.", listOf("Modular API Endpoints", "Database Persistence")),
                    ModuleItem(3, "MODULE 3", "Frontend Craft & Interactive State", "Responsive interfaces wired to live backend endpoints.", listOf("Interactive UI States", "Validation & Error Handling")),
                    ModuleItem(4, "MODULE 4", "48-Hour Winter Hackathon & Review", "Team build sprint followed by senior architecture audit.", listOf("Team Git Collaboration", "Live Product Pitch & Audit")),
                    ModuleItem(5, "MODULE 5", "Deployment, Docs & Certification", "Cloud deploy, technical SRS report & evaluation viva.", listOf("Live Cloud URL", "Technical Report & Viva"))
                )
            ),
            Course(
                id = "internship-training",
                codeName = "INTERNSHIP TRAINING",
                title = "Internship Training Program – Live Production & 1-on-1 Industry Mentorship",
                subtitle = "Bridge college to corporate engineering with structured Agile sprints, real Git pull requests, API testing, and verified internship offer & experience letters.",
                kicker = "INTERNSHIP TRAINING • LIVE PRODUCTION • EXPERIENCE LETTER",
                price = 4499,
                originalPrice = 9999,
                discountBadge = "55% OFF",
                duration = "3–6 Months",
                hours = "200+ Hours",
                modulesCount = "5 Industry Sprints",
                questionsCount = "Verified Experience Letter",
                tags = listOf("Internship", "Live Codebase", "Git PR Reviews", "Offer Letter"),
                weeksBadge = "16 Weeks",
                enrolledCount = "180+ Interns",
                isLive = true,
                isPopular = true,
                isComingSoon = false,
                statusText = "Open Now • Internship Cohort",
                posterRes = R.drawable.poster_internship,
                instructorRes = R.drawable.faculty_ishu_sharma,
                instructorName = "Ishu Sharma & Industry Mentors",
                prerequisites = CoursePrerequisites(
                    level = "Pre-Final Year, Final Year & Freshers",
                    duration = "12–24 Weeks (Flexible Track)",
                    schedule = "Mon–Fri Sprint Check-ins & Live Standups",
                    language = "English / Hinglish",
                    classType = "Real-Time Internship Simulation & Live Repo",
                    highlights = listOf(
                        "Official Internship Offer Letter & Experience Certificate",
                        "Real Agile sprints with PR reviews & CI/CD checks",
                        "Contribute to deployed web, AI & backend production modules",
                        "Letter of Recommendation (LOR) & direct referrals"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "SPRINT 1", "Engineering Onboarding & Agile Workflow", "Production repos, issue boards & branching conventions.", listOf("Offer Onboarding & Jira", "Lint & Environment Setup")),
                    ModuleItem(2, "SPRINT 2", "Frontend Feature & Component Engineering", "Accessible responsive UI modules with API loading states.", listOf("Reusable Component Kits", "Cross-Device Responsive QA")),
                    ModuleItem(3, "SPRINT 3", "Backend APIs, Auth & DB Integration", "Secure endpoints, Zod validation & indexed SQL queries.", listOf("REST Contracts & Zod", "Database Indexing")),
                    ModuleItem(4, "SPRINT 4", "Senior Code Reviews, Testing & Debugging", "Iterating on mentor PR comments & automated tests.", listOf("Addressing Code Review Diffs", "Unit Tests & Error Logging")),
                    ModuleItem(5, "SPRINT 5", "Production Release & Placement Prep", "Final release sign-off, Experience Letter, LOR & mocks.", listOf("Production Sign-off", "Resume Audit & Referrals"))
                )
            ),
            Course(
                id = "trading-mastery",
                codeName = "TRADING PRO",
                title = "Stock Market, Options & Algo Trading Mastery",
                subtitle = "Master institutional Price Action, Smart Money Concepts (SMC), Nifty/BankNifty Options F&O, TradingView Pine Script v5 & Python Broker API Algo Bots.",
                kicker = "PRICE ACTION • OPTIONS F&O • ALGO TRADING",
                price = 6499,
                originalPrice = 14999,
                discountBadge = "57% OFF",
                duration = "4 Months",
                hours = "150+ Hours",
                modulesCount = "6 Master Modules",
                questionsCount = "50+ Market Setups",
                tags = listOf("Price Action", "Options F&O", "Pine Script", "Algo Trading"),
                weeksBadge = "16 Weeks",
                enrolledCount = "140+ Traders",
                isLive = false,
                isPopular = true,
                isComingSoon = true,
                statusText = "Coming Soon • Pre-Booking Open",
                posterRes = R.drawable.poster_trading,
                instructorRes = R.drawable.rohit_portrait,
                instructorName = "Mr. Rohit Kashyap & Quant Trading Desk",
                prerequisites = CoursePrerequisites(
                    level = "Beginner to Pro Trader",
                    duration = "16 Weeks (4 Months)",
                    schedule = "Live Market Sessions (9:15 AM) & Evening Theory",
                    language = "Hinglish",
                    classType = "Live Market Trading + Algo Lab",
                    highlights = listOf(
                        "Candlestick Psychology & Institutional Price Action",
                        "Smart Money Concepts (SMC), Order Blocks & Liquidity Sweeps",
                        "Nifty/BankNifty Options Greeks, OI & Hedged Spreads",
                        "TradingView Pine Script v5 & Python Broker API Automation"
                    )
                ),
                modules = listOf(
                    ModuleItem(1, "MODULE 1", "Stock Market Foundations & Price Action", "NSE/BSE structure, candlesticks, multi-timeframe S/R & volume.", listOf("Market Structure (BOS/CHoCH)", "Multi-Timeframe Analysis")),
                    ModuleItem(2, "MODULE 2", "Smart Money Concepts (SMC)", "Order blocks, Fair Value Gaps (FVG) & institutional liquidity.", listOf("Accumulation & Distribution", "Intraday vs Swing Playbooks")),
                    ModuleItem(3, "MODULE 3", "Options Trading, Greeks & Option Chain", "Delta/Theta/Vega, PCR ratio, Max Pain & Iron Condors.", listOf("Managing Theta Decay & IV", "Hedged Option Spreads")),
                    ModuleItem(4, "MODULE 4", "TradingView Pine Script v5 Indicators", "Custom alerts, EMA/VWAP confluence & historical backtesting.", listOf("Non-Repainting Signal Logic", "Webhook Strategy Alerts")),
                    ModuleItem(5, "MODULE 5", "Python Algo Trading & Broker APIs", "Automate orders via Kite/Dhan/Angel APIs & WebSocket ticks.", listOf("Pandas Strategy Backtesting", "Flask/FastAPI Webhook Execution")),
                    ModuleItem(6, "MODULE 6", "Risk Management & Trading Psychology", "1% risk rule, position sizing, drawdown recovery & journals.", listOf("Position Sizing & Expectancy", "Controlling FOMO & Max Loss Rules"))
                )
            )
        )
    }

    fun findById(id: String?): Course =
        allCourses.firstOrNull { it.id == id } ?: allCourses.first()
}
