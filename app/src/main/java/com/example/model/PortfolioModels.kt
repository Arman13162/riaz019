package com.example.model

import androidx.compose.ui.graphics.vector.ImageVector

data class ProjectItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val category: String, // "Mobile Apps", "Websites", "AI Projects", "Gaming Projects", "Future Projects"
    val techStack: List<String>,
    val imageResId: Int? = null,
    val isFeatured: Boolean = false,
    val metrics: String? = null
)

data class SkillItem(
    val id: String,
    val name: String,
    val category: String, // "App Development", "Web Development", "AI Technology", "UI/UX Design", "Digital Innovation", "Gaming & Content Creation"
    val proficiency: Int, // 0..100
    val description: String,
    val tools: List<String>
)

data class FavoriteCountry(
    val name: String,
    val flag: String,
    val code: String,
    val description: String,
    val keyHighlight: String
)

data class FavoriteCompany(
    val name: String,
    val category: String,
    val description: String,
    val tag: String,
    val isChinese: Boolean = false
)

data class GalleryItem(
    val id: String,
    val title: String,
    val category: String, // "Project Screenshots", "Profile Images", "Design Showcase"
    val caption: String,
    val imageResId: Int? = null
)
