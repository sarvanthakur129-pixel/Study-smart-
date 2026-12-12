package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AcademicStream
import com.example.model.AppScreen
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.StatusBadgePill
import com.example.ui.components.StudyTopBar
import com.example.ui.theme.AmberNotice
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.CoralError
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.RoyalPurple
import com.example.viewmodel.StudyDashboardUiState

@Composable
fun ProfileScreen(
    state: StudyDashboardUiState,
    onNavigate: (AppScreen) -> Unit,
    onOpenChapter: (String) -> Unit,
    onToggleAdminRole: (Boolean) -> Unit,
    onOpenSetupGuide: () -> Unit,
    onResetDemo: () -> Unit,
    modifier: Modifier = Modifier
) {
    val completedChapters = state.chapters.filter { state.chapterProgress[it.id]?.isCompleted == true }
    val savedChapters = state.chapters.filter { state.chapterProgress[it.id]?.isBookmarked == true }
    val recentChapters = state.chapterProgress.values
        .sortedByDescending { it.lastOpenedMillis }
        .mapNotNull { p -> state.chapters.find { it.id == p.chapterId } }
        .take(5)

    val avgScore = if (state.testResults.isEmpty()) 0 else {
        state.testResults.map { if (it.totalQuestions > 0) (it.correctCount * 100) / it.totalQuestions else 0 }.average().toInt()
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, ElectricViolet.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = RoyalPurple,
                        modifier = Modifier.size(56.dp)
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.padding(12.dp))
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(state.profile.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        val streamText = if (state.profile.classNumber >= 11) " • ${AcademicStream.fromId(state.profile.streamId).labelHi}" else ""
                        Text("${state.profile.boardName} • कक्षा ${state.profile.classNumber}$streamText", style = MaterialTheme.typography.bodySmall, color = BrightLavender)
                        Text("चयनित विषय: ${state.profile.selectedSubjectIds.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    IconButton(onClick = { onNavigate(AppScreen.ClassSetup) }, modifier = Modifier.testTag("profile_edit_btn")) {
                        Icon(Icons.Default.Edit, contentDescription = "प्रोफ़ाइल संपादित करें", tint = BrightLavender)
                    }
                }
            }
        }

        // Progress Stats
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatMiniCard("पूर्ण अध्याय", "${completedChapters.size}", Modifier.weight(1f))
                StatMiniCard("सहेजे गए नोट्स", "${savedChapters.size}", Modifier.weight(1f))
                StatMiniCard("औसत टेस्ट स्कोर", "$avgScore%", Modifier.weight(1f))
            }
        }

        // Saved Notes
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("सहेजे गए नोट्स (Saved Notes)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                if (savedChapters.isEmpty()) {
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                        Text("अभी कोई अध्याय बुकमार्क नहीं किया गया है। किसी भी अध्याय के ऊपर बुकमार्क आइकन दबाएं।", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(14.dp))
                    }
                } else {
                    savedChapters.forEach { ch ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onOpenChapter(ch.id) },
                            color = MaterialTheme.colorScheme.surfaceContainer
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Icon(Icons.Default.Bookmark, contentDescription = null, tint = BrightLavender)
                                Text("${ch.titleHi} (कक्षा ${ch.classNumber})", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }

        // Recently Viewed
        if (recentChapters.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("हाल ही में देखे गए अध्याय", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    recentChapters.forEach { ch ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onOpenChapter(ch.id) },
                            color = MaterialTheme.colorScheme.surfaceContainer
                        ) {
                            Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(ch.titleHi, style = MaterialTheme.typography.bodyMedium)
                                if (state.chapterProgress[ch.id]?.isCompleted == true) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = "पूर्ण", tint = MintSuccess, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
        }

        // Admin Role Switch + Panel Entry
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("डेमो एडमिन एक्सेस (Role Toggle)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("सामान्य छात्र एडमिन टूल्स नहीं देख सकते। क्लाउड मोड में भूमिकाएँ सर्वर Firestore Rules से जाँची जाती हैं।", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = state.profile.isAdminRoleEnabled,
                            onCheckedChange = onToggleAdminRole,
                            modifier = Modifier.testTag("admin_role_switch")
                        )
                    }
                    if (state.profile.isAdminRoleEnabled) {
                        Button(
                            onClick = { onNavigate(AppScreen.AdminPanel) },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                            modifier = Modifier.fillMaxWidth().testTag("open_admin_panel_btn")
                        ) {
                            Icon(Icons.Default.AdminPanelSettings, contentDescription = null)
                            Spacer(Modifier.size(8.dp))
                            Text("एडमिन पैनल खोलें")
                        }
                    }
                }
            }
        }

        // Setup Guide & Reset Demo
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = onOpenSetupGuide, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(6.dp))
                    Text("Firebase/Gemini गाइड")
                }
                OutlinedButton(onClick = onResetDemo, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.RestartAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(6.dp))
                    Text("डेमो रीसेट")
                }
            }
        }

        item { Spacer(Modifier.size(16.dp)) }
    }
}

