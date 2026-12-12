package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.School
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.activity.compose.BackHandler
import com.example.R
import com.example.data.local.StudentPreferences
import com.example.model.AcademicStream
import com.example.model.BoardClass
import com.example.model.StudentProfile
import com.example.model.SubjectItem
import com.example.ui.components.StudyTopBar
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.DeepIndigoViolet
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.RoyalPurple
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val scale = remember { Animatable(0.82f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        scale.animateTo(1f, animationSpec = tween(700))
        alpha.animateTo(1f, animationSpec = tween(550))
        delay(850)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(ObsidianBlack, DeepIndigoViolet.copy(alpha = 0.55f), ObsidianBlack)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(32.dp)
                .scale(scale.value)
        ) {
            Surface(
                shape = CircleShape,
                border = BorderStroke(2.dp, ElectricViolet),
                shadowElevation = 12.dp,
                modifier = Modifier.size(136.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_splash_emblem_1797005417404),
                    contentDescription = "STUDY SMART लोगो",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Text(
                text = "STUDY SMART",
                style = MaterialTheme.typography.displaySmall,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "UP Board (UPMSP) • कक्षा 9 से 12",
                style = MaterialTheme.typography.titleMedium,
                color = BrightLavender,
                modifier = Modifier.alpha(alpha.value)
            )
            Text(
                text = "सरल हिंदी नोट्स • AI शिक्षक • ऑनलाइन टेस्ट",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(alpha.value)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ClassAndSubjectSetupScreen(
    currentProfile: StudentProfile,
    allSubjects: List<SubjectItem>,
    onBack: () -> Unit,
    onSave: (name: String, classNum: Int, streamId: String, selectedIds: Set<String>) -> Unit
) {
    BackHandler { onBack() }

    var name by remember(currentProfile) { mutableStateOf(currentProfile.name) }
    var selectedClass by remember(currentProfile) { mutableIntStateOf(currentProfile.classNumber) }
    var selectedStream by remember(currentProfile) { mutableStateOf(currentProfile.streamId) }
    var selectedSubjects by remember(currentProfile) { mutableStateOf(currentProfile.selectedSubjectIds) }

    val availableSubjects = remember(selectedClass, selectedStream, allSubjects) {
        val stream = if (selectedClass <= 10) "general" else selectedStream
        allSubjects.filter { it.classNumber == selectedClass && it.streamId == stream && it.isPublished }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        StudyTopBar(
            title = "कक्षा और विषय चुनें",
            breadcrumb = "UP Board (UPMSP) संयोजन",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("विद्यार्थी का नाम") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("student_name_input")
            )

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.School, contentDescription = null, tint = BrightLavender)
                    Column {
                        Text("शिक्षा बोर्ड: UP Board (UPMSP)", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                        Text("हिंदी माध्यम (English में भी हिंदी व्याख्या)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("अपनी कक्षा चुनें:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BoardClass.entries.forEach { bc ->
                        FilterChip(
                            selected = selectedClass == bc.number,
                            onClick = {
                                selectedClass = bc.number
                                val nextStream = if (bc.hasStreams && selectedStream == "general") "science"
                                else if (!bc.hasStreams) "general" else selectedStream
                                selectedStream = nextStream
                                selectedSubjects = StudentPreferences.defaultSubjectSelection(bc.number, nextStream)
                            },
                            label = { Text(bc.labelHi) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = RoyalPurple,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("select_class_${bc.number}")
                        )
                    }
                }
            }

            if (selectedClass >= 11) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("अपना वर्ग (Stream) चुनें:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    listOf(AcademicStream.SCIENCE, AcademicStream.ARTS, AcademicStream.COMMERCE).forEach { stream ->
                        val isSelected = selectedStream == stream.id
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    selectedStream = stream.id
                                    selectedSubjects = StudentPreferences.defaultSubjectSelection(selectedClass, stream.id)
                                }
                                .testTag("select_stream_${stream.id}"),
                            color = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            else MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) ElectricViolet else MaterialTheme.colorScheme.outlineVariant
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(stream.labelHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(stream.subtitleHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (isSelected) {
                                    Icon(Icons.Default.Check, contentDescription = "चयनित", tint = MintSuccess)
                                }
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "अपने विषय चुनें (केवल अपने संयोजन वाले विषय चुनें):",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                availableSubjects.forEach { subject ->
                    val checked = subject.id in selectedSubjects
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                selectedSubjects = if (checked && selectedSubjects.size > 1) {
                                    selectedSubjects - subject.id
                                } else {
                                    selectedSubjects + subject.id
                                }
                            }
                            .testTag("toggle_subject_${subject.id}"),
                        color = if (checked) MaterialTheme.colorScheme.surfaceContainerHigh else MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, if (checked) ElectricViolet else MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(subject.nameHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Medium)
                                Text(subject.descriptionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            if (checked) {
                                Icon(Icons.Default.Check, contentDescription = "चयनित", tint = MintSuccess)
                            }
                        }
                    }
                }
            }
        }

        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp
        ) {
            Button(
                onClick = {
                    val finalStream = if (selectedClass <= 10) "general" else selectedStream
                    onSave(name, selectedClass, finalStream, selectedSubjects)
                    onBack()
                },
                colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp)
                    .testTag("save_class_setup_button")
            ) {
                Text("चयन सहेजें और आगे बढ़ें", style = MaterialTheme.typography.titleMedium, color = Color.White)
            }
        }
    }
}
