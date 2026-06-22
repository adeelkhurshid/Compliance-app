package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.*
import java.text.SimpleDateFormat
import java.util.*

// --- Palette & Aesthetic Tokens ---
object CompliAITheme {
    val DarkSlate = Color(0xFF21005D)
    val SlateGray = Color(0xFF1D1B1E)
    val TechBlue = Color(0xFF6750A4)
    val TextDark = Color(0xFF1D1B1E)
    val TextMuted = Color(0xFF49454F)
    val EmeraldSuccess = Color(0xFF10B981)
    val WarningOrange = Color(0xFFF59E0B)
    val CriticalRed = Color(0xFFB3261E)
    val BgLight = Color(0xFFFDF8F6)
    val CardBg = Color(0xFFFEF7FF)
    val BorderColor = Color(0xFFCAC4D0)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompliAIMainAppScreen(viewModel: CompliAIViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val profile by viewModel.profile.collectAsState()

    Scaffold(
        topBar = {
            if (currentScreen != AppScreen.LANDING && currentScreen != AppScreen.ONBOARDING) {
                CenterAlignedTopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(CompliAITheme.TechBlue, shape = RoundedCornerShape(8.dp))
                                    .align(Alignment.CenterVertically),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Shield logo",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "CompliAI",
                                fontWeight = FontWeight.Bold,
                                color = CompliAITheme.DarkSlate,
                                fontSize = 20.sp
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = CompliAITheme.CardBg,
                        titleContentColor = CompliAITheme.DarkSlate
                    ),
                    navigationIcon = {
                        IconButton(onClick = { viewModel.navigateToScreen(AppScreen.DASHBOARD) }) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Home shortcut",
                                tint = CompliAITheme.TechBlue
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* Simulated Settings */ }) {
                            Box(contentAlignment = Alignment.TopEnd) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Settings",
                                    tint = CompliAITheme.TextMuted
                                )
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(CompliAITheme.CriticalRed, CircleShape)
                                        .border(1.dp, Color.White, CircleShape)
                                )
                            }
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (currentScreen != AppScreen.LANDING && currentScreen != AppScreen.ONBOARDING) {
                NavigationBar(
                    containerColor = Color(0xFFF3EDF7),
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        selected = currentScreen == AppScreen.DASHBOARD,
                        onClick = { viewModel.navigateToScreen(AppScreen.DASHBOARD) },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Dashboard") },
                        label = { Text("Home", fontWeight = if (currentScreen == AppScreen.DASHBOARD) FontWeight.Bold else FontWeight.Medium) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF21005D),
                            selectedTextColor = Color(0xFF21005D),
                            indicatorColor = Color(0xFFEADDFF),
                            unselectedIconColor = CompliAITheme.TextMuted.copy(alpha = 0.60f),
                            unselectedTextColor = CompliAITheme.TextMuted.copy(alpha = 0.60f)
                        )
                    )
                    NavigationBarItem(
                        selected = currentScreen == AppScreen.MONITOR,
                        onClick = { viewModel.navigateToScreen(AppScreen.MONITOR) },
                        icon = { Icon(Icons.Default.Warning, contentDescription = "Monitor") },
                        label = { Text("Monitor", fontWeight = if (currentScreen == AppScreen.MONITOR) FontWeight.Bold else FontWeight.Medium) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF21005D),
                            selectedTextColor = Color(0xFF21005D),
                            indicatorColor = Color(0xFFEADDFF),
                            unselectedIconColor = CompliAITheme.TextMuted.copy(alpha = 0.60f),
                            unselectedTextColor = CompliAITheme.TextMuted.copy(alpha = 0.60f)
                        )
                    )
                    NavigationBarItem(
                        selected = currentScreen == AppScreen.CHECKLIST,
                        onClick = { viewModel.navigateToScreen(AppScreen.CHECKLIST) },
                        icon = { Icon(Icons.Default.List, contentDescription = "Checklists") },
                        label = { Text("Checklist", fontWeight = if (currentScreen == AppScreen.CHECKLIST) FontWeight.Bold else FontWeight.Medium) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF21005D),
                            selectedTextColor = Color(0xFF21005D),
                            indicatorColor = Color(0xFFEADDFF),
                            unselectedIconColor = CompliAITheme.TextMuted.copy(alpha = 0.60f),
                            unselectedTextColor = CompliAITheme.TextMuted.copy(alpha = 0.60f)
                        )
                    )
                    NavigationBarItem(
                        selected = currentScreen == AppScreen.CHAT,
                        onClick = { viewModel.navigateToScreen(AppScreen.CHAT) },
                        icon = { Icon(Icons.Default.Send, contentDescription = "AI Chat") },
                        label = { Text("AI Chat", fontWeight = if (currentScreen == AppScreen.CHAT) FontWeight.Bold else FontWeight.Medium) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF21005D),
                            selectedTextColor = Color(0xFF21005D),
                            indicatorColor = Color(0xFFEADDFF),
                            unselectedIconColor = CompliAITheme.TextMuted.copy(alpha = 0.60f),
                            unselectedTextColor = CompliAITheme.TextMuted.copy(alpha = 0.60f)
                        )
                    )
                    NavigationBarItem(
                        selected = currentScreen == AppScreen.REPORTS,
                        onClick = { viewModel.navigateToScreen(AppScreen.REPORTS) },
                        icon = { Icon(Icons.Default.Info, contentDescription = "Reports") },
                        label = { Text("Reports", fontWeight = if (currentScreen == AppScreen.REPORTS) FontWeight.Bold else FontWeight.Medium) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF21005D),
                            selectedTextColor = Color(0xFF21005D),
                            indicatorColor = Color(0xFFEADDFF),
                            unselectedIconColor = CompliAITheme.TextMuted.copy(alpha = 0.60f),
                            unselectedTextColor = CompliAITheme.TextMuted.copy(alpha = 0.60f)
                        )
                    )
                }
            }
        },
        containerColor = CompliAITheme.BgLight
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                AppScreen.LANDING -> LandingMarketingScreen(viewModel)
                AppScreen.ONBOARDING -> OnboardingWizardScreen(viewModel)
                AppScreen.DASHBOARD -> DashboardScreen(viewModel)
                AppScreen.MONITOR -> RegulationMonitorScreen(viewModel)
                AppScreen.CHECKLIST -> ChecklistScreen(viewModel)
                AppScreen.CHAT -> ChatAdvisorScreen(viewModel)
                AppScreen.REPORTS -> ReportsScreen(viewModel)
            }
        }
    }
}

