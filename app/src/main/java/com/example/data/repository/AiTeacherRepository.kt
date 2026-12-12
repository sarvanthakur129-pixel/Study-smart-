package com.example.data.repository

import android.net.Uri
import com.example.model.PhotoSolutionResult
import kotlinx.coroutines.delay

/**
 * Single AI repository interface so all AI Teacher & Photo Question Solver calls
 * stay cleanly decoupled. When Firebase AI Logic is enabled, a FirebaseAiTeacherRepository
 * can replace DemoAiTeacherRepository without changing UI or ViewModels.
 */
interface AiTeacherRepository {
    val isLiveGeminiEnabled: Boolean

    suspend fun askTeacher(
        question: String,
        classNumber: Int,
        subjectHint: String? = null
    ): String

    suspend fun solveQuestionFromPhoto(
        imageUri: Uri,
        extraHint: String,
        classNumber: Int,
        simulateUnclear: Boolean = false
    ): PhotoSolutionResult
}

class DemoAiTeacherRepository : AiTeacherRepository {
    override val isLiveGeminiEnabled: Boolean = false

    override suspend fun askTeacher(
        question: String,
        classNumber: Int,
        subjectHint: String?
    ): String {
        delay(550)
        val q = question.trim().lowercase()
        val header = "【डेमो AI शिक्षक • कक्षा $classNumber】\n"
        val footer = "\n\n✏️ अभ्यास प्रश्न: क्या आप बता सकते हैं कि इस अवधारणा का एक दैनिक जीवन उदाहरण क्या होगा?\n\nℹ️ नोट: वास्तविक Gemini AI उत्तरों के लिए Firebase AI Logic सेटअप आवश्यक है।"

        val body = when {
            "ऊष्मा" in q || "गुप्त" in q || "latent" in q || "वाष्पीकरण" in q ->
                """
                चरण 1 (सरल परिभाषा): जब कोई पदार्थ अपनी अवस्था बदलता है (जैसे बर्फ से पानी या पानी से भाप), तब तापमान नहीं बढ़ता। उस समय जो छिपी हुई ऊष्मा पदार्थ को मिलती है, उसे 'गुप्त ऊष्मा' (Latent Heat) कहते हैं।
                
                चरण 2 (यह कहाँ जाती है?): यह ऊर्जा पदार्थ के कणों के बीच के आकर्षण बल को तोड़ने में खर्च होती है।
                
                उदाहरण: 0°C की बर्फ को 0°C के पानी में बदलने के लिए 'संगलन की गुप्त ऊष्मा' चाहिए, इसलिए 0°C की बर्फ हाथ को पानी से ज़्यादा ठंडी लगती है।
                """.trimIndent()

            "न्यूटन" in q || "बल" in q || "newton" in q || "गति" in q || "त्वरण" in q ->
                """
                चरण 1 (मुख्य नियम): न्यूटन के गति के द्वितीय नियम के अनुसार किसी वस्तु पर लगने वाला बल (F) उसके द्रव्यमान (m) और त्वरण (a) के गुणनफल के बराबर होता है।
                
                चरण 2 (सूत्र): F = m × a  (मात्रक: न्यूटन, N)
                
                उदाहरण: यदि 4 kg की फुटबॉल पर बल लगाकर 3 m/s² का त्वरण उत्पन्न करें, तो बल F = 4 × 3 = 12 N होगा।
                """.trimIndent()

            "tense" in q || "english" in q || "ग्रामर" in q || "व्याकरण" in q ->
                """
                चरण 1 (Tense क्या है?): Tense समय और कार्य की अवस्था बताता है—वर्तमान (Present), भूत (Past), और भविष्य (Future)।
                
                चरण 2 (आसान उदाहरण):
                • Present: I study daily. (मैं रोज़ पढ़ता हूँ।)
                • Past: I studied yesterday. (मैंने कल पढ़ा।)
                • Future: I will study tomorrow. (मैं कल पढ़ूँगा।)
                
                ध्यान रखें: He/She/It के साथ Present Simple में क्रिया के अंत में s या es लगता है।
                """.trimIndent()

            "पाइथागोरस" in q || "त्रिभुज" in q || "गणित" in q || "बहुपद" in q || "परिमेय" in q ->
                """
                चरण 1 (प्रमेय / अवधारणा): किसी समकोण त्रिभुज में सबसे बड़ी भुजा (कर्ण) का वर्ग, अन्य दो भुजाओं (आधार और लंब) के वर्गों के योग के बराबर होता है।
                
                चरण 2 (सूत्र): कर्ण² = आधार² + लंब²  (c² = a² + b²)
                
                उदाहरण: यदि आधार = 3 cm और लंब = 4 cm हो, तो कर्ण = √(3² + 4²) = √(9 + 16) = √25 = 5 cm होगा।
                """.trimIndent()

            else ->
                """
                आपका प्रश्न: "$question"
                
                चरण 1 (मुख्य बिंदु): कक्षा $classNumber UP Board स्तर पर इस विषय को समझने के लिए पहले मूल परिभाषा और सूत्र को अलग-अलग लिखें।
                
                चरण 2 (सरल व्याख्या): किसी भी वैज्ञानिक नियम या गणितीय सूत्र को याद रखने के लिए पहले उसके संकेतों (जैसे m, v, t या x, y) और SI मात्रकों को पहचानें, फिर एक छोटा उदाहरण हल करें।
                
                चरण 3 (परीक्षा टिप): UP Board उत्तर पुस्तिका में परिभाषा के साथ एक स्पष्ट उदाहरण या सूत्र लिखने से पूरे अंक मिलते हैं।
                """.trimIndent()
        }

        return header + body + footer
    }

