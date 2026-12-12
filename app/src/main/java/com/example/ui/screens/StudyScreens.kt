package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AcademicStream
import com.example.model.AppScreen
import com.example.model.BoardClass
import com.example.model.VerificationStatus
import com.example.ui.components.ChapterDiagramCard
import com.example.ui.components.StatusBadgePill
import com.example.ui.components.StudyTopBar
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.RoyalPurple
import com.example.util.PdfExportHelper
import com.example.viewmodel.StudyDashboardUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StudyHubScreen(
    state: StudyDashboardUiState,
    classFilter: Int?,
    streamFilter: String?,
    onFilterChange: (Int?, String?) -> Unit,
    onNavigate: (AppScreen) -> Unit,
    onOpenSubject: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeClass = classFilter ?: state.profile.classNumber
    val activeStream = when {
        activeClass <= 10 -> "general"
        streamFilter != null && streamFilter != "general" -> streamFilter
        state.profile.streamId != "general" -> state.profile.streamId
        else -> "science"
    }

    val filteredSubjects = remember(state.subjects, activeClass, activeStream) {
        state.subjects.filter { it.isPublished && it.classNumber == activeClass && it.streamId == activeStream }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("अध्ययन केंद्र (UP Board)", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("UPMSP पाठ्यक्रम आधारित नोट्स व अभ्यास", style = MaterialTheme.typography.bodySmall, color = BrightLavender)
                }
                OutlinedButton(onClick = { onNavigate(AppScreen.ClassSetup) }) {
                    Text("संयोजन बदलें")
                }
            }
        }

        // Class filter
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                BoardClass.entries.forEach { bc ->
                    FilterChip(
                        selected = activeClass == bc.number,
                        onClick = {
                            val nextStream = if (bc.hasStreams && activeStream == "general") "science" else if (!bc.hasStreams) "general" else activeStream
                            onFilterChange(bc.number, nextStream)
                        },
                        label = { Text(bc.labelHi) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RoyalPurple,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        // Stream filter for 11 & 12
        if (activeClass >= 11) {
            item {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(AcademicStream.SCIENCE, AcademicStream.ARTS, AcademicStream.COMMERCE).forEach { st ->
                        FilterChip(
                            selected = activeStream == st.id,
                            onClick = { onFilterChange(activeClass, st.id) },
                            label = { Text(st.labelHi) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ElectricViolet,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }
        }

        // Resource shortcuts
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onNavigate(AppScreen.FormulaLibrary) }
                        .testTag("study_formulas_shortcut"),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Functions, contentDescription = null, tint = BrightLavender)
                        Text("सूत्र पुस्तकालय", style = MaterialTheme.typography.titleSmall)
                    }
                }
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onNavigate(AppScreen.VideoLessons) }
                        .testTag("study_videos_shortcut"),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.PlayCircle, contentDescription = null, tint = BrightLavender)
                        Text("वीडियो पाठ", style = MaterialTheme.typography.titleSmall)
                    }
                }
            }
        }

        item {
            Text(
                text = "विषय सूची (कक्षा $activeClass)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        items(filteredSubjects, key = { it.id }) { subject ->
            val subjectChapters = state.chapters.filter { it.subjectId == subject.id && it.isPublished }
            val readyCount = subjectChapters.count { it.isContentReady }
            val isInMyCombo = subject.id in state.profile.selectedSubjectIds

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onOpenSubject(subject.id) }
                    .testTag("subject_card_${subject.id}"),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(
                    1.dp,
                    if (isInMyCombo) ElectricViolet.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(subject.nameHi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        if (isInMyCombo) {
                            StatusBadgePill("चयनित विषय", isSuccess = true)
                        } else {
                            StatusBadgePill(if (subject.isCompulsory) "अनिवार्य" else "वैकल्पिक")
                        }
                    }
                    Text(subject.descriptionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = if (readyCount > 0) "$readyCount तैयार अध्याय" else "संरचना तैयार (कंटेंट जल्द उपलब्ध होगा)",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (readyCount > 0) MintSuccess else BrightLavender
                        )
                        if (subject.verificationNote == "सत्यापन आवश्यक") {
                            StatusBadgePill("सत्यापन आवश्यक", isWarning = true)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SubjectDetailScreen(
    subjectId: String,
    state: StudyDashboardUiState,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit
) {
    BackHandler { onBack() }

    val subject = state.subjects.find { it.id == subjectId }
    val chapters = remember(state.chapters, subjectId) {
        state.chapters.filter { it.subjectId == subjectId && it.isPublished }
            .sortedBy { it.chapterNumber }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        StudyTopBar(
            title = subject?.nameHi ?: "विषय अध्याय",
            breadcrumb = "UP Board • कक्षा ${subject?.classNumber ?: state.profile.classNumber}",
            onBack = onBack
        )

        if (chapters.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, tint = BrightLavender, modifier = Modifier.size(44.dp))
                        Text("कंटेंट जल्द उपलब्ध होगा", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "इस विषय के सत्यापित UPMSP अध्याय और नोट्स आगामी अपडेट या एडमिन पैनल द्वारा जोड़े जाएंगे।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(chapters, key = { it.id }) { chapter ->
                    val progress = state.chapterProgress[chapter.id]
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenChapter(chapter.id) }
                            .testTag("chapter_card_${chapter.id}"),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("अध्याय ${chapter.chapterNumber}", style = MaterialTheme.typography.labelMedium, color = BrightLavender)
                                StatusBadgePill(
                                    text = chapter.verificationStatus.badgeHi,
                                    isSuccess = chapter.isContentReady && chapter.verificationStatus == VerificationStatus.SYLLABUS_ALIGNED,
                                    isWarning = chapter.verificationStatus != VerificationStatus.SYLLABUS_ALIGNED
                                )
                            }
                            Text(chapter.titleHi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(chapter.titleEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (chapter.isContentReady) "नोट्स • ${chapter.mcqs.size} MCQ • PDF" else "कंटेंट जल्द उपलब्ध होगा",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (chapter.isContentReady) MintSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (progress?.isCompleted == true) {
                                    StatusBadgePill("पूर्ण", isSuccess = true)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChapterDetailScreen(
    chapterId: String,
    state: StudyDashboardUiState,
    onBack: () -> Unit,
    onToggleComplete: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onStartChapterTest: (String) -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val chapter = state.chapters.find { it.id == chapterId }
    val progress = state.chapterProgress[chapterId]
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("नोट्स एवं परिचय", "प्रश्नोत्तर", "20 MCQ व व्याख्या", "पुनरावृत्ति व आरेख")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        StudyTopBar(
            title = chapter?.titleHi ?: "अध्याय विवरण",
            breadcrumb = chapter?.syllabusReference ?: "UP Board",
            onBack = onBack,
            trailingAction = {
                if (chapter != null) {
                    Row {
                        IconButton(
                            onClick = { onToggleBookmark(chapter.id) },
                            modifier = Modifier.testTag("bookmark_chapter_btn")
                        ) {
                            Icon(
                                imageVector = if (progress?.isBookmarked == true) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "नोट्स सहेजें",
                                tint = BrightLavender
                            )
                        }
                        IconButton(
                            onClick = { onToggleComplete(chapter.id) },
                            modifier = Modifier.testTag("complete_chapter_btn")
                        ) {
                            Icon(
                                imageVector = if (progress?.isCompleted == true) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                contentDescription = "पूर्ण चिह्नित करें",
                                tint = if (progress?.isCompleted == true) MintSuccess else BrightLavender
                            )
                        }
                    }
                }
            }
        )

        if (chapter == null || !chapter.isContentReady) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("कंटेंट जल्द उपलब्ध होगा", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "हम केवल सत्यापित UPMSP पाठ्यक्रम के अनुसार ही सामग्री प्रकाशित करते हैं। एडमिन पैनल से नया अध्याय जोड़ा जा सकता है।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            return
        }

        // Action bar: PDF Download / Print / Practice Test
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val result = PdfExportHelper.generateChapterNotesPdf(context, chapter)
                    result.onSuccess { file ->
                        PdfExportHelper.sharePdfFile(context, file, chapter.titleHi)
                    }.onFailure {
                        Toast.makeText(context, "PDF बनाने में त्रुटि: ${it.message}", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                modifier = Modifier.weight(1f).testTag("download_pdf_btn")
            ) {
                Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(6.dp))
                Text("PDF शेयर/सेव", maxLines = 1)
            }
            OutlinedButton(
                onClick = {
                    val result = PdfExportHelper.generateChapterNotesPdf(context, chapter)
                    result.onSuccess { file ->
                        PdfExportHelper.printPdfFile(context, file, "StudySmart_${chapter.titleHi}")
                    }.onFailure {
                        Toast.makeText(context, "प्रिंट तैयार नहीं हो सका", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.testTag("print_pdf_btn")
            ) {
                Icon(Icons.Default.Print, contentDescription = "प्रिंट करें", modifier = Modifier.size(16.dp))
                Spacer(Modifier.size(4.dp))
                Text("प्रिंट")
            }
        }

        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = BrightLavender,
            edgePadding = 12.dp
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, maxLines = 1) }
                )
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
                        StatusBadgePill(chapter.verificationStatus.badgeHi, isSuccess = chapter.verificationStatus == VerificationStatus.SYLLABUS_ALIGNED, isWarning = chapter.verificationStatus != VerificationStatus.SYLLABUS_ALIGNED)
                    }
                    item {
                        SectionCard("1. अध्याय परिचय", listOf(chapter.introduction))
                    }
                    if (chapter.learningObjectives.isNotEmpty()) {
                        item {
                            SectionCard("2. सीखने के उद्देश्य", chapter.learningObjectives.map { "• $it" })
                        }
                    }
                    if (chapter.simpleHindiNotes.isNotEmpty()) {
                        item {
                            SectionCard("3. सरल हिंदी नोट्स", chapter.simpleHindiNotes)
                        }
                    }
                    if (chapter.definitions.isNotEmpty()) {
                        item {
                            SectionCard(
                                "4. महत्वपूर्ण परिभाषाएँ",
                                chapter.definitions.map { "• ${it.term}: ${it.meaningHi}" }
                            )
                        }
                    }
                    if (chapter.examples.isNotEmpty()) {
                        item {
                            SectionCard("5. प्रमुख उदाहरण", chapter.examples)
                        }
                    }
                }
                1 -> {
                    if (chapter.solvedQuestions.isNotEmpty()) {
                        item {
                            Text("6. हल किए गए प्रश्न", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrightLavender)
                        }
                        items(chapter.solvedQuestions) { sq ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("प्र: ${sq.question}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    sq.steps.forEach { step ->
                                        Text("→ $step", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Text("उत्तर: ${sq.answer}", style = MaterialTheme.typography.bodyMedium, color = MintSuccess, fontWeight = FontWeight.Medium)
                                }
                            }
                        }
                    }
                    if (chapter.shortQuestions.isNotEmpty()) {
                        item {
                            Text("7. लघु उत्तरीय प्रश्न", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrightLavender)
                        }
                        items(chapter.shortQuestions) { q ->
                            SectionCard(q.question, listOf("उत्तर: ${q.answer}"))
                        }
                    }
                    if (chapter.longQuestions.isNotEmpty()) {
                        item {
                            Text("8. दीर्घ उत्तरीय प्रश्न", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrightLavender)
                        }
                        items(chapter.longQuestions) { q ->
                            SectionCard(q.question, listOf("उत्तर: ${q.answer}"))
                        }
                    }
                }
                2 -> {
                    item {
                        Button(
                            onClick = { onStartChapterTest("test_ch_${chapter.id}") },
                            enabled = chapter.mcqs.isNotEmpty(),
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                            modifier = Modifier.fillMaxWidth().testTag("start_chapter_mcq_test_btn")
                        ) {
                            Icon(Icons.Default.Quiz, contentDescription = null)
                            Spacer(Modifier.size(8.dp))
                            Text("टाइमर के साथ ऑनलाइन टेस्ट दें (${chapter.mcqs.size} प्रश्न)")
                        }
                    }
                    items(chapter.mcqs.withIndex().toList(), key = { it.value.id }) { (idx, mcq) ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("प्र.${idx + 1}. ${mcq.question}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                mcq.options.forEachIndexed { optIdx, opt ->
                                    val isRight = optIdx == mcq.correctIndex
                                    Text(
                                        text = "${'A' + optIdx}. $opt",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (isRight) MintSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontWeight = if (isRight) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                                Text("सही उत्तर व्याख्या: ${mcq.explanationHi}", style = MaterialTheme.typography.bodySmall, color = BrightLavender)
                            }
                        }
                    }
                }
                3 -> {
                    if (chapter.quickRevisionPoints.isNotEmpty()) {
                        item {
                            SectionCard(
                                "10. त्वरित पुनरावृत्ति नोट्स",
                                chapter.quickRevisionPoints.map { "✓ $it" }
                            )
                        }
                    }
                    if (chapter.diagramSpec != null) {
                        item {
                            ChapterDiagramCard(chapter.diagramSpec)
                        }
                    }
                    val relatedFormulas = state.formulas.filter { it.id in chapter.formulaIds }
                    if (relatedFormulas.isNotEmpty()) {
                        item {
                            Text("11. इस अध्याय के मुख्य सूत्र", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrightLavender)
                        }
                        items(relatedFormulas, key = { it.id }) { f ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                border = BorderStroke(1.dp, ElectricViolet.copy(alpha = 0.4f))
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(f.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(f.expression, style = MaterialTheme.typography.titleMedium, color = BrightLavender, fontWeight = FontWeight.Bold)
                                    Text(f.exampleHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun SectionCard(title: String, lines: List<String>) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = BrightLavender, fontWeight = FontWeight.Bold)
            lines.forEach { line ->
                Text(line, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}
