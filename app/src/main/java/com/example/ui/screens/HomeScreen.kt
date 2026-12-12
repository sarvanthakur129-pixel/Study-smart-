package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AcademicStream
import com.example.model.AppScreen
import com.example.model.AppTab
import com.example.model.TimetableSession
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.GradientFeatureCard
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.CoralError
import com.example.ui.theme.DeepIndigoViolet
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.RoyalPurple
import com.example.viewmodel.StudyDashboardUiState

@Composable
fun HomeScreen(
    state: StudyDashboardUiState,
    onNavigate: (AppScreen) -> Unit,
    onSelectTab: (AppTab) -> Unit,
    onOpenChapter: (String) -> Unit,
    onToggleTimetableDone: (TimetableSession) -> Unit,
    onOpenSetupGuide: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showNotifications by remember { mutableStateOf(false) }

    val myChapters = remember(state.chapters, state.profile) {
        state.chapters.filter {
            it.isPublished && it.classNumber == state.profile.classNumber &&
                (state.profile.selectedSubjectIds.isEmpty() || it.subjectId in state.profile.selectedSubjectIds)
        }
    }
    val completedCount = myChapters.count { state.chapterProgress[it.id]?.isCompleted == true }
    val todayTasks = state.timetable.filter { it.dayOfWeek == 1 }.take(3)
    val todayDoneCount = todayTasks.count { it.isCompleted }
    val recentChapters = state.chapterProgress.values
        .sortedByDescending { it.lastOpenedMillis }
        .mapNotNull { prog -> state.chapters.find { it.id == prog.chapterId && it.isPublished } }
        .take(4)

    // Daily quiz question (first Science or Math MCQ)
    val dailyQuizMcq = remember(state.chapters) {
        state.chapters.firstOrNull { it.mcqs.isNotEmpty() }?.mcqs?.firstOrNull()
    }
    var selectedDailyOption by remember { mutableIntStateOf(-1) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "नमस्ते, ${state.profile.name}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    val streamText = if (state.profile.classNumber >= 11) {
                        " • ${AcademicStream.fromId(state.profile.streamId).labelHi}"
                    } else ""
                    Text(
                        text = "UP Board • कक्षा ${state.profile.classNumber}$streamText",
                        style = MaterialTheme.typography.bodySmall,
                        color = BrightLavender
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconButton(
                        onClick = { onNavigate(AppScreen.ClassSetup) },
                        modifier = Modifier.testTag("home_class_setup_btn")
                    ) {
                        Icon(Icons.Default.Tune, contentDescription = "कक्षा व विषय बदलें", tint = BrightLavender)
                    }
                    IconButton(
                        onClick = { showNotifications = true },
                        modifier = Modifier.testTag("home_notifications_btn")
                    ) {
                        Icon(Icons.Default.Notifications, contentDescription = "सूचनाएं", tint = BrightLavender)
                    }
                }
            }
        }

        // Demo Mode Banner
        item {
            DemoModeBanner(
                text = "डेमो मोड: ऑफ़लाइन UP Board कंटेंट सक्रिय है। लाइव Gemini AI व क्लाउड सेव हेतु Firebase सेटअप करें।",
                onSetupClick = onOpenSetupGuide
            )
        }

        // Global Search Bar
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onNavigate(AppScreen.GlobalSearch) }
                    .testTag("home_search_bar"),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.Search, contentDescription = "खोजें", tint = BrightLavender)
                    Text(
                        text = "विषय, अध्याय, नोट्स, सूत्र या प्रश्न खोजें...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Hero Banner + Daily Progress
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(1.dp, ElectricViolet.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_study_1797005416398),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.matchParentSize()
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        Color(0xE609090E),
                                        Color(0x99161026)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "दैनिक अध्ययन प्रगति",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        val progress = if (myChapters.isNotEmpty()) {
                            (completedCount.toFloat() / myChapters.size.toFloat()).coerceIn(0f, 1f)
                        } else 0.15f
                        LinearProgressIndicator(
                            progress = { progress.coerceAtLeast(0.08f) },
                            color = ElectricViolet,
                            trackColor = Color.White.copy(alpha = 0.2f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "पूर्ण अध्याय: $completedCount / ${myChapters.size}",
                                style = MaterialTheme.typography.bodySmall,
                                color = BrightLavender
                            )
                            Text(
                                text = "आज के सत्र: $todayDoneCount / ${todayTasks.size}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MintSuccess
                            )
                        }
                    }
                }
            }
        }

        // Prominent AI Teacher & Photo Question Solver Cards
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GradientFeatureCard(
                    title = "AI शिक्षक",
                    subtitle = "सरल हिंदी में तुरंत प्रश्न पूछें",
                    badge = "डेमो AI",
                    icon = Icons.Default.AutoAwesome,
                    onClick = { onNavigate(AppScreen.AiTeacher) },
                    testTag = "home_ai_teacher_card",
                    modifier = Modifier.weight(1f)
                )
                GradientFeatureCard(
                    title = "फोटो से हल",
                    subtitle = "प्रश्न की फोटो से चरण-दर-चरण उत्तर",
                    badge = "डेमो विज़न",
                    icon = Icons.Default.CameraAlt,
                    onClick = { onNavigate(AppScreen.PhotoSolver) },
                    testTag = "home_photo_solver_card",
                    gradientColors = listOf(Color(0xFF4C1D95), Color(0xFF1E1B4B)),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Quick Access Tools Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("त्वरित सुविधाएँ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickActionTile("नोट्स PDF", Icons.AutoMirrored.Filled.MenuBook, { onSelectTab(AppTab.STUDY) }, Modifier.weight(1f), "qa_notes")
                    QuickActionTile("सूत्र", Icons.Default.Functions, { onNavigate(AppScreen.FormulaLibrary) }, Modifier.weight(1f), "qa_formulas")
                    QuickActionTile("वीडियो", Icons.Default.PlayCircle, { onNavigate(AppScreen.VideoLessons) }, Modifier.weight(1f), "qa_videos")
                    QuickActionTile("ऑनलाइन टेस्ट", Icons.Default.Quiz, { onSelectTab(AppTab.TEST) }, Modifier.weight(1f), "qa_tests")
                }
            }
        }

        // Continue Learning
        item {
            val continueChapter = recentChapters.firstOrNull()
                ?: myChapters.firstOrNull { it.isContentReady }
                ?: state.chapters.firstOrNull { it.isContentReady }
            if (continueChapter != null) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("अध्ययन जारी रखें", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenChapter(continueChapter.id) }
                            .testTag("continue_learning_card"),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, ElectricViolet.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(RoyalPurple),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, tint = Color.White)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "कक्षा ${continueChapter.classNumber} • अध्याय ${continueChapter.chapterNumber}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrightLavender
                                )
                                Text(
                                    text = continueChapter.titleHi,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${continueChapter.mcqs.size} MCQ • नोट्स व PDF उपलब्ध",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // Recently Opened Chapters
        if (recentChapters.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("हाल ही में खोले गए अध्याय", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(recentChapters, key = { it.id }) { ch ->
                            Surface(
                                modifier = Modifier
                                    .width(200.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onOpenChapter(ch.id) },
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("अध्याय ${ch.chapterNumber}", style = MaterialTheme.typography.labelSmall, color = BrightLavender)
                                    Text(ch.titleHi, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text("कक्षा ${ch.classNumber}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Today's Timetable Preview
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("आज की समय-सारणी", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    TextButton(onClick = { onSelectTab(AppTab.TIMETABLE) }) {
                        Text("पूरा देखें", color = BrightLavender)
                    }
                }
                if (todayTasks.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Icon(Icons.Default.CalendarToday, contentDescription = null, tint = BrightLavender)
                            Text("आज के लिए कोई सत्र नहीं है। टाइमटेबल टैब से जोड़ें।", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                } else {
                    todayTasks.forEach { session ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onToggleTimetableDone(session) },
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = if (session.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                    contentDescription = "पूर्ण स्थिति",
                                    tint = if (session.isCompleted) MintSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(session.subjectName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("${session.timeSlot} • ${session.topic}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Daily Quiz Card
        if (dailyQuizMcq != null) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("दैनिक क्विज़ (Daily Quiz)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(dailyQuizMcq.question, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            dailyQuizMcq.options.forEachIndexed { idx, opt ->
                                val isPicked = selectedDailyOption == idx
                                val isCorrect = idx == dailyQuizMcq.correctIndex
                                val borderCol = when {
                                    selectedDailyOption == -1 -> MaterialTheme.colorScheme.outlineVariant
                                    isCorrect -> MintSuccess
                                    isPicked && !isCorrect -> CoralError
                                    else -> MaterialTheme.colorScheme.outlineVariant
                                }
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { selectedDailyOption = idx }
                                        .testTag("daily_quiz_opt_$idx"),
                                    color = if (isPicked) MaterialTheme.colorScheme.surfaceContainerHigh else MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, borderCol)
                                ) {
                                    Text(
                                        text = "${'A' + idx}. $opt",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                            if (selectedDailyOption != -1) {
                                Text(
                                    text = "व्याख्या: ${dailyQuizMcq.explanationHi}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MintSuccess
                                )
                            }
                        }
                    }
                }
            }
        }

        // Admin quick card if enabled
        if (state.profile.isAdminRoleEnabled) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onNavigate(AppScreen.AdminPanel) }
                        .testTag("home_admin_shortcut"),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(1.dp, ElectricViolet)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = BrightLavender)
                        Column {
                            Text("एडमिन पैनल खोलें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("अध्याय, MCQ, वीडियो और सूचनाएं प्रबंधित करें", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }

    if (showNotifications) {
        AlertDialog(
            onDismissRequest = { showNotifications = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            title = { Text("सूचनाएं (Announcements)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    state.announcements.filter { it.isPublished }.forEach { ann ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("[${ann.tagHi}] ${ann.titleHi}", style = MaterialTheme.typography.titleSmall, color = BrightLavender)
                                Text(ann.messageHi, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showNotifications = false }) {
                    Text("बंद करें", color = BrightLavender)
                }
            }
        )
    }
}

@Composable
private fun QuickActionTile(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tag: String
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(RoyalPurple.copy(alpha = 0.55f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = label, tint = BrightLavender, modifier = Modifier.size(20.dp))
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