    override suspend fun solveQuestionFromPhoto(
        imageUri: Uri,
        extraHint: String,
        classNumber: Int,
        simulateUnclear: Boolean
    ): PhotoSolutionResult {
        delay(800)
        if (simulateUnclear) {
            return PhotoSolutionResult(
                detectedTopic = "छवि स्पष्ट नहीं पढ़ी जा सकी (डेमो जांच)",
                stepsHindi = listOf(
                    "कृपया प्रश्न की फोटो अच्छी रोशनी में और सीधे ऊपर से लें।",
                    "सुनिश्चित करें कि अक्षर या गणित के अंक धुंधले न हों।",
                    "फोटो काटकर केवल एक प्रश्न दिखाना बेहतर रहता है।"
                ),
                finalAnswer = "कृपया स्पष्ट फोटो दोबारा अपलोड करें।",
                isUnclearWarning = true,
                isDemoMode = true
            )
        }

        val hintLower = extraHint.lowercase()
        return when {
            "विज्ञान" in hintLower || "गति" in hintLower || "science" in hintLower || "बल" in hintLower -> PhotoSolutionResult(
                detectedTopic = "डेमो पहचान (कक्षा $classNumber विज्ञान): गति का आंकिक प्रश्न",
                stepsHindi = listOf(
                    "चरण 1: प्रश्न में दिए गए मान पहचानें — प्रारंभिक वेग (u = 0 m/s), त्वरण (a = 2 m/s²), समय (t = 5 s)।",
                    "चरण 2: उपयुक्त गति का समीकरण चुनें — v = u + at",
                    "चरण 3: मान रखने पर — v = 0 + (2 × 5) = 10 m/s",
                    "चरण 4: तय दूरी के लिए s = ut + ½at² = 0 + ½ × 2 × 25 = 25 m"
                ),
                finalAnswer = "अंतिम वेग v = 10 m/s तथा दूरी s = 25 m (डेमो समाधान — वास्तविक फोटो पढ़ने हेतु Firebase AI Logic आवश्यक)",
                isUnclearWarning = false,
                isDemoMode = true
            )

            else -> PhotoSolutionResult(
                detectedTopic = "डेमो पहचान (कक्षा $classNumber गणित): रैखिक / बीजीय समीकरण",
                stepsHindi = listOf(
                    "चरण 1: मान लीजिए फोटो में दिया गया समीकरण है: 3x + 7 = 22",
                    "चरण 2: अचर संख्या (+7) को दाईं ओर पक्षांतर करने पर: 3x = 22 − 7",
                    "चरण 3: घटाने पर: 3x = 15",
                    "चरण 4: दोनों पक्षों को 3 से भाग देने पर: x = 15 / 3 = 5"
                ),
                finalAnswer = "x = 5 (डेमो समाधान — वास्तविक फोटो OCR/Vision हेतु Firebase AI Logic आवश्यक)",
                isUnclearWarning = false,
                isDemoMode = true
            )
        }
    }
}
