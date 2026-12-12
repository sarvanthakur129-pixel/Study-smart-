package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.DiagramSpec
import com.example.model.DiagramType
import com.example.ui.theme.AmberNotice
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.DeepIndigoViolet
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.NeonOrchid
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.SkyAccent

@Composable
fun StudyTopBar(
    title: String,
    breadcrumb: String? = null,
    onBack: (() -> Unit)? = null,
    trailingAction: @Composable (() -> Unit)? = null
) {
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBack != null) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("top_bar_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "वापस जाएँ",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            } else {
                Spacer(Modifier.width(8.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                if (!breadcrumb.isNullOrBlank()) {
                    Text(
                        text = breadcrumb,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            trailingAction?.invoke()
        }
    }
}

@Composable
fun GradientFeatureCard(
    title: String,
    subtitle: String,
    badge: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "gradient_card",
    gradientColors: List<Color> = listOf(RoyalPurple, DeepIndigoViolet)
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, ElectricViolet.copy(alpha = 0.45f)),
        shadowElevation = 6.dp
    ) {
        Box(
            modifier = Modifier
                .background(Brush.linearGradient(gradientColors))
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = BrightLavender,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Surface(
                        color = Color.Black.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = BrightLavender,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.85f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun DemoModeBanner(
    text: String,
    onSetupClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, AmberNotice.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CloudOff,
                contentDescription = "डेमो मोड",
                tint = AmberNotice,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = onSetupClick) {
                Text("सेटअप देखें", color = BrightLavender)
            }
        }
    }
}

@Composable
fun StatusBadgePill(
    text: String,
    isSuccess: Boolean = false,
    isWarning: Boolean = false
) {
    val bg = when {
        isSuccess -> MintSuccess.copy(alpha = 0.16f)
        isWarning -> AmberNotice.copy(alpha = 0.16f)
        else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
    }
    val fg = when {
        isSuccess -> MintSuccess
        isWarning -> AmberNotice
        else -> BrightLavender
    }
    Surface(
        color = bg,
        shape = RoundedCornerShape(50),
        border = BorderStroke(0.5.dp, fg.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (isSuccess) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = fg, modifier = Modifier.size(13.dp))
            } else if (isWarning) {
                Icon(Icons.Default.Info, contentDescription = null, tint = fg, modifier = Modifier.size(13.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = fg
            )
        }
    }
}

@Composable
fun ChapterDiagramCard(spec: DiagramSpec) {
    if (spec.type == DiagramType.NONE) return
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = spec.title,
                style = MaterialTheme.typography.titleSmall,
                color = BrightLavender,
                fontWeight = FontWeight.Bold
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0D0C14))
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(150.dp).padding(12.dp)) {
                    when (spec.type) {
                        DiagramType.STATES_OF_MATTER -> {
                            // 3 boxes: Solid, Liquid, Gas with connecting arrows
                            val boxW = size.width * 0.24f
                            val boxH = size.height * 0.45f
                            val topY = size.height * 0.28f
                            drawRoundRect(
                                color = ElectricViolet.copy(alpha = 0.25f),
                                topLeft = Offset(8f, topY),
                                size = Size(boxW, boxH),
                                style = Stroke(width = 3f)
                            )
                            drawRoundRect(
                                color = SkyAccent.copy(alpha = 0.25f),
                                topLeft = Offset(size.width * 0.38f, topY),
                                size = Size(boxW, boxH),
                                style = Stroke(width = 3f)
                            )
                            drawRoundRect(
                                color = NeonOrchid.copy(alpha = 0.25f),
                                topLeft = Offset(size.width * 0.74f, topY),
                                size = Size(boxW, boxH),
                                style = Stroke(width = 3f)
                            )
                            // Tightly packed circles in solid
                            for (r in 0..2) {
                                for (c in 0..2) {
                                    drawCircle(
                                        color = BrightLavender,
                                        radius = 5f,
                                        center = Offset(24f + c * 16f, topY + 18f + r * 16f)
                                    )
                                }
                            }
                            // Medium circles in liquid
                            listOf(
                                Offset(size.width * 0.43f, topY + 22f),
                                Offset(size.width * 0.49f, topY + 34f),
                                Offset(size.width * 0.55f, topY + 24f),
                                Offset(size.width * 0.46f, topY + 48f),
                                Offset(size.width * 0.53f, topY + 50f)
                            ).forEach { drawCircle(color = SkyAccent, radius = 5f, center = it) }
                            // Sparse circles in gas
                            listOf(
                                Offset(size.width * 0.79f, topY + 18f),
                                Offset(size.width * 0.90f, topY + 36f),
                                Offset(size.width * 0.82f, topY + 54f)
                            ).forEach { drawCircle(color = NeonOrchid, radius = 5f, center = it) }
                            // Arrows
                            drawLine(MintSuccess, Offset(boxW + 14f, size.height * 0.5f), Offset(size.width * 0.37f, size.height * 0.5f), strokeWidth = 3f)
                            drawLine(MintSuccess, Offset(size.width * 0.63f, size.height * 0.5f), Offset(size.width * 0.73f, size.height * 0.5f), strokeWidth = 3f)
                            // Sublimation arc
                            val path = Path().apply {
                                moveTo(boxW * 0.5f, topY - 4f)
                                quadraticTo(size.width * 0.5f, 4f, size.width * 0.86f, topY - 4f)
                            }
                            drawPath(path, color = AmberNotice, style = Stroke(width = 2.5f))
                        }
                        DiagramType.DISTANCE_TIME_GRAPH -> {
                            // Axes + straight uniform motion line
                            val origin = Offset(36f, size.height - 22f)
                            drawLine(Color.White.copy(alpha = 0.7f), origin, Offset(36f, 12f), strokeWidth = 3f)
                            drawLine(Color.White.copy(alpha = 0.7f), origin, Offset(size.width - 16f, size.height - 22f), strokeWidth = 3f)
                            drawLine(ElectricViolet, origin, Offset(size.width - 36f, 24f), strokeWidth = 5f)
                            drawLine(MintSuccess.copy(alpha = 0.7f), Offset(size.width * 0.55f, size.height - 22f), Offset(size.width * 0.55f, size.height * 0.44f), strokeWidth = 2f)
                            drawLine(MintSuccess.copy(alpha = 0.7f), Offset(36f, size.height * 0.44f), Offset(size.width * 0.55f, size.height * 0.44f), strokeWidth = 2f)
                        }
                        DiagramType.PLANT_ANIMAL_CELL -> {
                            // Cell membrane + nucleus + mitochondria + vacuole
                            drawRoundRect(
                                color = MintSuccess.copy(alpha = 0.8f),
                                topLeft = Offset(size.width * 0.16f, 10f),
                                size = Size(size.width * 0.68f, size.height - 20f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(28f, 28f),
                                style = Stroke(width = 4f)
                            )
                            drawCircle(
                                color = ElectricViolet.copy(alpha = 0.45f),
                                radius = 26f,
                                center = Offset(size.width * 0.38f, size.height * 0.48f)
                            )
                            drawCircle(
                                color = BrightLavender,
                                radius = 8f,
                                center = Offset(size.width * 0.38f, size.height * 0.48f)
                            )
                            drawOval(
                                color = SkyAccent.copy(alpha = 0.5f),
                                topLeft = Offset(size.width * 0.54f, size.height * 0.25f),
                                size = Size(68f, 44f)
                            )
                            drawOval(
                                color = AmberNotice,
                                topLeft = Offset(size.width * 0.56f, size.height * 0.64f),
                                size = Size(42f, 20f),
                                style = Stroke(width = 3f)
                            )
                        }
                        DiagramType.RIGHT_TRIANGLE_PYTHAGORAS -> {
                            val p1 = Offset(size.width * 0.25f, size.height - 20f)
                            val p2 = Offset(size.width * 0.72f, size.height - 20f)
                            val p3 = Offset(size.width * 0.25f, 22f)
                            val triangle = Path().apply {
                                moveTo(p1.x, p1.y)
                                lineTo(p2.x, p2.y)
                                lineTo(p3.x, p3.y)
                                close()
                            }
                            drawPath(triangle, color = ElectricViolet.copy(alpha = 0.22f))
                            drawPath(triangle, color = NeonOrchid, style = Stroke(width = 4f))
                            drawRect(
                                color = MintSuccess,
                                topLeft = Offset(p1.x, p1.y - 18f),
                                size = Size(18f, 18f),
                                style = Stroke(width = 2.5f)
                            )
                        }
                        DiagramType.NONE -> Unit
                    }
                }
            }
            Text(
                text = spec.caption,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun FirebaseAndGeminiSetupDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        title = {
            Text(
                text = "Firebase और Gemini सेटअप जानकारी",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "अभी STUDY SMART ऑफ़लाइन डेमो मोड में चल रहा है क्योंकि Firebase सेटअप सक्रिय नहीं है।",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "• अभी उपलब्ध: कक्षा 9–12 संरचना, कक्षा 9 हिंदी नोट्स, PDF डाउनलोड/प्रिंट, टाइमर MCQ टेस्ट, टाइमटेबल, सूत्र पुस्तकालय, एडमिन पैनल (लोकल) तथा डेमो AI शिक्षक व फोटो सॉल्वर।",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "• क्लाउड और लाइव AI के लिए: AI Studio में Firebase (Firestore + Google Auth + Firebase AI Logic) सक्षम करने पर वास्तविक Gemini उत्तर और क्लाउड सिंक जुड़ जाएंगे।",
                    style = MaterialTheme.typography.bodySmall,
                    color = BrightLavender
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("समझ गया", color = BrightLavender)
            }
        }
    )
}