@Composable
private fun StatMiniCard(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = BrightLavender, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun AdminPanelScreen(
    state: StudyDashboardUiState,
    onAddChapter: (subjectId: String, classNum: Int, chNum: Int, titleHi: String, titleEn: String, intro: String, notes: String, summary: String) -> Unit,
    onToggleChapterPublish: (String) -> Unit,
    onToggleSubjectVisibility: (String) -> Unit,
    onAddMcq: (chapterId: String, subjectId: String, classNum: Int, q: String, opts: List<String>, correctIdx: Int, exp: String) -> Unit,
    onAddVideo: (classNum: Int, subjectId: String, subjectNameHi: String, chapterId: String, chTitleHi: String, titleHi: String, desc: String, duration: String, url: String) -> Unit,
    onAddAnnouncement: (title: String, msg: String, tag: String) -> Unit,
    onDeleteAnnouncement: (Long) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    if (!state.profile.isAdminRoleEnabled) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
            StudyTopBar("एडमिन पैनल (सुरक्षित)", onBack = onBack)
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.Lock, contentDescription = null, tint = CoralError, modifier = Modifier.size(48.dp))
                Spacer(Modifier.size(12.dp))
                Text("पहुँच प्रतिबंधित (Access Denied)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("सामान्य छात्र एडमिन टूल उपयोग नहीं कर सकते। प्रोफ़ाइल में डेमो एडमिन भूमिका सक्षम करें।", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("अध्याय व नोट्स", "MCQ जोड़ें", "वीडियो व विषय", "सूचनाएं")
    var adminSearch by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        StudyTopBar(
            title = "एडमिन डैशबोर्ड",
            breadcrumb = "सामग्री प्रबंधन (डेमो लोकल डेटाबेस)",
            onBack = onBack
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            DemoModeBanner(
                text = "फ़्रंटएंड में कोई एडमिन पासवर्ड/सीक्रेट नहीं है। लाइव ऐप में केवल सर्वर-सत्यापित एडमिन ही लिख सकते हैं।",
                onSetupClick = {}
            )
        }

        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = BrightLavender
        ) {
            tabs.forEachIndexed { idx, title ->
                Tab(selected = selectedTab == idx, onClick = { selectedTab = idx }, text = { Text(title) })
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    item {
                        var chTitleHi by remember { mutableStateOf("") }
                        var chTitleEn by remember { mutableStateOf("") }
                        var chIntro by remember { mutableStateOf("") }
                        var chNotes by remember { mutableStateOf("") }
                        var chClassNum by remember { mutableStateOf("9") }

                        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceContainer, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("नया अध्याय व हिंदी नोट्स जोड़ें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = BrightLavender)
                                OutlinedTextField(value = chClassNum, onValueChange = { chClassNum = it.filter { c -> c.isDigit() } }, label = { Text("कक्षा (9–12)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = chTitleHi, onValueChange = { chTitleHi = it }, label = { Text("अध्याय शीर्षक (हिंदी)") }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("admin_ch_title_input"))
                                OutlinedTextField(value = chTitleEn, onValueChange = { chTitleEn = it }, label = { Text("अध्याय शीर्षक (English)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = chIntro, onValueChange = { chIntro = it }, label = { Text("परिचय") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = chNotes, onValueChange = { chNotes = it }, label = { Text("सरल हिंदी नोट्स") }, modifier = Modifier.fillMaxWidth())
                                Button(
                                    onClick = {
                                        if (chTitleHi.isNotBlank()) {
                                            val cls = chClassNum.toIntOrNull()?.coerceIn(9, 12) ?: 9
                                            val subId = state.subjects.firstOrNull { it.classNumber == cls }?.id ?: "c9_science"
                                            onAddChapter(subId, cls, 99, chTitleHi, chTitleEn.ifBlank { chTitleHi }, chIntro.ifBlank { "एडमिन द्वारा जोड़ा गया परिचय।" }, chNotes.ifBlank { "एडमिन नोट्स।" }, "मुख्य पुनरावृत्ति बिंदु।")
                                            chTitleHi = ""; chTitleEn = ""; chIntro = ""; chNotes = ""
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                                    modifier = Modifier.fillMaxWidth().testTag("admin_add_chapter_btn")
                                ) {
                                    Text("अध्याय प्रकाशित करें")
                                }
                            }
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = adminSearch,
                            onValueChange = { adminSearch = it },
                            label = { Text("अध्याय खोजें / फ़िल्टर करें") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    val filtered = state.chapters.filter {
                        adminSearch.isBlank() || it.titleHi.contains(adminSearch, ignoreCase = true)
                    }
                    items(filtered, key = { it.id }) { ch ->
                        Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                            Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("कक्षा ${ch.classNumber}: ${ch.titleHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(if (ch.isPublished) "प्रकाशित (Published)" else "अप्रकाशित (Hidden)", style = MaterialTheme.typography.labelSmall, color = if (ch.isPublished) MintSuccess else AmberNotice)
                                }
                                IconButton(onClick = { onToggleChapterPublish(ch.id) }) {
                                    Icon(if (ch.isPublished) Icons.Default.Visibility else Icons.Default.VisibilityOff, contentDescription = "प्रकाशित बदलें", tint = BrightLavender)
                                }
                            }
                        }
                    }
                }
                1 -> {
                    item {
                        var question by remember { mutableStateOf("") }
                        var optA by remember { mutableStateOf("") }
                        var optB by remember { mutableStateOf("") }
                        var optC by remember { mutableStateOf("") }
                        var optD by remember { mutableStateOf("") }
                        var correctIdx by remember { mutableIntStateOf(0) }
                        var explanation by remember { mutableStateOf("") }

                        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceContainer, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("कक्षा 9 विज्ञान में नया MCQ जोड़ें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = BrightLavender)
                                OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("प्रश्न") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("विकल्प A") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("विकल्प B") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("विकल्प C") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("विकल्प D") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    listOf(0, 1, 2, 3).forEach { idx ->
                                        OutlinedButton(onClick = { correctIdx = idx }) {
                                            Text("${'A' + idx}${if (correctIdx == idx) " ✓" else ""}")
                                        }
                                    }
                                }
                                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("उत्तर की व्याख्या") }, modifier = Modifier.fillMaxWidth())
                                Button(
                                    onClick = {
                                        if (question.isNotBlank() && optA.isNotBlank() && optB.isNotBlank()) {
                                            onAddMcq("c9_sci_ch1", "c9_science", 9, question, listOf(optA, optB, optC.ifBlank { "उपरोक्त सभी" }, optD.ifBlank { "कोई नहीं" }), correctIdx, explanation.ifBlank { "सही विकल्प सत्यापित।" })
                                            question = ""; optA = ""; optB = ""; optC = ""; optD = ""; explanation = ""
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("MCQ जोड़ें")
                                }
                            }
                        }
                    }
                }
                2 -> {
                    item {
                        var vTitle by remember { mutableStateOf("") }
                        var vUrl by remember { mutableStateOf("") }
                        var vDuration by remember { mutableStateOf("15 मिनट") }

                        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceContainer, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("सत्यापित YouTube वीडियो लिंक जोड़ें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = BrightLavender)
                                OutlinedTextField(value = vTitle, onValueChange = { vTitle = it }, label = { Text("वीडियो शीर्षक") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = vUrl, onValueChange = { vUrl = it }, label = { Text("YouTube URL (https://...)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = vDuration, onValueChange = { vDuration = it }, label = { Text("अवधि") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                Button(
                                    onClick = {
                                        if (vTitle.isNotBlank() && vUrl.startsWith("http")) {
                                            onAddVideo(9, "c9_science", "विज्ञान", "c9_sci_ch1", "हमारे आस-पास के पदार्थ", vTitle, "एडमिन द्वारा जोड़ा गया सत्यापित पाठ", vDuration, vUrl)
                                            vTitle = ""; vUrl = ""
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("वीडियो लिंक जोड़ें")
                                }
                            }
                        }
                    }
                    item { Text("विषय दृश्यता नियंत्रण", style = MaterialTheme.typography.titleSmall, color = BrightLavender) }
                    items(state.subjects.take(12), key = { it.id }) { sub ->
                        Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                            Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text("कक्षा ${sub.classNumber}: ${sub.nameHi}", modifier = Modifier.weight(1f))
                                StatusBadgePill(if (sub.isPublished) "सक्रिय" else "छिपा", isSuccess = sub.isPublished)
                                IconButton(onClick = { onToggleSubjectVisibility(sub.id) }) {
                                    Icon(if (sub.isPublished) Icons.Default.Visibility else Icons.Default.VisibilityOff, contentDescription = "दृश्यता बदलें", tint = BrightLavender)
                                }
                            }
                        }
                    }
                }
                3 -> {
                    item {
                        var aTitle by remember { mutableStateOf("") }
                        var aMsg by remember { mutableStateOf("") }
                        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceContainer, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("नई सूचना (Announcement) जोड़ें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = BrightLavender)
                                OutlinedTextField(value = aTitle, onValueChange = { aTitle = it }, label = { Text("शीर्षक") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = aMsg, onValueChange = { aMsg = it }, label = { Text("संदेश") }, modifier = Modifier.fillMaxWidth())
                                Button(
                                    onClick = {
                                        if (aTitle.isNotBlank() && aMsg.isNotBlank()) {
                                            onAddAnnouncement(aTitle, aMsg, "सूचना")
                                            aTitle = ""; aMsg = ""
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("सूचना जोड़ें")
                                }
                            }
                        }
                    }
                    items(state.announcements, key = { it.id }) { ann ->
                        Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                            Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(ann.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(ann.messageHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                IconButton(onClick = { onDeleteAnnouncement(ann.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "हटाएँ", tint = CoralError)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
