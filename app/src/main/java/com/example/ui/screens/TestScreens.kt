package com.example.ui.screens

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.model.TestCategory
import com.example.model.TestDefinition
import com.example.ui.components.StatusBadgePill
import com.example.ui.components.StudyTopBar
import com.example.ui.theme.AmberNotice
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.CoralError
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.RoyalPurple
import com.example.viewmodel.StudyDashboardUiState
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TestCenterScreen(
    state: StudyDashboardUiState,
    onStartTest: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf<TestCategory?>(null) }
    var showHistory by remember { mutableStateOf(false) }

    val filteredTests = remember(state.tests, selectedCategory) {
        if (selectedCategory == null) state.tests else state.tests.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("ऑनलाइन अभ्यास टेस्ट", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(
                    "नोट: ये अभ्यास टेस्ट हैं, जब तक सत्यापित न हों इन्हें आधिकारिक UP Board प्रश्नपत्र न मानें।",
                    style = MaterialTheme.typography.bodySmall,
                    color = AmberNotice
                )
            }
        }

        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                FilterChip(
                    selected = !showHistory && selectedCategory == null,
                    onClick = { showHistory = false; selectedCategory = null },
                    label = { Text("सभी टेस्ट") },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalPurple, selectedLabelColor = Color.White)
                )
                TestCategory.entries.forEach { cat ->
                    FilterChip(
                        selected = !showHistory && selectedCategory == cat,
                        onClick = { showHistory = false; selectedCategory = cat },
                        label = { Text(cat.labelHi) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalPurple, selectedLabelColor = Color.White)
                    )
                }
                FilterChip(
                    selected = showHistory,
                    onClick = { showHistory = true },
                    leadingIcon = { Icon(Icons.Default.History, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text("इतिहास (${state.testResults.size})") },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = ElectricViolet, selectedLabelColor = Color.White)
                )
            }
        }

        if (showHistory) {
            if (state.testResults.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "अभी कोई टेस्ट परिणाम दर्ज नहीं है। ऊपर से कोई अभ्यास टेस्ट शुरू करें!",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                items(state.testResults, key = { it.id }) { res ->
                    val pct = if (res.totalQuestions > 0) (res.correctCount * 100) / res.totalQuestions else 0
                    val dateStr = remember(res.completedAtMillis) {
                        SimpleDateFormat("dd MMM, hh:mm a", Locale("hi", "IN")).format(Date(res.completedAtMillis))
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(res.testTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("${res.categoryName} • $dateStr", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            StatusBadgePill("${res.correctCount}/${res.totalQuestions} ($pct%)", isSuccess = pct >= 60)
                        }
                    }
                }
            }
        } else {
            items(filteredTests, key = { it.id }) { test ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusBadgePill(test.category.labelHi)
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Icon(Icons.Default.Timer, contentDescription = null, tint = BrightLavender, modifier = Modifier.size(16.dp))
                                Text("${test.durationMinutes} मिनट", style = MaterialTheme.typography.labelSmall, color = BrightLavender)
                            }
                        }
                        Text(test.titleHi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            "कुल प्रश्न: ${test.questions.size} MCQ • ${test.disclaimerHi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { onStartTest(test.id) },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                            modifier = Modifier.fillMaxWidth().testTag("start_test_${test.id}")
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null)
                            Spacer(Modifier.size(6.dp))
                            Text("टेस्ट शुरू करें")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ActiveTestScreen(
    test: TestDefinition?,
    onSubmitResult: (TestDefinition, Int, Int) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    if (test == null || test.questions.isEmpty()) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
            StudyTopBar("टेस्ट उपलब्ध नहीं", onBack = onBack)
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("यह टेस्ट अभी उपलब्ध नहीं है।")
            }
        }
        return
    }

    val totalSeconds = test.durationMinutes * 60
    var secondsLeft by remember(test.id) { mutableIntStateOf(totalSeconds) }
    var currentIndex by remember(test.id) { mutableIntStateOf(0) }
    val selectedAnswers = remember(test.id) { mutableStateMapOf<Int, Int>() }
    var isSubmitted by remember(test.id) { mutableStateOf(false) }

    LaunchedEffect(test.id, isSubmitted) {
        while (!isSubmitted && secondsLeft > 0) {
            delay(1000L)
            secondsLeft--
        }
        if (!isSubmitted && secondsLeft == 0) {
            val score = test.questions.indices.count { selectedAnswers[it] == test.questions[it].correctIndex }
            isSubmitted = true
            onSubmitResult(test, score, totalSeconds)
        }
    }

    fun submitNow() {
        if (!isSubmitted) {
            val score = test.questions.indices.count { selectedAnswers[it] == test.questions[it].correctIndex }
            isSubmitted = true
            onSubmitResult(test, score, totalSeconds - secondsLeft)
        }
    }

    val mm = secondsLeft / 60
    val ss = secondsLeft % 60

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        StudyTopBar(
            title = test.titleHi,
            breadcrumb = test.category.labelHi,
            onBack = onBack,
            trailingAction = {
                Surface(
                    color = if (secondsLeft < 60) CoralError.copy(alpha = 0.2f) else RoyalPurple.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = String.format(Locale.US, "%02d:%02d", mm, ss),
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        )

        if (!isSubmitted) {
            val q = test.questions[currentIndex]

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    "प्रश्न ${currentIndex + 1} / ${test.questions.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = BrightLavender
                )

                // Question palette dots
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    test.questions.indices.take(10).forEach { idx ->
                        val answered = selectedAnswers.containsKey(idx)
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        idx == currentIndex -> ElectricViolet
                                        answered -> MintSuccess.copy(alpha = 0.7f)
                                        else -> MaterialTheme.colorScheme.surfaceContainerHigh
                                    }
                                )
                                .clickable { currentIndex = idx },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${idx + 1}", style = MaterialTheme.typography.labelSmall, color = Color.White)
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = q.question,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth().padding(16.dp)
                    )
                }

                q.options.forEachIndexed { optIdx, opt ->
                    val isSelected = selectedAnswers[currentIndex] == optIdx
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedAnswers[currentIndex] = optIdx }
                            .testTag("test_option_$optIdx"),
                        color = if (isSelected) RoyalPurple.copy(alpha = 0.55f) else MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, if (isSelected) ElectricViolet else MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Text(
                            text = "${'A' + optIdx}. $opt",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { if (currentIndex > 0) currentIndex-- },
                    enabled = currentIndex > 0,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("पिछला")
                }
                if (currentIndex < test.questions.lastIndex) {
                    Button(
                        onClick = { currentIndex++ },
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("अगला")
                    }
                } else {
                    Button(
                        onClick = { submitNow() },
                        colors = ButtonDefaults.buttonColors(containerColor = MintSuccess),
                        modifier = Modifier.weight(1f).testTag("submit_test_btn")
                    ) {
                        Text("टेस्ट सबमिट करें", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            val score = test.questions.indices.count { selectedAnswers[it] == test.questions[it].correctIndex }
            val pct = (score * 100) / test.questions.size
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        border = BorderStroke(1.dp, MintSuccess)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MintSuccess, modifier = Modifier.size(44.dp))
                            Text("आपका स्कोर: $score / ${test.questions.size} ($pct%)", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            Text("परिणाम आपके प्रोफ़ाइल इतिहास में सहेज लिया गया है।", style = MaterialTheme.typography.bodySmall, color = BrightLavender)
                        }
                    }
                }
                items(test.questions.withIndex().toList()) { (idx, q) ->
                    val userAns = selectedAnswers[idx]
                    val isCorrect = userAns == q.correctIndex
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, if (isCorrect) MintSuccess.copy(alpha = 0.6f) else CoralError.copy(alpha = 0.6f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("प्र.${idx + 1}. ${q.question}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                text = "आपका उत्तर: ${userAns?.let { "${'A' + it}. ${q.options[it]}" } ?: "छोड़ा गया"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isCorrect) MintSuccess else CoralError
                            )
                            Text(
                                text = "सही उत्तर: ${'A' + q.correctIndex}. ${q.options[q.correctIndex]}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MintSuccess
                            )
                            Text("व्याख्या: ${q.explanationHi}", style = MaterialTheme.typography.bodySmall, color = BrightLavender)
                        }
                    }
                }
                item {
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("टेस्ट केंद्र पर लौटें")
                    }
                }
            }
        }
    }
}
