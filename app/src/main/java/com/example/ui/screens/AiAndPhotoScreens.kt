package com.example.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import com.example.R
import com.example.model.AiChatMessage
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.StudyTopBar
import com.example.ui.theme.AmberNotice
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.RoyalPurple
import com.example.viewmodel.AiUiState
import com.example.viewmodel.PhotoSolverUiState
import java.io.File

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiTeacherScreen(
    classNumber: Int,
    messages: List<AiChatMessage>,
    aiUiState: AiUiState,
    isLiveGeminiEnabled: Boolean,
    onAsk: (String) -> Unit,
    onClearChat: () -> Unit,
    onOpenSetupGuide: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        StudyTopBar(
            title = "AI शिक्षक (हिंदी माध्यम)",
            breadcrumb = "UP Board कक्षा $classNumber • ${if (isLiveGeminiEnabled) "Gemini AI" else "डेमो मोड"}",
            onBack = onBack,
            trailingAction = {
                IconButton(onClick = onClearChat, modifier = Modifier.testTag("clear_ai_chat_btn")) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "चैट साफ़ करें", tint = BrightLavender)
                }
            }
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            if (!isLiveGeminiEnabled) {
                DemoModeBanner(
                    text = "डेमो मोड: AI उत्तर के लिए Firebase AI Logic आवश्यक है। अभी नमूना शिक्षक उत्तर सक्रिय हैं।",
                    onSetupClick = onOpenSetupGuide
                )
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (msg.isFromUser) Arrangement.End else Arrangement.Start,
                    verticalAlignment = Alignment.Top
                ) {
                    if (!msg.isFromUser) {
                        Image(
                            painter = painterResource(id = R.drawable.img_ai_teacher_avatar_1797005418259),
                            contentDescription = "AI शिक्षक",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .size(34.dp)
                                .clip(CircleShape)
                        )
                    }
                    Column(
                        horizontalAlignment = if (msg.isFromUser) Alignment.End else Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(
                                topStart = 18.dp,
                                topEnd = 18.dp,
                                bottomStart = if (msg.isFromUser) 18.dp else 4.dp,
                                bottomEnd = if (msg.isFromUser) 4.dp else 18.dp
                            ),
                            color = if (msg.isFromUser) RoyalPurple else MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(
                                1.dp,
                                if (msg.isFromUser) ElectricViolet else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier.widthIn(max = 300.dp)
                        ) {
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (msg.isFromUser) Color.White else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                        if (msg.followUpSuggestions.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                msg.followUpSuggestions.forEach { prompt ->
                                    AssistChip(
                                        onClick = { onAsk(prompt) },
                                        label = { Text(prompt, style = MaterialTheme.typography.labelSmall) }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (aiUiState is AiUiState.Loading) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(8.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), color = ElectricViolet, strokeWidth = 2.dp)
                        Text("AI शिक्षक उत्तर तैयार कर रहे हैं...", style = MaterialTheme.typography.bodySmall, color = BrightLavender)
                    }
                }
            }

            if (aiUiState is AiUiState.Error) {
                item {
                    Text(
                        text = aiUiState.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Surface(color = MaterialTheme.colorScheme.surface, tonalElevation = 4.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("अपना प्रश्न हिंदी या English में लिखें...") },
                    maxLines = 3,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_teacher_input")
                )
                IconButton(
                    onClick = {
                        if (inputText.isNotBlank() && aiUiState !is AiUiState.Loading) {
                            val q = inputText
                            inputText = ""
                            onAsk(q)
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(ElectricViolet)
                        .testTag("ai_teacher_send_btn")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "प्रश्न भेजें", tint = Color.White)
                }
            }
        }
    }
}

@Composable
fun PhotoSolverScreen(
    classNumber: Int,
    selectedUri: Uri?,
    solverState: PhotoSolverUiState,
    isLiveGeminiEnabled: Boolean,
    onPhotoSelected: (Uri?) -> Unit,
    onSolvePhoto: (extraHint: String, simulateUnclear: Boolean) -> Unit,
    onOpenSetupGuide: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    var extraHint by remember { mutableStateOf("") }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            onPhotoSelected(uri)
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && pendingCameraUri != null) {
            onPhotoSelected(pendingCameraUri)
        }
    }

    fun launchCameraCapture() {
        val uri = createTempPhotoUri(context)
        pendingCameraUri = uri
        cameraLauncher.launch(uri)
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            launchCameraCapture()
        } else {
            Toast.makeText(context, "कैमरा अनुमति अस्वीकृत है; आप गैलरी से फोटो चुन सकते हैं।", Toast.LENGTH_LONG).show()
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
            title = "फोटो प्रश्न समाधान",
            breadcrumb = "UP Board कक्षा $classNumber • फोटो से हल",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (!isLiveGeminiEnabled) {
                DemoModeBanner(
                    text = "डेमो मोड: असली फोटो पहचान (Gemini Vision) के लिए Firebase AI Logic आवश्यक है। अभी नमूना चरण-दर-चरण हल दिखाया जाता है।",
                    onSetupClick = onOpenSetupGuide
                )
            }

            // Pick / Capture Box
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (selectedUri == null) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            Icons.Default.AddPhotoAlternate,
                            contentDescription = null,
                            tint = BrightLavender,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            "गणित, विज्ञान या किसी भी विषय के प्रश्न की फोटो चुनें",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "साफ़ रोशनी में ली गई सीधी फोटो से सबसे सटीक उत्तर मिलता है।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                                modifier = Modifier.weight(1f).testTag("pick_photo_gallery_btn")
                            ) {
                                Icon(Icons.Default.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.size(6.dp))
                                Text("गैलरी से चुनें")
                            }
                            OutlinedButton(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.CAMERA
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) launchCameraCapture()
                                    else cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                },
                                modifier = Modifier.weight(1f).testTag("capture_photo_camera_btn")
                            ) {
                                Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.size(6.dp))
                                Text("कैमरा")
                            }
                        }
                    }
                } else {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        AsyncImage(
                            model = selectedUri,
                            contentDescription = "चयनित प्रश्न की फोटो",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Black)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                modifier = Modifier.weight(1f).testTag("retake_photo_btn")
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.size(6.dp))
                                Text("दूसरी फोटो चुनें")
                            }
                        }
                    }
                }
            }

            if (selectedUri != null) {
                OutlinedTextField(
                    value = extraHint,
                    onValueChange = { extraHint = it },
                    label = { Text("विषय या प्रश्न का संकेत (वैकल्पिक, जैसे: विज्ञान गति)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("photo_hint_input")
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onSolvePhoto(extraHint, false) },
                        enabled = solverState !is PhotoSolverUiState.Analyzing,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                        modifier = Modifier.weight(1f).testTag("solve_photo_btn")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text("प्रश्न हल करें")
                    }
                    OutlinedButton(
                        onClick = { onSolvePhoto(extraHint, true) },
                        enabled = solverState !is PhotoSolverUiState.Analyzing,
                        modifier = Modifier.testTag("test_unclear_photo_btn")
                    ) {
                        Text("अस्पष्ट फोटो जांच")
                    }
                }
            }

            when (solverState) {
                PhotoSolverUiState.Idle -> Unit
                PhotoSolverUiState.Analyzing -> {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = ElectricViolet, modifier = Modifier.size(24.dp))
                            Text("प्रश्न पढ़ा जा रहा है और सरल हिंदी समाधान तैयार हो रहा है...", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
                is PhotoSolverUiState.Error -> {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(solverState.message, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(16.dp))
                    }
                }
                is PhotoSolverUiState.Solved -> {
                    val res = solverState.result
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, if (res.isUnclearWarning) AmberNotice else MintSuccess)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(
                                    imageVector = if (res.isUnclearWarning) Icons.Default.Warning else Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = if (res.isUnclearWarning) AmberNotice else MintSuccess
                                )
                                Text(res.detectedTopic, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            }
                            res.stepsHindi.forEach { step ->
                                Text(step, style = MaterialTheme.typography.bodyMedium)
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (res.isUnclearWarning) AmberNotice.copy(alpha = 0.14f) else MintSuccess.copy(alpha = 0.14f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "अंतिम उत्तर: ${res.finalAnswer}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (res.isUnclearWarning) AmberNotice else MintSuccess,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun createTempPhotoUri(context: Context): Uri {
    val photoDir = File(context.cacheDir, "photos").apply { mkdirs() }
    val photoFile = File(photoDir, "question_${System.currentTimeMillis()}.jpg")
    return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", photoFile)
}
