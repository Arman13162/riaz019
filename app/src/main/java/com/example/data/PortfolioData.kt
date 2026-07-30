package com.example.data

import com.example.R
import com.example.model.FavoriteCompany
import com.example.model.FavoriteCountry
import com.example.model.GalleryItem
import com.example.model.ProjectItem
import com.example.model.SkillItem

object PortfolioData {

    const val NAME = "Riaz Mahmud Arman"
    const val TAGLINE = "AI Enthusiast • App Developer • Web Designer • Gaming Creator"
    const val PHONE = "+8801932137405"
    const val EMAIL = "riazmahmudarman@gmail.com"
    const val LOCATION = "Dhaka, Bangladesh (Available Worldwide)"
    const val AI_BRAND_NAME = "ArmanAI / ArmanGPT"

    val BIOGRAPHY = "Riaz Mahmud Arman is a creative technology enthusiast focused on AI, app development, web design, gaming, and digital innovation. He loves creating modern digital experiences and exploring future technologies."

    val VISION = "To merge Artificial Intelligence, sleek UI design, and high-performance mobile engineering into next-generation digital products that empower human creativity."

    val FUTURE_GOALS = listOf(
        "Build scalable autonomous AI agents for daily developer productivity.",
        "Pioneer iOS 26 inspired Liquid Glass UI/UX design systems across mobile and web.",
        "Expand digital gaming creator presence in PUBG Mobile & Esports technology.",
        "Establish ArmanAI as a recognized brand in next-gen AI applications."
    )

    val TECH_JOURNEY = listOf(
        "2020" to "Started journey in web development and competitive mobile gaming.",
        "2021" to "Expanded into Native Android development with Kotlin & UI/UX prototyping.",
        "2023" to "Adopted Jetpack Compose & modern reactive MVVM app architectures.",
        "2024" to "Integrated Gemini AI models & LLM APIs to build ArmanGPT tools.",
        "2025" to "Pioneered Liquid Glass & Glassmorphism design systems for mobile.",
        "2026" to "Launched ArmanAI personal brand ecosystem & cross-platform portfolios."
    )

    val SKILLS = listOf(
        SkillItem(
            id = "sk_app",
            name = "App Development",
            category = "App Development",
            proficiency = 95,
            description = "Crafting high-performance Android & cross-platform mobile apps with Jetpack Compose & Kotlin.",
            tools = listOf("Kotlin", "Jetpack Compose", "Room", "Coroutines", "MVVM", "Clean Architecture")
        ),
        SkillItem(
            id = "sk_web",
            name = "Web Development",
            category = "Web Development",
            proficiency = 90,
            description = "Building fluid, responsive glassmorphic web apps and sleek portfolio interfaces.",
            tools = listOf("React", "Next.js", "Tailwind CSS", "TypeScript", "HTML5/CSS3", "WebGL")
        ),
        SkillItem(
            id = "sk_ai",
            name = "AI Technology",
            category = "AI Technology",
            proficiency = 92,
            description = "Leveraging Gemini API, LLMs, prompt engineering, and intelligent chatbot systems.",
            tools = listOf("ArmanGPT", "Gemini 1.5/2.0 API", "Prompt Engineering", "NLP", "AI Agents")
        ),
        SkillItem(
            id = "sk_ui",
            name = "UI/UX Design",
            category = "UI/UX Design",
            proficiency = 94,
            description = "Designing iOS 26 inspired Liquid Glass, glassmorphism, and modern dark-mode interfaces.",
            tools = listOf("Figma", "Glassmorphism", "Material 3", "Micro-animations", "Prototyping")
        ),
        SkillItem(
            id = "sk_innov",
            name = "Digital Innovation",
            category = "Digital Innovation",
            proficiency = 88,
            description = "Exploring smart automation, cloud services, RESTful APIs, and futuristic HUD concepts.",
            tools = listOf("REST APIs", "Firebase", "Git", "Cloud Services", "Automation Scripts")
        ),
        SkillItem(
            id = "sk_game",
            name = "Gaming & Content Creation",
            category = "Gaming & Content Creation",
            proficiency = 89,
            description = "PUBG Mobile tactical gameplay, creator profile, streaming overlay design, and video editing.",
            tools = listOf("PUBG Mobile", "OBS Studio", "CapCut / Premiere", "Esports Graphic Design")
        )
    )