// ============================================================================
// SCREEN 1: LANDING/MARKETING PAGE
// ============================================================================
@Composable
fun LandingMarketingScreen(viewModel: CompliAIViewModel) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Branding Logo Row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(CompliAITheme.TechBlue, shape = RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Shield logo",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                "CompliAI",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = CompliAITheme.DarkSlate
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Badge pill
        Box(
            modifier = Modifier
                .background(CompliAITheme.TechBlue.copy(alpha = 0.1f), RoundedCornerShape(100.dp))
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            Text(
                "AI-Powered Compliance for SMBs",
                color = CompliAITheme.TechBlue,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Large display slogan heading
        Text(
            text = "Compliance\nshouldn't require\na law degree.",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            lineHeight = 40.sp,
            textAlign = TextAlign.Center,
            color = CompliAITheme.DarkSlate
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Subtext description
        Text(
            text = "Stay Compliant. Stay Focused. Stay Small. We handle the complex regulatory landscape so you can focus on building what matters.",
            fontSize = 15.sp,
            color = CompliAITheme.TextMuted,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Main CTA buttons
        Button(
            onClick = { viewModel.startOnboarding() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("start_free_trial"),
            colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.TechBlue),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Start Free Trial", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { viewModel.startOnboarding() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("watch_demo"),
            border = BorderStroke(1.5.dp, CompliAITheme.TechBlue.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Watch Demo", color = CompliAITheme.TechBlue, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Premium Mock Card Visual (Mimics the image checklist view mockup container)
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Compliance Score", fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate, fontSize = 16.sp)
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .drawBehind {
                                drawArc(
                                    color = Color(0xFFE2E8F0),
                                    startAngle = -90f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    style = Stroke(width = 4.dp.toPx())
                                )
                                drawArc(
                                    color = CompliAITheme.EmeraldSuccess,
                                    startAngle = -90f,
                                    sweepAngle = 360f * 0.82f,
                                    useCenter = false,
                                    style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("82%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.EmeraldSuccess)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Item 1
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CompliAITheme.BgLight, RoundedCornerShape(8.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Shield",
                        tint = CompliAITheme.TechBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("GDPR Audit", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = CompliAITheme.DarkSlate)
                        Text("Last checked 2h ago", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                    }
                    Text("PASS", color = CompliAITheme.EmeraldSuccess, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Item 2
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CompliAITheme.BgLight, RoundedCornerShape(8.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Shield",
                        tint = CompliAITheme.WarningOrange,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Data Privacy Act", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = CompliAITheme.DarkSlate)
                        LinearProgressIndicator(
                            progress = { 0.6f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp)
                                .height(4.dp),
                            color = CompliAITheme.TechBlue,
                            trackColor = Color(0xFFE2E8F0)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Item 3
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CompliAITheme.BgLight, RoundedCornerShape(8.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Warning",
                        tint = CompliAITheme.CriticalRed,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "2 security patches required",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = CompliAITheme.DarkSlate,
                        modifier = Modifier.weight(1f)
                    )
                    Text("Fix now", color = CompliAITheme.TechBlue, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Feature overview headers
        Text(
            text = "Simplified Authority",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = CompliAITheme.DarkSlate
        )
        Text(
            text = "Traditional compliance tools are built for lawyers. CompliAI is built for builders.",
            fontSize = 14.sp,
            color = CompliAITheme.TextMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp, bottom = 24.dp)
        )

        // Mini Feature cards
        FeaturePromoRow(
            icon = Icons.Default.Home, // Replaceable
            title = "Plain English Reports",
            desc = "We translate complex legal requirements into actionable, plain-English task lists. No jargon, no confusion, just clear steps to compliance."
        )
        FeaturePromoRow(
            icon = Icons.Default.Home,
            title = "AI-Driven Monitoring",
            desc = "Our engine monitors regulatory changes 24/7. When a law changes that affects your specific business model, you're the first to know."
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Pricing card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = CompliAITheme.BgLight),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, CompliAITheme.TechBlue.copy(alpha = 0.2f))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "FOUNDER'S CHOICE",
                    color = CompliAITheme.TechBlue,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 11.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text("$", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate, modifier = Modifier.padding(bottom = 6.dp))
                    Text("49", fontSize = 48.sp, fontWeight = FontWeight.ExtraBold, color = CompliAITheme.DarkSlate)
                    Text("/mo", fontSize = 16.sp, color = CompliAITheme.TextMuted, modifier = Modifier.padding(bottom = 8.dp))
                }
                Text("Everything you need to stay compliant.", color = CompliAITheme.TextMuted, fontSize = 13.sp)

                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFE2E8F0))

                PricingListItem("AI Regulatory Monitoring")
                PricingListItem("Plain-English Task Lists")
                PricingListItem("Real-time Health Dashboard")
                PricingListItem("24/7 Security Alerts")

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { viewModel.startOnboarding() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.DarkSlate),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Get Started Now", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Footer elements
        Text("© 2026 CompliAI Inc. • All rights reserved.", fontSize = 11.sp, color = CompliAITheme.TextMuted)
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun FeaturePromoRow(icon: ImageVector, title: String, desc: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .background(CompliAITheme.BgLight, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(CompliAITheme.TechBlue.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = title, tint = CompliAITheme.TechBlue, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(title, fontWeight = FontWeight.ExtraBold, color = CompliAITheme.DarkSlate, fontSize = 15.sp)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(desc, fontSize = 13.sp, color = CompliAITheme.TextMuted, lineHeight = 18.sp)
    }
}

@Composable
fun PricingListItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Check,
            contentDescription = "Check",
            tint = CompliAITheme.EmeraldSuccess,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, fontSize = 13.sp, color = CompliAITheme.DarkSlate)
    }
}

// ============================================================================
// SCREEN 2: B2B WIZARD ONBOARDING
// ============================================================================
@Composable
fun OnboardingWizardScreen(viewModel: CompliAIViewModel) {
    val step by viewModel.onboardingStep.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CompliAITheme.BgLight)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Step progress header indicators
        if (step != OnboardingStep.LOADING) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.prevOnboardingStep() }) {
                    Icon(imageVector = Icons.Default.Info, contentDescription = "Back") // back helper
                }
                Text(
                    text = when (step) {
                        OnboardingStep.WELCOME -> "Begin"
                        OnboardingStep.STEP_1 -> "Step 1 of 3: Company"
                        OnboardingStep.STEP_2 -> "Step 2 of 3: Scale"
                        OnboardingStep.STEP_3 -> "Step 3 of 3: Scope"
                        OnboardingStep.RESULTS -> "Scan Completed"
                        else -> ""
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = CompliAITheme.TechBlue
                )
                TextButton(onClick = { viewModel.navigateToScreen(AppScreen.LANDING) }) {
                    Text("Exit", color = CompliAITheme.TextMuted)
                }
            }

            // Simple progress bar
            val progressFactor = when (step) {
                OnboardingStep.WELCOME -> 0.05f
                OnboardingStep.STEP_1 -> 0.33f
                OnboardingStep.STEP_2 -> 0.66f
                OnboardingStep.STEP_3 -> 0.90f
                else -> 1f
            }
            LinearProgressIndicator(
                progress = { progressFactor },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = CompliAITheme.TechBlue,
                trackColor = Color(0xFFE2E8F0)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.TopCenter) {
            when (step) {
                OnboardingStep.WELCOME -> OnboardingWelcomeView(viewModel)
                OnboardingStep.STEP_1 -> OnboardingStep1View(viewModel)
                OnboardingStep.STEP_2 -> OnboardingStep2View(viewModel)
                OnboardingStep.STEP_3 -> OnboardingStep3View(viewModel)
                OnboardingStep.LOADING -> OnboardingLoadingView(viewModel)
                OnboardingStep.RESULTS -> OnboardingResultsView(viewModel)
            }
        }

        // Navigation bottom controls
        if (step != OnboardingStep.LOADING) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (step != OnboardingStep.WELCOME && step != OnboardingStep.RESULTS) {
                    OutlinedButton(
                        onClick = { viewModel.prevOnboardingStep() },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Back", color = CompliAITheme.TextMuted)
                    }
                }
                Button(
                    onClick = { viewModel.nextOnboardingStep() },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("onboarding_continue_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.TechBlue),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = if (step == OnboardingStep.STEP_3) "Run AI Scan" else if (step == OnboardingStep.RESULTS) "Open Dashboard" else "Continue",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun OnboardingWelcomeView(viewModel: CompliAIViewModel) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.verticalScroll(rememberScrollState())) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(CompliAITheme.TechBlue.copy(alpha = 0.1f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = Icons.Default.Check, contentDescription = "Shield logo", tint = CompliAITheme.TechBlue, modifier = Modifier.size(42.dp))
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            "Welcome to CompliAI",
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = CompliAITheme.DarkSlate,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            "Let's configure your 5-minute automated compliance scan. Our AI Copilot will build matching checklists and regulatory monitoring dashboards tailored specifically for your small business constraints.",
            fontSize = 14.sp,
            color = CompliAITheme.TextMuted,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Composable
fun OnboardingStep1View(viewModel: CompliAIViewModel) {
    val compName by viewModel.companyName.collectAsState()
    val ind by viewModel.industry.collectAsState()
    val yr by viewModel.foundingYear.collectAsState()

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("Profile Setup", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
        Text("Tell us a few general details about your company.", fontSize = 13.sp, color = CompliAITheme.TextMuted)
        Spacer(modifier = Modifier.height(20.dp))

        Text("Company Name", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
        OutlinedTextField(
            value = compName,
            onValueChange = { viewModel.companyName.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            shape = RoundedCornerShape(8.dp),
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = CompliAITheme.TechBlue,
                unfocusedBorderColor = Color(0xFFCBD5E1)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Industry sector (e.g. Fintech, Healthcare, E-Commerce, Retail)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
        OutlinedTextField(
            value = ind,
            onValueChange = { viewModel.industry.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            shape = RoundedCornerShape(8.dp),
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = CompliAITheme.TechBlue,
                unfocusedBorderColor = Color(0xFFCBD5E1)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Founding Year", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
        OutlinedTextField(
            value = yr,
            onValueChange = { viewModel.foundingYear.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            shape = RoundedCornerShape(8.dp),
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = CompliAITheme.TechBlue,
                unfocusedBorderColor = Color(0xFFCBD5E1)
            )
        )
    }
}

@Composable
fun OnboardingStep2View(viewModel: CompliAIViewModel) {
    val loc by viewModel.stateCountry.collectAsState()
    val employees by viewModel.employeeCount.collectAsState()

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("Scale & Location", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
        Text("Compliance boundaries depend directly on headquarters and count size.", fontSize = 13.sp, color = CompliAITheme.TextMuted)
        Spacer(modifier = Modifier.height(20.dp))

        Text("Primary Jurisdiction (State / Country)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
        OutlinedTextField(
            value = loc,
            onValueChange = { viewModel.stateCountry.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            shape = RoundedCornerShape(8.dp),
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = CompliAITheme.TechBlue,
                unfocusedBorderColor = Color(0xFFCBD5E1)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Employee Count: $employees", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
        Slider(
            value = employees.toFloatOrNull() ?: 10f,
            onValueChange = { viewModel.employeeCount.value = it.toInt().toString() },
            valueRange = 1f..100f,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = CompliAITheme.TechBlue,
                activeTrackColor = CompliAITheme.TechBlue
            )
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("1 team member", fontSize = 11.sp, color = CompliAITheme.TextMuted)
            Text("100 staff", fontSize = 11.sp, color = CompliAITheme.TextMuted)
        }
    }
}

@Composable
fun OnboardingStep3View(viewModel: CompliAIViewModel) {
    val rev by viewModel.revenueRange.collectAsState()
    val tools by viewModel.currentTools.collectAsState()

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("Compliance Scope", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
        Text("Determine secondary fiscal thresholds and integration mappings.", fontSize = 13.sp, color = CompliAITheme.TextMuted)
        Spacer(modifier = Modifier.height(20.dp))

        Text("Annual Revenue Range", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
        val revenueOptions = listOf("Under \$100K", "\$100K - \$1M", "\$1M - \$5M", "Above \$5M")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            revenueOptions.forEach { option ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            if (rev == option) CompliAITheme.TechBlue else Color.White,
                            RoundedCornerShape(8.dp)
                        )
                        .border(1.dp, if (rev == option) CompliAITheme.TechBlue else Color(0xFFCBD5E1), RoundedCornerShape(8.dp))
                        .clickable { viewModel.revenueRange.value = option }
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        option,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (rev == option) Color.White else CompliAITheme.DarkSlate,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Current bookkeeping / collaboration systems (separated by commas)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
        OutlinedTextField(
            value = tools,
            onValueChange = { viewModel.currentTools.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            shape = RoundedCornerShape(8.dp),
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = CompliAITheme.TechBlue,
                unfocusedBorderColor = Color(0xFFCBD5E1)
            )
        )
    }
}

@Composable
fun OnboardingLoadingView(viewModel: CompliAIViewModel) {
    val msg by viewModel.scanMessage.collectAsState()
    val progress by viewModel.scanProgress.collectAsState()

    val infiniteTransition = rememberInfiniteTransition()
    val rot by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Glowing spinning progress circle
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color.White, CircleShape)
                .drawBehind {
                    drawArc(
                        color = Color(0xFFE2E8F0),
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = 6.dp.toPx())
                    )
                    drawArc(
                        color = CompliAITheme.TechBlue,
                        startAngle = rot,
                        sweepAngle = 100f,
                        useCenter = false,
                        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(CompliAITheme.TechBlue.copy(alpha = 0.08f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Shield checking",
                    tint = CompliAITheme.TechBlue,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            "Running CompliAI Scan...",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = CompliAITheme.DarkSlate
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Large display details message
        Text(
            text = msg,
            fontSize = 13.sp,
            color = CompliAITheme.TextMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Progress bar status
        Column(modifier = Modifier.padding(horizontal = 48.dp)) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = CompliAITheme.TechBlue,
                trackColor = Color(0xFFE2E8F0)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Text("${(progress * 100).toInt()}%", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TechBlue)
            }
        }
    }
}

@Composable
fun OnboardingResultsView(viewModel: CompliAIViewModel) {
    val company by viewModel.companyName.collectAsState()
    val industryVal by viewModel.industry.collectAsState()
    val scopeVal by viewModel.stateCountry.collectAsState()
    val countState by viewModel.employeeCount.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(CompliAITheme.EmeraldSuccess.copy(alpha = 0.12f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = Icons.Default.Check, contentDescription = "Approved", tint = CompliAITheme.EmeraldSuccess, modifier = Modifier.size(28.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Scan Results Summary",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = CompliAITheme.DarkSlate
        )
        Text(
            "Initial risk baseline successfully generated.",
            fontSize = 13.sp,
            color = CompliAITheme.TextMuted,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        // High contrast Score card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Compliance Health Score", fontSize = 12.sp, color = CompliAITheme.TextMuted, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))

                val initialScoreVal = if (countState.toIntOrNull() ?: 12 > 15) 74 else 85

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "$initialScoreVal",
                        fontSize = 56.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (initialScoreVal > 80) CompliAITheme.EmeraldSuccess else CompliAITheme.WarningOrange
                    )
                    Text("/100", fontSize = 16.sp, color = CompliAITheme.TextMuted, modifier = Modifier.padding(top = 22.dp))
                }

                Spacer(modifier = Modifier.height(4.dp))

                Box(
                    modifier = Modifier
                        .background(
                            if (initialScoreVal > 80) CompliAITheme.EmeraldSuccess.copy(alpha = 0.12f) else CompliAITheme.WarningOrange.copy(alpha = 0.12f),
                            RoundedCornerShape(100.dp)
                        )
                        .padding(horizontal = 14.dp, vertical = 4.dp)
                ) {
                    Text(
                        if (initialScoreVal > 80) "SECURE POSTURE" else "VULNERABILITY WARNING",
                        color = if (initialScoreVal > 80) CompliAITheme.EmeraldSuccess else CompliAITheme.WarningOrange,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Highlight gaps Identified Info
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = CompliAITheme.BgLight),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFFCBD5E1))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Identified Action Areas:", fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))

                GapRow("GDPR Cookies Consent Banner", "Medium priority • Missing banner in $scopeVal")
                GapRow("Overtime Threshold Verifications", "High priority • Required for $countState staff")
                GapRow("Cybersecurity Patch Deployment", "Emergency patch • Essential for $industryVal tools")
            }
        }
    }
}

@Composable
fun GapRow(title: String, desc: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = Icons.Default.Warning, contentDescription = "Gap", tint = CompliAITheme.WarningOrange, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = CompliAITheme.DarkSlate)
            Text(desc, fontSize = 11.sp, color = CompliAITheme.TextMuted)
        }
    }
}

// ============================================================================
// SCREEN 3: CORE COMPLIANCE DASHBOARD
// ============================================================================
@Composable
fun DashboardScreen(viewModel: CompliAIViewModel) {
    val prof by viewModel.profile.collectAsState()
    val alertList by viewModel.alerts.collectAsState()
    val checklist by viewModel.checklistItems.collectAsState()

    val totalTasks = checklist.size
    val pendingTasks = checklist.filter { it.status == "todo" || it.status == "in_progress" }.size
    val criticalAlerts = alertList.filter { it.riskLevel == "Critical" && !it.isResolved }.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CompliAITheme.BgLight)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // 0. Header section (from B2B Mockup styling guidelines)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "CompliAI",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = CompliAITheme.TechBlue
                )
                Text(
                    text = "${prof?.companyName ?: "Sarah's E-commerce"} • Q4 2026",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = CompliAITheme.TextMuted
                )
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFEADDFF), CircleShape)
                    .border(1.dp, Color(0xFFD0BCFF), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = (prof?.companyName ?: "S").take(1).uppercase(Locale.ROOT),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF21005D),
                    fontSize = 15.sp
                )
            }
        }

        // 1. Health score card
        Card(
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, CompliAITheme.BorderColor),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF7FF)),
            shape = RoundedCornerShape(28.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val score = prof?.currentScore ?: 84

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Compliance Health Score", fontWeight = FontWeight.Bold, color = CompliAITheme.TextDark, fontSize = 15.sp)
                    Icon(imageVector = Icons.Default.Check, contentDescription = "Security verified", tint = CompliAITheme.TechBlue)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Score dial selector (SVG visual reconstruction)
                Box(
                    modifier = Modifier
                        .size(130.dp)
                        .drawBehind {
                            drawArc(
                                color = Color(0xFFE7E0EC),
                                startAngle = -90f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = 8.dp.toPx())
                            )
                            drawArc(
                                color = CompliAITheme.TechBlue,
                                startAngle = -90f,
                                sweepAngle = 360f * (score / 100f),
                                useCenter = false,
                                style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$score", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold, color = CompliAITheme.TextDark)
                        Text(
                            text = "HEALTH SCORE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = CompliAITheme.TextMuted
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .background(Color(0xFFF3EDF7), RoundedCornerShape(100.dp))
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(if (score > 80) Color(0xFF10B981) else Color(0xFFF59E0B), CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "Overall Status: ${if (score > 80) "Good" else "Attention Required"}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = CompliAITheme.TextMuted
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 2. Stats row cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                border = BorderStroke(1.dp, CompliAITheme.BorderColor),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("TASKS DUE THIS WEEK", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (pendingTasks < 10) "0$pendingTasks" else "$pendingTasks",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = CompliAITheme.TextDark
                    )
                    if (criticalAlerts > 0) {
                        Text("$criticalAlerts Critical Alerts", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.CriticalRed)
                    } else {
                        Text("All safe", fontSize = 11.sp, color = CompliAITheme.EmeraldSuccess)
                    }
                }
            }
            Card(
                modifier = Modifier.weight(1f),
                border = BorderStroke(1.dp, CompliAITheme.BorderColor),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("PENDING REPORTS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "02",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = CompliAITheme.TextDark
                    )
                    Text("System ready", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 3. Business Profile SUMMARY CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, CompliAITheme.BorderColor),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(CompliAITheme.TechBlue.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.Person, contentDescription = "Company profile", tint = CompliAITheme.TechBlue, modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(prof?.companyName ?: "Setup Company", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = CompliAITheme.DarkSlate)
                        Text("${prof?.employeeCount ?: 12} Employees • ${prof?.revenueRange ?: "Starter"} • $15m Range", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Current Industry:", fontSize = 10.sp, color = CompliAITheme.TextMuted, fontWeight = FontWeight.Bold)
                        Text(prof?.industry ?: "Fintech", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Jurisdiction State:", fontSize = 10.sp, color = CompliAITheme.TextMuted, fontWeight = FontWeight.Bold)
                        Text(prof?.stateCountry ?: "US-CA", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 4. Quick Module shortcuts buttons row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ModuleShortcutButton("Monitor", Icons.Default.Home, Modifier.weight(1f)) { viewModel.navigateToScreen(AppScreen.MONITOR) }
            ModuleShortcutButton("Checklist", Icons.Default.List, Modifier.weight(1f)) { viewModel.navigateToScreen(AppScreen.CHECKLIST) }
            ModuleShortcutButton("AI Chat", Icons.Default.Send, Modifier.weight(1f)) { viewModel.navigateToScreen(AppScreen.CHAT) }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 5. Active alerts feed header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Active Alerts", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = CompliAITheme.DarkSlate)
            TextButton(onClick = { viewModel.navigateToScreen(AppScreen.MONITOR) }) {
                Text("View All Alerts", color = CompliAITheme.TechBlue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Alerts Items
        val uncompletedAlerts = alertList.filter { !it.isResolved }
        if (uncompletedAlerts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(imageVector = Icons.Default.Check, contentDescription = "No alerts", tint = CompliAITheme.EmeraldSuccess, modifier = Modifier.size(36.dp))
                    Text("Zero active alerts! You're fully compliant.", fontSize = 13.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                }
            }
        } else {
            uncompletedAlerts.forEach { alert ->
                DashboardAlertItem(alert = alert, onActionClick = { viewModel.selectAlert(alert) })
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 6. Regulatory Reach Mini chart widget (Canvas world view)
        Text("Regulatory Coverage Reach", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = CompliAITheme.DarkSlate)
        Text("Your current compliance scope covers 8 international jurisdictions.", fontSize = 12.sp, color = CompliAITheme.TextMuted, modifier = Modifier.padding(vertical = 4.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            colors = CardDefaults.cardColors(containerColor = CompliAITheme.SlateGray),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                // Drawing a creative styled abstract global connection canvas
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Dynamic earth grid circles lines
                    drawCircle(color = Color(0xFF1E293B), radius = h * 0.45f, center = Offset(w / 2, h / 2), style = Stroke(1.dp.toPx()))
                    drawCircle(color = Color(0xFF1E293B), radius = h * 0.25f, center = Offset(w / 2, h / 2), style = Stroke(1.dp.toPx()))

                    // Abstract vector continent blobs
                    val path1 = Path().apply {
                        moveTo(w * 0.15f, h * 0.4f)
                        quadraticTo(w * 0.25f, h * 0.3f, w * 0.35f, h * 0.45f)
                        quadraticTo(w * 0.3f, h * 0.7f, w * 0.2f, h * 0.75f)
                        close()
                    }
                    drawPath(path1, Color(0xFF334155))

                    val path2 = Path().apply {
                        moveTo(w * 0.6f, h * 0.3f)
                        quadraticTo(w * 0.75f, h * 0.25f, w * 0.85f, h * 0.4f)
                        quadraticTo(w * 0.8f, h * 0.65f, w * 0.65f, h * 0.6f)
                        close()
                    }
                    drawPath(path2, Color(0xFF334155))

                    // Global connection arcs
                    drawArc(
                        color = CompliAITheme.TechBlue.copy(alpha = 0.4f),
                        startAngle = 180f,
                        sweepAngle = 120f,
                        useCenter = false,
                        size = Size(w * 0.6f, h * 0.6f),
                        topLeft = Offset(w * 0.2f, h * 0.2f),
                        style = Stroke(width = 1.5.dp.toPx())
                    )

                    // Glowing dots of coverage
                    val coordinates = listOf(
                        Offset(w * 0.25f, h * 0.45f), // CA
                        Offset(w * 0.32f, h * 0.58f), // MX
                        Offset(w * 0.65f, h * 0.35f), // UK
                        Offset(w * 0.72f, h * 0.45f), // EU
                        Offset(w * 0.82f, h * 0.55f)  // ASIA
                    )

                    coordinates.forEach { pt ->
                        drawCircle(CompliAITheme.TechBlue.copy(alpha = 0.2f), radius = 10.dp.toPx(), center = pt)
                        drawCircle(CompliAITheme.TechBlue, radius = 4.dp.toPx(), center = pt)
                    }
                }

                // Small banner indicator overlay
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                        .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("ACTIVE JURISDICTIONS", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }

    // Detail Dialog overlay for Alerts/Assessments
    val activeAlertOverlay by viewModel.selectedAlert.collectAsState()
    if (activeAlertOverlay != null) {
        AlertDialogLayout(alert = activeAlertOverlay!!, viewModel = viewModel)
    }
}

@Composable
fun ModuleShortcutButton(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .height(84.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, CompliAITheme.BorderColor),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Icon(imageVector = icon, contentDescription = title, tint = CompliAITheme.TechBlue, modifier = Modifier.size(22.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = CompliAITheme.TextDark)
        }
    }
}

@Composable
fun DashboardAlertItem(alert: RegulatoryAlert, onActionClick: () -> Unit) {
    val isCritical = alert.riskLevel == "Critical"
    val containerBg = if (isCritical) Color(0xFFFFF1F1) else Color(0xFFFEF7FF)
    val borderColor = if (isCritical) Color(0xFFF9DEDC) else CompliAITheme.BorderColor
    val iconBg = if (isCritical) Color(0xFFB3261E) else CompliAITheme.TechBlue
    val titleTextColor = if (isCritical) Color(0xFF410002) else CompliAITheme.TextDark
    val subTextColor = if (isCritical) Color(0xFF852221) else CompliAITheme.TextMuted

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerBg),
        border = BorderStroke(1.dp, borderColor),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(iconBg, RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isCritical) Icons.Default.Warning else Icons.Default.Check,
                            contentDescription = "Alert type",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = alert.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = titleTextColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Due on ${alert.dueDate} • Action Required",
                            fontSize = 12.sp,
                            color = subTextColor,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                alert.description,
                color = CompliAITheme.TextMuted,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(
                    onClick = { onActionClick() },
                    colors = ButtonDefaults.buttonColors(containerColor = if (isCritical) Color(0xFFB3261E) else CompliAITheme.TechBlue),
                    shape = RoundedCornerShape(100.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Text(
                        text = if (isCritical) "Fix Now" else "Review",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

// ============================================================================
// SCREEN 4: REGULATION MONITOR
// ============================================================================
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RegulationMonitorScreen(viewModel: CompliAIViewModel) {
    val prof by viewModel.profile.collectAsState()
    val alertList by viewModel.alerts.collectAsState()

    var isEditingProfile by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CompliAITheme.BgLight)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Regulation Monitor", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
                Text("Relevant law tracks automatically matched to your profile.", fontSize = 12.sp, color = CompliAITheme.TextMuted)
            }
            IconButton(
                onClick = { isEditingProfile = !isEditingProfile },
                modifier = Modifier.background(CompliAITheme.TechBlue.copy(alpha = 0.1f), CircleShape)
            ) {
                Icon(imageVector = Icons.Default.Settings, contentDescription = "Edit Profile", tint = CompliAITheme.TechBlue)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Toggleable Quick Business Profile parameters box
        AnimatedVisibility(visible = isEditingProfile) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, CompliAITheme.TechBlue.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Recalculate Scope Requirements", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    val ind = viewModel.industry.collectAsState()
                    val loc = viewModel.stateCountry.collectAsState()
                    val staff = viewModel.employeeCount.collectAsState()

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = ind.value,
                            onValueChange = { viewModel.industry.value = it },
                            label = { Text("Industry") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            textStyle = LocalTextStyle.current.copy(color = Color.Black),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedBorderColor = CompliAITheme.TechBlue,
                                unfocusedBorderColor = Color(0xFFCBD5E1)
                            )
                        )
                        OutlinedTextField(
                            value = loc.value,
                            onValueChange = { viewModel.stateCountry.value = it },
                            label = { Text("Region") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            textStyle = LocalTextStyle.current.copy(color = Color.Black),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedBorderColor = CompliAITheme.TechBlue,
                                unfocusedBorderColor = Color(0xFFCBD5E1)
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = staff.value,
                        onValueChange = { viewModel.employeeCount.value = it },
                        label = { Text("Employee Count") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        textStyle = LocalTextStyle.current.copy(color = Color.Black),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = CompliAITheme.TechBlue,
                            unfocusedBorderColor = Color(0xFFCBD5E1)
                        )
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            isEditingProfile = false
                            // Re-run scan logic
                            viewModel.startOnboarding()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.TechBlue),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Save & Refactor checklists", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Active Laws matched Feed
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(alertList) { alert ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, CompliAITheme.BorderColor),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .background(
                                        when (alert.riskLevel) {
                                            "Critical" -> CompliAITheme.CriticalRed.copy(alpha = 0.1f)
                                            "High" -> CompliAITheme.WarningOrange.copy(alpha = 0.1f)
                                            else -> CompliAITheme.TechBlue.copy(alpha = 0.1f)
                                        },
                                        RoundedCornerShape(4.dp)
                                    )
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(alert.riskLevel, fontSize = 10.sp, color = when(alert.riskLevel) {
                                    "Critical" -> CompliAITheme.CriticalRed
                                    "High" -> CompliAITheme.WarningOrange
                                    else -> CompliAITheme.TechBlue
                                }, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Matched Directive", fontSize = 11.sp, color = CompliAITheme.TextMuted, fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(alert.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = CompliAITheme.DarkSlate)
                        Text(alert.description, fontSize = 12.sp, color = CompliAITheme.TextMuted, modifier = Modifier.padding(vertical = 4.dp))

                        Spacer(modifier = Modifier.height(8.dp))

                        HorizontalDivider(color = Color(0xFFF1F5F9))

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("What do I need to do?", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
                        Text(alert.actionSteps, fontSize = 11.sp, color = CompliAITheme.TextMuted, lineHeight = 16.sp, modifier = Modifier.padding(top = 2.dp))

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Due: ${alert.dueDate}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.CriticalRed)
                            TextButton(onClick = { viewModel.selectAlert(alert) }) {
                                Text("Trigger Gemini Analysis", fontSize = 12.sp, color = CompliAITheme.TechBlue, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ============================================================================
// SCREEN 5: CHECKLIST DOMAIN ENGINE & ADD TASK DIALOG
// ============================================================================
@Composable
fun ChecklistScreen(viewModel: CompliAIViewModel) {
    val currentDomain by viewModel.selectedChecklistDomain.collectAsState()
    val checklistList by viewModel.filteredChecklistItems.collectAsState()
    val allChecklistList by viewModel.checklistItems.collectAsState()

    var showAddTaskDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CompliAITheme.BgLight)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Compliance Checklist", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
                Text("Operational targets mapped to your core domains.", fontSize = 12.sp, color = CompliAITheme.TextMuted)
            }
            Button(
                onClick = { showAddTaskDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.TechBlue),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Task", modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Task", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Progress bar per domain overview list
        val domains = listOf("All", "Tax", "Data Privacy", "Labor & HR", "Cybersecurity", "ESG/Sustainability")

        // Dynamic domain filtering horizontal chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            domains.forEach { domainItem ->
                val isSelected = domainItem == currentDomain

                val totalInDomain = allChecklistList.filter { domainItem == "All" || it.domain == domainItem }.size
                val doneInDomain = allChecklistList.filter { (domainItem == "All" || it.domain == domainItem) && it.status == "done" }.size
                val ratio = if (totalInDomain > 0) (doneInDomain * 100) / totalInDomain else 0

                Box(
                    modifier = Modifier
                        .background(
                            if (isSelected) CompliAITheme.TechBlue else Color.White,
                            RoundedCornerShape(8.dp)
                        )
                        .border(1.dp, if (isSelected) CompliAITheme.TechBlue else Color(0xFFE2E8F0), RoundedCornerShape(8.dp))
                        .clickable { viewModel.filterChecklistByDomain(domainItem) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = domainItem,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else CompliAITheme.DarkSlate
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .background(
                                    if (isSelected) Color.White.copy(alpha = 0.2f) else CompliAITheme.TechBlue.copy(alpha = 0.12f),
                                    CircleShape
                                )
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                "$ratio%",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else CompliAITheme.TechBlue
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Checklist List Items
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (checklistList.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No checklist items found for this domain.", color = CompliAITheme.TextMuted, fontSize = 14.sp)
                    }
                }
            } else {
                items(checklistList) { task ->
                    ChecklistItemRow(task = task, viewModel = viewModel)
                }
            }
        }
    }

    // Modal dialog for adding checklist task
    if (showAddTaskDialog) {
        AddTaskDialog(onDismiss = { showAddTaskDialog = false }, viewModel = viewModel)
    }
}

@Composable
fun ChecklistItemRow(task: ChecklistItem, viewModel: CompliAIViewModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, CompliAITheme.BorderColor),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Task status checkmark button
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(
                        when (task.status) {
                            "done" -> CompliAITheme.EmeraldSuccess
                            "in_progress" -> CompliAITheme.WarningOrange
                            else -> Color.Transparent
                        }, RoundedCornerShape(8.dp)
                    )
                    .border(
                        2.dp,
                        when (task.status) {
                            "done" -> CompliAITheme.EmeraldSuccess
                            "in_progress" -> CompliAITheme.WarningOrange
                            else -> Color(0xFFCBD5E1)
                        }, RoundedCornerShape(8.dp)
                    )
                    .clickable { viewModel.toggleChecklistStatus(task) },
                contentAlignment = Alignment.Center
            ) {
                if (task.status == "done") {
                    Icon(imageVector = Icons.Default.Check, contentDescription = "Done", tint = Color.White, modifier = Modifier.size(16.dp))
                } else if (task.status == "in_progress") {
                    Box(modifier = Modifier.size(12.dp).background(Color.White, CircleShape))
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        task.taskTitle,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = CompliAITheme.DarkSlate
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(CompliAITheme.TechBlue.copy(alpha = 0.08f), RoundedCornerShape(100.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(task.domain, fontSize = 8.sp, color = CompliAITheme.TechBlue, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(task.taskDescription, fontSize = 12.sp, color = CompliAITheme.TextMuted, lineHeight = 16.sp)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Due: ${task.dueDate}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.CriticalRed)
                    Text("Assignee: ${task.assignee}", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                }
            }

            IconButton(onClick = { viewModel.deleteChecklistItem(task.id) }) {
                Icon(imageVector = Icons.Default.Close, contentDescription = "Delete", tint = Color(0xFFEF4444).copy(alpha = 0.5f))
            }
        }
    }
}

@Composable
fun AddTaskDialog(onDismiss: () -> Unit, viewModel: CompliAIViewModel) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var selectedDomain by remember { mutableStateOf("Tax") }
    var dateString by remember { mutableStateOf("") }

    val domainsList = listOf("Tax", "Data Privacy", "Labor & HR", "Cybersecurity", "ESG/Sustainability")

    Dialog(onDismissRequest = { onDismiss() }) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text("Add Compliance Task", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = CompliAITheme.DarkSlate)
                Spacer(modifier = Modifier.height(14.dp))

                Text("Task Title", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    textStyle = LocalTextStyle.current.copy(color = Color.Black),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = CompliAITheme.TechBlue,
                        unfocusedBorderColor = Color(0xFFCBD5E1)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Description / Requirements", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    textStyle = LocalTextStyle.current.copy(color = Color.Black),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = CompliAITheme.TechBlue,
                        unfocusedBorderColor = Color(0xFFCBD5E1)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Domain Categorization", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    domainsList.forEach { dom ->
                        Box(
                            modifier = Modifier
                                .background(
                                    if (selectedDomain == dom) CompliAITheme.TechBlue else Color(0xFFF1F5F9),
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedDomain = dom }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(dom, fontSize = 11.sp, color = if (selectedDomain == dom) Color.White else CompliAITheme.DarkSlate, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text("Due Date (relative)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
                OutlinedTextField(
                    value = dateString,
                    onValueChange = { dateString = it },
                    placeholder = { Text("e.g. July 12, 2026") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    textStyle = LocalTextStyle.current.copy(color = Color.Black),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = CompliAITheme.TechBlue,
                        unfocusedBorderColor = Color(0xFFCBD5E1)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { onDismiss() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel", color = CompliAITheme.TextMuted)
                    }
                    Button(
                        onClick = {
                            if (title.isNotEmpty()) {
                                viewModel.addNewChecklistItem(title, desc, selectedDomain, dateString)
                                onDismiss()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.TechBlue),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Save Task")
                    }
                }
            }
        }
    }
}

// ============================================================================
// SCREEN 6: AI CHAT ADVISOR WITH GEMINI INTEGRATION
// ============================================================================
@Composable
fun ChatAdvisorScreen(viewModel: CompliAIViewModel) {
    val messages by viewModel.chatMessages.collectAsState()
    val chatText by viewModel.chatInputText.collectAsState()
    val isLoading by viewModel.isChatLoading.collectAsState()

    val chatScrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CompliAITheme.BgLight)
            .padding(16.dp)
    ) {
        // Chat Header Title
        Text("AI Chat Compliance Advisor", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
        Text("Grounded locally in your business profile scopes.", fontSize = 12.sp, color = CompliAITheme.TextMuted)

        Spacer(modifier = Modifier.height(10.dp))

        // Preloaded question prompts if chat history is sparse
        if (messages.isEmpty()) {
            Text("Sample Compliance Queries:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
            Spacer(modifier = Modifier.height(6.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PresetQuestionCard(
                    category = "Labor Regulations",
                    question = "Do I need to pay overtime for salaried workers?",
                    onClick = { viewModel.selectPresetQuestion("Do I need to pay overtime for salaried workers?") }
                )
                PresetQuestionCard(
                    category = "Data Privacy",
                    question = "What are the new data privacy laws in CA affecting SMB e-commerce?",
                    onClick = { viewModel.selectPresetQuestion("What are the new data privacy laws in CA affecting SMB e-commerce?") }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Conversational feed list
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                if (messages.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(imageVector = Icons.Default.Home, contentDescription = "Ask CompliAI", tint = CompliAITheme.TechBlue.copy(alpha = 0.3f), modifier = Modifier.size(48.dp)) // replacement
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("No questions logged yet.", fontSize = 13.sp, color = CompliAITheme.TextMuted)
                            Text("Type in your query below; CompliAI responds in seconds.", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(chatScrollState)
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        messages.forEach { msg ->
                            val isUser = msg.role == "user"
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            if (isUser) CompliAITheme.TechBlue else Color(0xFFF1F5F9),
                                            RoundedCornerShape(
                                                topStart = 12.dp,
                                                topEnd = 12.dp,
                                                bottomStart = if (isUser) 12.dp else 0.dp,
                                                bottomEnd = if (isUser) 0.dp else 12.dp
                                            )
                                        )
                                        .padding(14.dp)
                                        .widthIn(max = 280.dp)
                                ) {
                                    Text(
                                        text = msg.content,
                                        color = if (isUser) Color.White else CompliAITheme.TextDark,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }

                        if (isLoading) {
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFFF1F5F9), RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Text("CompliAI is analyzing your profile constraints and regulations...", color = CompliAITheme.TextMuted, fontSize = 12.sp)
                            }
                        }

                        // Scroll helper
                        LaunchedEffect(messages.size, isLoading) {
                            chatScrollState.animateScrollTo(chatScrollState.maxValue)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Chat Input Form Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = chatText,
                onValueChange = { viewModel.chatInputText.value = it },
                placeholder = { Text("Ask CompliAI about regulations...", fontSize = 13.sp) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp),
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = CompliAITheme.TechBlue,
                    unfocusedBorderColor = Color(0xFFCBD5E1)
                ),
                maxLines = 2
            )

            // Submit button
            IconButton(
                onClick = { viewModel.sendChatMessage() },
                modifier = Modifier
                    .size(48.dp)
                    .background(CompliAITheme.TechBlue, CircleShape)
            ) {
                Icon(imageVector = Icons.Default.Send, contentDescription = "Send", tint = Color.White, modifier = Modifier.size(20.dp))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("MODEL: COMPLIANCE FLASH", fontSize = 9.sp, color = CompliAITheme.TextMuted, fontWeight = FontWeight.Bold)
            TextButton(onClick = { viewModel.clearChatHistory() }, contentPadding = PaddingValues(0.dp)) {
                Text("Clear History", fontSize = 10.sp, color = CompliAITheme.CriticalRed)
            }
        }
    }
}

@Composable
fun PresetQuestionCard(category: String, question: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.Default.Check, contentDescription = "Query", tint = CompliAITheme.TechBlue, modifier = Modifier.size(18.dp)) // dynamic placeholder
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(category, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = CompliAITheme.TechBlue)
                Text(question, fontSize = 13.sp, color = CompliAITheme.DarkSlate, modifier = Modifier.padding(top = 2.dp))
            }
        }
    }
}

// ============================================================================
// SCREEN 7: REPORT GENERATOR MODULE & PREVIEW WINDOW
// ============================================================================
@Composable
fun ReportsScreen(viewModel: CompliAIViewModel) {
    val reportTypeState by viewModel.reportType.collectAsState()
    val brandLogoState by viewModel.reportBrandLogo.collectAsState()
    val isGenerating by viewModel.isGeneratingReport.collectAsState()
    val previewReport by viewModel.generatedReportPreview.collectAsState()
    val historicalReports by viewModel.complianceReports.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CompliAITheme.BgLight)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("AI Report Generator", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.DarkSlate)
        Text("Generate board-and-auditor ready PDF compliance compilations.", fontSize = 12.sp, color = CompliAITheme.TextMuted)

        Spacer(modifier = Modifier.height(14.dp))

        // Generating form card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, CompliAITheme.BorderColor),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Compile Custom Document", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))

                // Selector chips
                Text("Select Report Type:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CompliAITheme.TextMuted)
                val reportTypes = listOf("Compliance Status", "Risk Assessment", "Audit Trail", "ESG Summary")
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    reportTypes.forEach { type ->
                        Box(
                            modifier = Modifier
                                .background(
                                    if (reportTypeState == type) CompliAITheme.TechBlue else Color(0xFFF1F5F9),
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { viewModel.reportType.value = type }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(type, fontSize = 11.sp, color = if (reportTypeState == type) Color.White else CompliAITheme.DarkSlate, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Custom Branding Options checklist toggle
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = brandLogoState,
                        onCheckedChange = { viewModel.reportBrandLogo.value = it ?: true },
                        colors = CheckboxDefaults.colors(checkedColor = CompliAITheme.TechBlue)
                    )
                    Text("Apply custom company brand options (fonts & layout rules)", fontSize = 12.sp, color = CompliAITheme.DarkSlate)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Compile CTA
                Button(
                    onClick = { viewModel.generateComplianceReport() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.TechBlue),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    if (isGenerating) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Compiling AI data matrix...")
                    } else {
                        Text("Generate Certified Report", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // History logs header
        Text("Document Library Vault", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = CompliAITheme.DarkSlate)
        Spacer(modifier = Modifier.height(8.dp))

        if (historicalReports.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("No reports compiled yet.", fontSize = 12.sp, color = CompliAITheme.TextMuted)
            }
        } else {
            historicalReports.forEach { rep ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(CompliAITheme.TechBlue.copy(alpha = 0.08f), RoundedCornerShape(6.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(imageVector = Icons.Default.Check, contentDescription = "Report icon", tint = CompliAITheme.TechBlue, modifier = Modifier.size(18.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(rep.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = CompliAITheme.DarkSlate)
                                Text("${rep.type} • Compiled: ${rep.createdAt}", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                            }
                        }

                        IconButton(onClick = { viewModel.deleteReport(rep.id) }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Delete from vault", tint = CompliAITheme.CriticalRed.copy(alpha = 0.4f))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }

    // High fidelity preview popup dialog modal fullscreen-like
    if (previewReport != null) {
        Dialog(onDismissRequest = { viewModel.closeReportPreview() }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 500.dp)
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Certified Document Preview", fontSize = 11.sp, color = CompliAITheme.TechBlue, fontWeight = FontWeight.Bold)
                        IconButton(onClick = { viewModel.closeReportPreview() }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Close preview")
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Mock pdf layout frame
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CompliAITheme.BgLight, RoundedCornerShape(8.dp))
                            .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(8.dp))
                            .padding(16.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .background(CompliAITheme.TechBlue, shape = RoundedCornerShape(4.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.Check, contentDescription = "Logo banner", tint = Color.White, modifier = Modifier.size(12.dp))
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("CompliAI Certified Document Shield", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(previewReport!!.title, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = CompliAITheme.DarkSlate)
                            Text("DATE: ${previewReport!!.createdAt} • SECURED IN CRYPTO VAULT", fontSize = 9.sp, color = CompliAITheme.TextMuted)

                            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFCBD5E1))

                            Text("Overview Analysis:", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text(previewReport!!.summary, fontSize = 12.sp, color = CompliAITheme.TextDark, lineHeight = 16.sp, modifier = Modifier.padding(top = 4.dp))

                            Spacer(modifier = Modifier.height(14.dp))

                            Text("Baseline Score Snapshot: ${previewReport!!.scoreSnapshot}/100", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = CompliAITheme.TechBlue)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { viewModel.closeReportPreview() },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(imageVector = Icons.Default.Share, contentDescription = "Share link", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Share Link", fontSize = 12.sp)
                        }
                        Button(
                            onClick = { viewModel.closeReportPreview() },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.TechBlue)
                        ) {
                            Text("Download PDF", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

// ============================================================================
// MODAL DIALOG POPUP: ACTIVE ALERTS DETAILED ADVISOR ANALYSIS
// ============================================================================
@Composable
fun AlertDialogLayout(alert: RegulatoryAlert, viewModel: CompliAIViewModel) {
    val aiSummary by viewModel.alertAiSummary.collectAsState()
    val isSummaryLoading by viewModel.isAlertSummaryLoading.collectAsState()

    Dialog(onDismissRequest = { viewModel.dismissAlertOverlay() }) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 480.dp)
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("CompliAI Core Analysis", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = CompliAITheme.TechBlue)
                    IconButton(onClick = { viewModel.dismissAlertOverlay() }) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close overlay")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(alert.title, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = CompliAITheme.DarkSlate)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Matched Category: ${alert.domain}", fontSize = 11.sp, color = CompliAITheme.TextMuted)

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFE2E8F0))

                Text("Immediate Action Plan Required:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(alert.actionSteps, fontSize = 12.sp, color = CompliAITheme.TextDark, lineHeight = 16.sp, modifier = Modifier.padding(top = 4.dp))

                Spacer(modifier = Modifier.height(14.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CompliAITheme.BgLight, RoundedCornerShape(8.dp))
                        .padding(12.dp)
                ) {
                    Column {
                        Text("Gemini Deep Regulatory Insight:", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = CompliAITheme.TechBlue)
                        Spacer(modifier = Modifier.height(6.dp))

                        if (isSummaryLoading) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Analyzing citation registers...", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                            }
                        } else {
                            Text(
                                text = aiSummary,
                                fontSize = 11.sp,
                                color = CompliAITheme.TextDark,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { viewModel.dismissAlertOverlay() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Snooze / Alert Later", fontSize = 11.sp, color = CompliAITheme.TextMuted)
                    }
                    Button(
                        onClick = { viewModel.resolveAlert(alert) },
                        colors = ButtonDefaults.buttonColors(containerColor = CompliAITheme.EmeraldSuccess),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("resolve_alert_confirm_btn")
                    ) {
                        Text("Mark Resolved", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
