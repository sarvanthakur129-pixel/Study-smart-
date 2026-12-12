package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.TimetableSession
import com.example.ui.components.StatusBadgePill
import com.example.ui.theme.AmberNotice
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.CoralError
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.RoyalPurple

private val DAYS_HI = listOf("सोम", "मंगल", "बुध", "गुरु", "शुक्र", "शनि", "रवि")

@Composable
fun TimetableScreen(
    sessions: List<TimetableSession>,
    onToggleComplete: (TimetableSession) -> Unit,
    onUpsertSession: (TimetableSession) -> Unit,
    onDeleteSession: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedDay by remember { mutableIntStateOf(1) }
    var editingSession by remember { mutableStateOf<TimetableSession?>(null) }
    var showEditor by remember { mutableStateOf(false) }

    val daySessions = remember(sessions, selectedDay) {
        sessions.filter { it.dayOfWeek == selectedDay }
    }
    val completedCount = daySessions.count { it.isCompleted }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingSession = null
                    showEditor = true
                },
                containerColor = ElectricViolet,
                contentColor = Color.White,
                modifier = Modifier.testTag("add_timetable_session_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "नया सत्र जोड़ें")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("दैनिक एवं साप्ताहिक समय-सारणी", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "संतुलित पढ़ाई और विश्राम (ब्रेक) के साथ अपनी योजना बनाएं।",
                        style = MaterialTheme.typography.bodySmall,
                        color = BrightLavender
                    )
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(DAYS_HI.withIndex().toList()) { (idx, dayName) ->
                        val dayNum = idx + 1
                        FilterChip(
                            selected = selectedDay == dayNum,
                            onClick = { selectedDay = dayNum },
                            label = { Text(dayName) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = RoyalPurple,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("timetable_day_$dayNum")
                        )
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("${DAYS_HI[selectedDay - 1]}वार की योजना", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        StatusBadgePill("पूर्ण: $completedCount / ${daySessions.size}", isSuccess = daySessions.isNotEmpty() && completedCount == daySessions.size)
                    }
                }
            }

            if (daySessions.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "इस दिन कोई अध्ययन सत्र नहीं है। नीचे '+' बटन से नया विषय या ब्रेक जोड़ें।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                items(daySessions, key = { it.id }) { session ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onToggleComplete(session) },
                        color = if (session.isBreak) MaterialTheme.colorScheme.surfaceContainerHigh else MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(
                            1.dp,
                            if (session.isBreak) AmberNotice.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            IconButton(
                                onClick = { onToggleComplete(session) },
                                modifier = Modifier.testTag("toggle_tt_${session.id}")
                            ) {
                                Icon(
                                    imageVector = when {
                                        session.isCompleted -> Icons.Default.CheckCircle
                                        session.isBreak -> Icons.Default.Coffee
                                        else -> Icons.Default.RadioButtonUnchecked
                                    },
                                    contentDescription = "पूर्ण स्थिति",
                                    tint = if (session.isCompleted) MintSuccess else if (session.isBreak) AmberNotice else BrightLavender
                                )
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(session.timeSlot, style = MaterialTheme.typography.labelSmall, color = BrightLavender)
                                Text(session.subjectName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(session.topic, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = {
                                editingSession = session
                                showEditor = true
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "संपादित करें", tint = BrightLavender)
                            }
                            IconButton(onClick = { onDeleteSession(session.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "हटाएँ", tint = CoralError)
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.size(72.dp)) }
        }
    }

    if (showEditor) {
        TimetableEditorDialog(
            initial = editingSession,
            defaultDay = selectedDay,
            onDismiss = { showEditor = false },
            onSave = { saved ->
                onUpsertSession(saved)
                showEditor = false
            }
        )
    }
}

@Composable
private fun TimetableEditorDialog(
    initial: TimetableSession?,
    defaultDay: Int,
    onDismiss: () -> Unit,
    onSave: (TimetableSession) -> Unit
) {
    var timeSlot by remember { mutableStateOf(initial?.timeSlot ?: "07:00 – 08:00 शाम") }
    var subjectName by remember { mutableStateOf(initial?.subjectName ?: "") }
    var topic by remember { mutableStateOf(initial?.topic ?: "") }
    var isBreak by remember { mutableStateOf(initial?.isBreak ?: false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        title = { Text(if (initial == null) "नया अध्ययन सत्र जोड़ें" else "सत्र संपादित करें") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = timeSlot,
                    onValueChange = { timeSlot = it },
                    label = { Text("समय (जैसे 06:00 – 07:00 शाम)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = subjectName,
                    onValueChange = { subjectName = it },
                    label = { Text("विषय का नाम") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("tt_subject_input")
                )
                OutlinedTextField(
                    value = topic,
                    onValueChange = { topic = it },
                    label = { Text("अध्याय / लक्ष्य") },
                    modifier = Modifier.fillMaxWidth().testTag("tt_topic_input")
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isBreak, onCheckedChange = { isBreak = it })
                    Text("यह विश्राम / ब्रेक सत्र है")
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onSave(
                        TimetableSession(
                            id = initial?.id ?: 0L,
                            dayOfWeek = initial?.dayOfWeek ?: defaultDay,
                            timeSlot = timeSlot.ifBlank { "06:00 – 07:00" },
                            subjectName = subjectName.ifBlank { if (isBreak) "विश्राम ब्रेक" else "अध्ययन" },
                            topic = topic.ifBlank { "अभ्यास एवं पुनरावृत्ति" },
                            isBreak = isBreak,
                            isCompleted = initial?.isCompleted ?: false,
                            isDemo = false
                        )
                    )
                },
                modifier = Modifier.testTag("tt_save_btn")
            ) {
                Text("सहेजें", color = BrightLavender)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("रद्द करें")
            }
        }
    )
}