    val PROJECTS = listOf(
        ProjectItem(
            id = "p1",
            title = "Arman Portfolio Glass",
            subtitle = "iOS 26 Liquid Glass Portfolio App",
            description = "A flagship personal portfolio mobile app built with Jetpack Compose featuring glassmorphism, dynamic animations, and multi-tab interactive showcases.",
            category = "Mobile Apps",
            techStack = listOf("Kotlin", "Jetpack Compose", "Material 3", "Liquid Glass UI"),
            imageResId = R.drawable.img_profile_avatar_1785403098416,
            isFeatured = true,
            metrics = "100% Kotlin • 60 FPS Smooth"
        ),
        ProjectItem(
            id = "p2",
            title = "ArmanGPT AI Assistant",
            subtitle = "Smart AI Companion & Neural Hub",
            description = "An intelligent conversational AI platform powered by Gemini API, designed for real-time code assistance, creative writing, and task planning.",
            category = "AI Projects",
            techStack = listOf("Gemini API", "ArmanAI Engine", "Kotlin Flow", "Room DB"),
            imageResId = R.drawable.img_ai_hero_1785403113901,
            isFeatured = true,
            metrics = "Sub-second AI response"
        ),
        ProjectItem(
            id = "p3",
            title = "PUBG Creator Tactical HUD",
            subtitle = "Gaming Companion & Esports Hub",
            description = "A tactical overlay utility for PUBG Mobile creators, featuring custom sensitivity calculators, tournament trackers, and stream overlays.",
            category = "Gaming Projects",
            techStack = listOf("Android SDK", "Jetpack Compose", "Canvas Graphics", "OBS Integration"),
            imageResId = R.drawable.img_gaming_hero_1785403127663,
            isFeatured = true,
            metrics = "10k+ Gamers Reached"
        ),
        ProjectItem(
            id = "p4",
            title = "Arman Studio Web Portal",
            subtitle = "Glassmorphic Web Experience",
            description = "A futuristic web portfolio and studio showcase built with Next.js and Tailwind CSS featuring interactive 3D elements and dark mode aesthetics.",
            category = "Websites",
            techStack = listOf("Next.js", "React", "Tailwind CSS", "Framer Motion"),
            isFeatured = false,
            metrics = "100/100 Lighthouse Speed"
        ),
        ProjectItem(
            id = "p5",
            title = "Neural Vision Glass AI",
            subtitle = "Future AR Glass Concept",
            description = "A conceptual spatial computing interface for smart glasses that provides real-time object recognition and HUD notifications.",
            category = "Future Projects",
            techStack = listOf("AR Core", "Computer Vision", "Spatial Design", "ArmanAI"),
            isFeatured = true,
            metrics = "Next-Gen Concept"
        ),
        ProjectItem(
            id = "p6",
            title = "Cyber Pulse Music Player",
            subtitle = "Futuristic Audio Synthesizer",
            description = "An audio player with real-time audio visualizers, ambient neon glass controls, and equalizer presets.",
            category = "Mobile Apps",
            techStack = listOf("ExoPlayer", "Compose Canvas", "Audio FX", "Kotlin"),
            isFeatured = false,
            metrics = "Lossless Audio"
        )
    )

    val FAVORITE_COUNTRIES = listOf(
        FavoriteCountry(
            name = "Japan",
            flag = "🇯🇵",
            code = "JPN",
            description = "Global hub of futuristic technology, robotics, gaming culture, and serene traditional architecture.",
            keyHighlight = "Tech & Anime Capital"
        ),
        FavoriteCountry(
            name = "China",
            flag = "🇨🇳",
            code = "CHN",
            description = "Powerhouse of hardware innovation, high-speed rail networks, smart ecosystems, and gaming giants.",
            keyHighlight = "Hardware & Innovation Center"
        ),
        FavoriteCountry(
            name = "Germany",
            flag = "🇩🇪",
            code = "DEU",
            description = "Pioneer in precision engineering, clean technology, automotive mastery, and software quality.",
            keyHighlight = "Engineering Excellence"
        ),
        FavoriteCountry(
            name = "Saudi Arabia",
            flag = "🇸🇦",
            code = "SAU",
            description = "Driving Vision 2030, NEOM futuristic mega-city projects, and massive digital infrastructure growth.",
            keyHighlight = "Futuristic Vision 2030"
        ),
        FavoriteCountry(
            name = "Russia",
            flag = "🇷🇺",
            code = "RUS",
            description = "Renowned for cybersecurity expertise, deep mathematical talent, space technology, and winter digital hubs.",
            keyHighlight = "Cybersecurity & Science"
        ),
        FavoriteCountry(
            name = "Iran",
            flag = "🇮🇷",
            code = "IRN",
            description = "Famous for rich ancient Persian heritage, outstanding STEM talent, intricate design art, and hospitality.",
            keyHighlight = "Heritage & STEM Talent"
        )
    )

