package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.OndemandVideo
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import com.example.model.FormulaItem
import com.example.model.VideoLessonItem
import com.example.ui.components.StatusBadgePill
import com.example.ui.components.StudyTopBar
import com.example.ui.theme.AmberNotice
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.RoyalPurple
import com.example.viewmodel.StudyDashboardUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FormulaLibraryScreen(
    formulas: List<FormulaItem>,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var searchQuery by remember { mutableStateOf("") }
    var selectedSubject by remember { mutableStateOf("सभी") }
    val subjects = remember(formulas) { listOf("सभी") + formulas.map { it.subjectNameHi }.distinct() }

    val filtered = remember(formulas, searchQuery, selectedSubject) {
        formulas.filter { item ->
            val matchesSubject = selectedSubject == "सभी" || item.subjectNameHi == selectedSubject
            val q = searchQuery.trim().lowercase()
            val matchesSearch = q.isEmpty() ||
                item.titleHi.lowercase().contains(q) ||
                item.chapterTitleHi.lowercase().contains(q) ||
                item.expression.lowercase().contains(q)
            matchesSubject && matchesSearch
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        StudyTopBar(
            title = "सूत्र पुस्तकालय (Formulas)",
            breadcrumb = "गणित एवं विज्ञान • प्रतीक व मात्रक सहित",
            onBack = onBack
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                placeholder = { Text("सूत्र, अध्याय या संकेत खोजें...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("formula_search_input")
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                subjects.forEach { sub ->
                    FilterChip(
                        selected = selectedSubject == sub,
                        onClick = { selectedSubject = sub },
                        label = { Text(sub) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalPurple, selectedLabelColor = Color.White)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (filtered.isEmpty()) {
                item {
                    Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                        Text("कोई मिलता-जुलता सूत्र नहीं मिला।", modifier = Modifier.padding(20.dp))
                    }
                }
            } else {
                items(filtered, key = { it.id }) { formula ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("${formula.subjectNameHi} • ${formula.chapterTitleHi}", style = MaterialTheme.typography.labelSmall, color = BrightLavender)
                                StatusBadgePill("कक्षा ${formula.classNumber}")
                            }
                            Text(formula.titleHi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFF0E0C17),
                                border = BorderStroke(1.dp, ElectricViolet.copy(alpha = 0.55f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Default.Functions, contentDescription = null, tint = BrightLavender)
                                    Text(formula.expression, style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                            Text("प्रतीक एवं मात्रक:", style = MaterialTheme.typography.labelMedium, color = BrightLavender)
                            formula.symbolsAndUnits.forEach { line ->
                                Text("• $line", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text("उदाहरण: ${formula.exampleHi}", style = MaterialTheme.typography.bodySmall, color = MintSuccess)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VideoLessonsScreen(
    videos: List<VideoLessonItem>,
    classNumber: Int,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    var subjectFilter by remember { mutableStateOf("सभी") }
    val subjectNames = remember(videos) { listOf("सभी") + videos.map { it.subjectNameHi }.distinct() }

    val filteredVideos = remember(videos, subjectFilter) {
        videos.filter { it.isPublished && (subjectFilter == "सभी" || it.subjectNameHi == subjectFilter) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        StudyTopBar(
            title = "अध्याय-वार वीडियो पाठ",
            breadcrumb = "UP Board कक्षा $classNumber • YouTube सत्यापित लिंक",
            onBack = onBack
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                subjectNames.forEach { name ->
                    FilterChip(
                        selected = subjectFilter == name,
                        onClick = { subjectFilter = name },
                        label = { Text(name) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalPurple, selectedLabelColor = Color.White)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredVideos, key = { it.id }) { video ->
                val hasValidUrl = !video.youtubeUrl.isNullOrBlank()
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${video.subjectNameHi} • ${video.chapterTitleHi}", style = MaterialTheme.typography.labelSmall, color = BrightLavender)
                            if (!video.durationText.isNullOrBlank()) {
                                StatusBadgePill(video.durationText)
                            }
                        }
                        Text(video.titleHi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(video.descriptionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                        if (hasValidUrl) {
                            Button(
                                onClick = {
                                    try {
                                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(video.youtubeUrl))
                                        context.startActivity(intent)
                                    } catch (_: Exception) {
                                        Toast.makeText(context, "वीडियो लिंक खोलने में समस्या हुई", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null)
                                Spacer(Modifier.size(6.dp))
                                Text("YouTube पर वीडियो देखें")
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = AmberNotice.copy(alpha = 0.14f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Default.OndemandVideo, contentDescription = null, tint = AmberNotice, modifier = Modifier.size(18.dp))
                                    Text(
                                        text = "वीडियो जल्द उपलब्ध होगा",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = AmberNotice
                                    )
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
fun GlobalSearchScreen(
    query: String,
    state: StudyDashboardUiState,
    onQueryChange: (String) -> Unit,
    onOpenSubject: (String) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenFormulas: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val q = query.trim().lowercase()
    val matchedSubjects = remember(state.subjects, q) {
        if (q.isEmpty()) emptyList()
        else state.subjects.filter { it.isPublished && (it.nameHi.lowercase().contains(q) || it.nameEn.lowercase().contains(q)) }
    }
    val matchedChapters = remember(state.chapters, q) {
        if (q.isEmpty()) emptyList()
        else state.chapters.filter {
            it.isPublished && (
                it.titleHi.lowercase().contains(q) ||
                    it.titleEn.lowercase().contains(q) ||
                    it.introduction.lowercase().contains(q) ||
                    it.simpleHindiNotes.any { n -> n.lowercase().contains(q) }
                )
        }
    }
    val matchedFormulas = remember(state.formulas, q) {
        if (q.isEmpty()) emptyList()
        else state.formulas.filter {
            it.titleHi.lowercase().contains(q) ||
                it.chapterTitleHi.lowercase().contains(q) ||
                it.expression.lowercase().contains(q)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        StudyTopBar(title = "खोजें (Global Search)", breadcrumb = "कक्षा • विषय • अध्याय • सूत्र", onBack = onBack)

        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            placeholder = { Text("जैसे: पदार्थ, गति, कोशिका, Tense, बहुपद...") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .testTag("global_search_input")
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (q.isEmpty()) {
                item {
                    Text("सुझाव: 'पदार्थ', 'गति', 'कोशिका', 'संख्या', 'Tense', 'कबीर' टाइप करें।", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else if (matchedSubjects.isEmpty() && matchedChapters.isEmpty() && matchedFormulas.isEmpty()) {
                item {
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                        Text("'$query' के लिए कोई परिणाम नहीं मिला।", modifier = Modifier.padding(20.dp))
                    }
                }
            } else {
                if (matchedSubjects.isNotEmpty()) {
                    item { Text("विषय (${matchedSubjects.size})", style = MaterialTheme.typography.titleSmall, color = BrightLavender) }
                    items(matchedSubjects, key = { it.id }) { sub ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onOpenSubject(sub.id) },
                            color = MaterialTheme.colorScheme.surfaceContainer
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(sub.nameHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("कक्षा ${sub.classNumber} • ${sub.descriptionHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
                if (matchedChapters.isNotEmpty()) {
                    item { Text("अध्याय व नोट्स (${matchedChapters.size})", style = MaterialTheme.typography.titleSmall, color = BrightLavender) }
                    items(matchedChapters, key = { it.id }) { ch ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onOpenChapter(ch.id) },
                            color = MaterialTheme.colorScheme.surfaceContainer
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(ch.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("कक्षा ${ch.classNumber} • ${ch.syllabusReference}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
                if (matchedFormulas.isNotEmpty()) {
                    item { Text("सूत्र (${matchedFormulas.size})", style = MaterialTheme.typography.titleSmall, color = BrightLavender) }
                    items(matchedFormulas, key = { it.id }) { f ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { onOpenFormulas() },
                            color = MaterialTheme.colorScheme.surfaceContainer
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(f.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(f.expression, style = MaterialTheme.typography.bodySmall, color = MintSuccess)
                            }
                        }
                    }
                }
            }
        }
    }
}
