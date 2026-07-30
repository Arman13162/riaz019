package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PortfolioData
import com.example.ui.components.AnimatedSectionHeader
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassChip
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple

data class ChatMessage(
    val sender: String, // "user" or "ArmanGPT"
    val text: String
)

@Composable
fun AiScreen() {
    val scrollState = rememberScrollState()

    var userQuery by remember { mutableStateOf("") }
    val chatMessages = remember {
        mutableStateListOf(
            ChatMessage("ArmanGPT", "Greetings! I am ArmanGPT, Riaz Mahmud Arman's neural AI assistant. Ask me anything about Arman's projects, skills, vision, or contact details!")
        )
    }

    val quickPrompts = listOf(
        "Who is Riaz Mahmud Arman?",
        "What are Arman's top skills?",
        "Tell me about ArmanAI projects",
        "How can I contact Arman?",
        "What is Arman's vision?"
    )

    fun handleSend(query: String) {
        if (query.isBlank()) return
        chatMessages.add(ChatMessage("user", query))

        val reply = when {
            query.contains("who", ignoreCase = true) || query.contains("arman", ignoreCase = true) ->
                PortfolioData.BIOGRAPHY
            query.contains("skill", ignoreCase = true) ->
                "Arman specializes in App Development (Jetpack Compose & Kotlin), Web Development (React & Next.js), AI Technology (Gemini API & LLMs), UI/UX (iOS 26 Liquid Glass), and PUBG Gaming Content Creation!"
            query.contains("project", ignoreCase = true) || query.contains("ai", ignoreCase = true) ->
                "Arman's AI showcase includes ArmanGPT Assistant, Neural Code Synthesizer, Vision Glass AR Concept, and AI-driven PUBG Gaming Overlays."
            query.contains("contact", ignoreCase = true) || query.contains("phone", ignoreCase = true) ->
                "You can reach Riaz Mahmud Arman directly via Phone/WhatsApp: ${PortfolioData.PHONE} or Email: ${PortfolioData.EMAIL}."
            query.contains("vision", ignoreCase = true) || query.contains("goal", ignoreCase = true) ->
                PortfolioData.VISION
            else ->
                "Riaz Mahmud Arman is dedicated to digital innovation in AI, app development, and gaming! Feel free to explore the Projects section or reach out directly at ${PortfolioData.PHONE}."
        }

        chatMessages.add(ChatMessage("ArmanGPT", reply))
        userQuery = ""
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
            .padding(bottom = 100.dp)
    ) {
        AnimatedSectionHeader(
            title = "ArmanAI Ecosystem",
            subtitle = "Smart Matrix & Neural Concepts"
        )

        // Hero AI Brand Card
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            elevation = 12.dp,
            borderColor = NeonPurple,
            testTag = "ai_hero_card"
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                PortfolioData.GALLERY_ITEMS.find { it.id == "g2" }?.imageResId?.let { resId ->
                    Image(
                        painter = painterResource(id = resId),
                        contentDescription = "AI Banner",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Psychology,
                    contentDescription = null,
                    tint = NeonCyan,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = PortfolioData.AI_BRAND_NAME,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = NeonCyan
                        )
                    )
                    Text(
                        text = "Next-Gen Intelligent Companion",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Interactive Smart Assistant Chat Interface
        AnimatedSectionHeader(
            title = "ArmanGPT Interactive Assistant",
            subtitle = "Test Real AI Conversation"
        )

        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = NeonCyan
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                chatMessages.forEach { msg ->
                    val isBot = msg.sender == "ArmanGPT"
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isBot) Arrangement.Start else Arrangement.End
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 16.dp,
                                        topEnd = 16.dp,
                                        bottomStart = if (isBot) 2.dp else 16.dp,
                                        bottomEnd = if (isBot) 16.dp else 2.dp
                                    )
                                )
                                .background(
                                    if (isBot) Color(0x3000F0FF) else NeonPurple.copy(alpha = 0.5f)
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isBot) NeonCyan.copy(alpha = 0.5f) else NeonPink.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .padding(12.dp)
                                .fillMaxWidth(0.85f)
                        ) {
                            Column {
                                Text(
                                    text = msg.sender,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isBot) NeonCyan else NeonPink
                                    )
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Quick Prompt Pills
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(quickPrompts) { prompt ->
                    GlassChip(
                        text = prompt,
                        accentColor = NeonCyan,
                        onClick = { handleSend(prompt) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Input Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = userQuery,
                    onValueChange = { userQuery = it },
                    placeholder = { Text("Ask ArmanGPT...", fontSize = 12.sp, color = Color.Gray) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonCyan,
                        unfocusedBorderColor = Color(0x40FFFFFF),
                        focusedTextColor = MaterialTheme.colorScheme.onBackground,
                        unfocusedTextColor = MaterialTheme.colorScheme.onBackground
                    ),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Brush.horizontalGradient(listOf(NeonCyan, NeonPurple)))
                        .clickable { handleSend(userQuery) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // AI Projects Showcase
        AnimatedSectionHeader(
            title = "AI Project Showcase",
            subtitle = "Active AI Systems"
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            val aiProjects = PortfolioData.PROJECTS.filter { it.category == "AI Projects" || it.id == "p2" }
            aiProjects.forEach { proj ->
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.SmartToy,
                            contentDescription = null,
                            tint = NeonPurple,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = proj.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = proj.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Future AI Concepts
        AnimatedSectionHeader(
            title = "Future AI Concepts",
            subtitle = "Next-Gen Research Directions"
        )

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            listOf(
                "Autonomous Developer Swarms" to "Multi-agent systems executing full-stack software delivery.",
                "Glass HUD AI Overlay" to "Real-time spatial computing assistant for smart wearable glass.",
                "Neural Gaming Copilot" to "AI tactical analyzer for PUBG Mobile strategy and reflexes."
            ).forEach { (title, desc) ->
                Row(
                    modifier = Modifier.padding(vertical = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = NeonCyan,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeonCyan
                            )
                        )
                        Text(
                            text = desc,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}