    val FAVORITE_COMPANIES = listOf(
        FavoriteCompany(
            name = "Tencent",
            category = "Tech Giant",
            description = "The world's largest interactive entertainment and technology enterprise.",
            tag = "Tech & Internet Leader"
        ),
        FavoriteCompany(
            name = "Tencent Games",
            category = "Gaming",
            description = "Global leader in mobile gaming development, esports, and publishing.",
            tag = "Global Gaming Pioneer"
        ),
        FavoriteCompany(
            name = "Level Infinite",
            category = "Gaming Publisher",
            description = "Next-generation gaming brand dedicated to delivering high-quality experiences worldwide.",
            tag = "Esports & Games"
        ),
        FavoriteCompany(
            name = "Xiaomi",
            category = "Hardware & IoT",
            description = "Innovative Chinese hardware giant crafting smart ecosystems, phones, and futuristic gadgets.",
            tag = "Smart Ecosystem Innovator",
            isChinese = true
        ),
        FavoriteCompany(
            name = "Apple",
            category = "Consumer Electronics",
            description = "Master of premium hardware design, iOS UI aesthetics, and smooth user experience.",
            tag = "iOS & Design Standard"
        ),
        FavoriteCompany(
            name = "RedMagic",
            category = "Gaming Hardware",
            description = "Pioneering gaming smartphone brand with built-in cooling fans and RGB aesthetics.",
            tag = "Ultimate Gaming Phone"
        ),
        FavoriteCompany(
            name = "Google",
            category = "AI & OS",
            description = "Creator of Android, search infrastructure, and world-class Gemini AI models.",
            tag = "AI & Android Pioneer"
        ),
        FavoriteCompany(
            name = "Microsoft",
            category = "Software & Cloud",
            description = "Powering cloud computing, Windows OS, developer tooling, and Xbox gaming.",
            tag = "Cloud & Dev Ecosystem"
        ),
        FavoriteCompany(
            name = "NVIDIA",
            category = "AI Hardware",
            description = "Unrivaled leader in AI compute GPUs, ray tracing graphics, and deep learning acceleration.",
            tag = "AI Compute Powerhouse"
        ),
        FavoriteCompany(
            name = "Samsung",
            category = "Electronics",
            description = "Global leader in OLED displays, mobile hardware innovation, and semiconductor technology.",
            tag = "Display & Hardware Leader"
        )
    )

    val GALLERY_ITEMS = listOf(
        GalleryItem(
            id = "g1",
            title = "Riaz Mahmud Arman - Profile",
            category = "Profile Images",
            caption = "Creative technology enthusiast exploring future AI and mobile design.",
            imageResId = R.drawable.img_profile_avatar_1785403098416
        ),
        GalleryItem(
            id = "g2",
            title = "ArmanAI / ArmanGPT Matrix",
            category = "Project Screenshots",
            caption = "ArmanGPT neural matrix interface with real-time AI reasoning.",
            imageResId = R.drawable.img_ai_hero_1785403113901
        ),
        GalleryItem(
            id = "g3",
            title = "PUBG Creator Tactical Arena",
            category = "Design Showcase",
            caption = "Cyberpunk esports gaming profile and tactical overlay design.",
            imageResId = R.drawable.img_gaming_hero_1785403127663
        ),
        GalleryItem(
            id = "g4",
            title = "Liquid Glass Monogram RMA",
            category = "Design Showcase",
            caption = "iOS 26 Liquid Glass 3D monogram logo design for Riaz Mahmud Arman.",
            imageResId = R.drawable.img_app_icon_1785403085966
        )
    )
}
