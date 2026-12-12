package com.example.data.curriculum

import com.example.model.AnnouncementItem
import com.example.model.ChapterContent
import com.example.model.FormulaItem
import com.example.model.SubjectItem
import com.example.model.TestCategory
import com.example.model.TestDefinition
import com.example.model.TimetableSession
import com.example.model.VerificationStatus
import com.example.model.VideoLessonItem

object UpBoardCatalog {

    val subjects: List<SubjectItem> = listOf(
        // Class 9 (General)
        SubjectItem("c9_hindi", 9, "general", "हिंदी", "Hindi", "9-HIN", true, true, "काव्य, गद्य, संस्कृत परिचायिका एवं व्याकरण"),
        SubjectItem("c9_english", 9, "general", "अंग्रेज़ी (English)", "English", "9-ENG", true, true, "Prose, Poetry एवं Grammar (सरल हिंदी व्याख्या सहित)"),
        SubjectItem("c9_math", 9, "general", "गणित", "Mathematics", "9-MAT", false, true, "संख्या पद्धति, बीजगणित, ज्यामिति एवं क्षेत्रमिति"),
        SubjectItem("c9_science", 9, "general", "विज्ञान", "Science", "9-SCI", true, true, "भौतिकी, रसायन और जीव विज्ञान (UPMSP हिंदी माध्यम)"),
        SubjectItem("c9_sst", 9, "general", "सामाजिक विज्ञान", "Social Science", "9-SST", true, true, "इतिहास, भूगोल, नागरिक शास्त्र एवं अर्थशास्त्र"),
        SubjectItem("c9_sanskrit", 9, "general", "संस्कृत (वैकल्पिक)", "Sanskrit", "9-SAN", false, true, "वन्दना, सुभाषितानि एवं संस्कृत व्याकरण (वैकल्पिक विषय)"),
        SubjectItem("c9_art", 9, "general", "चित्रकला / कंप्यूटर (वैकल्पिक)", "Art / Computer", "9-OPT", false, true, "वैकल्पिक कौशल विषय — सत्यापन आवश्यक", "सत्यापन आवश्यक"),

        // Class 10 (General)
        SubjectItem("c10_hindi", 10, "general", "हिंदी", "Hindi", "10-HIN", true, true, "कक्षा 10 UP बोर्ड पाठ्यक्रम संरचना"),
        SubjectItem("c10_english", 10, "general", "अंग्रेज़ी (English)", "English", "10-ENG", true, true, "UP बोर्ड कक्षा 10 अंग्रेज़ी हिंदी व्याख्या सहित"),
        SubjectItem("c10_math", 10, "general", "गणित", "Mathematics", "10-MAT", false, true, "त्रिकोणमिति, द्विघात समीकरण, सांख्यिकी संरचना"),
        SubjectItem("c10_science", 10, "general", "विज्ञान", "Science", "10-SCI", true, true, "रासायनिक अभिक्रियाएँ, प्रकाश, विद्युत संरचना"),
        SubjectItem("c10_sst", 10, "general", "सामाजिक विज्ञान", "Social Science", "10-SST", true, true, "भारत और समकालीन विश्व, भूगोल व लोकतंत्र"),
        SubjectItem("c10_sanskrit", 10, "general", "संस्कृत (वैकल्पिक)", "Sanskrit", "10-SAN", false, true, "वैकल्पिक संस्कृत पाठ्यक्रम संरचना"),

        // Class 11 Science
        SubjectItem("c11_sci_hindi", 11, "science", "सामान्य हिंदी", "General Hindi", "11-HIN", true, true, "UPMSP कक्षा 11 विज्ञान वर्ग हिंदी"),
        SubjectItem("c11_sci_english", 11, "science", "अंग्रेज़ी (English)", "English", "11-ENG", true, true, "कक्षा 11 English हिंदी व्याख्या सहित"),
        SubjectItem("c11_sci_physics", 11, "science", "भौतिक विज्ञान", "Physics", "11-PHY", true, true, "मापन, गति के नियम, ऊष्मागतिकी संरचना"),
        SubjectItem("c11_sci_chem", 11, "science", "रसायन विज्ञान", "Chemistry", "11-CHE", true, true, "परमाणु संरचना, रासायनिक आबंधन संरचना"),
        SubjectItem("c11_sci_math", 11, "science", "गणित (वैकल्पिक: PCM)", "Mathematics", "11-MAT", false, true, "समुच्चय, त्रिकोणमिति, कलन (गणित वर्ग)"),
        SubjectItem("c11_sci_bio", 11, "science", "जीव विज्ञान (वैकल्पिक: PCB)", "Biology", "11-BIO", false, true, "जीव जगत, कोशिका व पादप कार्यिकी (जीव विज्ञान वर्ग)"),

        // Class 11 Arts
        SubjectItem("c11_art_hindi", 11, "arts", "साहित्यिक हिंदी", "Hindi", "11-AHIN", true, true, "कक्षा 11 कला वर्ग हिंदी"),
        SubjectItem("c11_art_english", 11, "arts", "अंग्रेज़ी (English)", "English", "11-AENG", false, true, "वैकल्पिक अंग्रेज़ी"),
        SubjectItem("c11_art_history", 11, "arts", "इतिहास", "History", "11-HIS", false, true, "विश्व इतिहास के मुख्य विषय"),
        SubjectItem("c11_art_geo", 11, "arts", "भूगोल", "Geography", "11-GEO", false, true, "भौतिक भूगोल के मूल सिद्धांत"),
        SubjectItem("c11_art_pol", 11, "arts", "नागरिक शास्त्र", "Civics", "11-POL", false, true, "भारतीय संविधान और राजनीतिक सिद्धांत"),
        SubjectItem("c11_art_eco", 11, "arts", "अर्थशास्त्र", "Economics", "11-ECO", false, true, "भारतीय अर्थव्यवस्था व सांख्यिकी"),

        // Class 11 Commerce
        SubjectItem("c11_com_hindi", 11, "commerce", "सामान्य हिंदी", "Hindi", "11-CHIN", true, true, "कक्षा 11 वाणिज्य हिंदी"),
        SubjectItem("c11_com_english", 11, "commerce", "अंग्रेज़ी (English)", "English", "11-CENG", false, true, "वाणिज्य वर्ग अंग्रेज़ी"),
        SubjectItem("c11_com_acc", 11, "commerce", "लेखाशास्त्र", "Accountancy", "11-ACC", true, true, "वित्तीय लेखांकन के सिद्धांत"),
        SubjectItem("c11_com_bst", 11, "commerce", "व्यवसाय अध्ययन", "Business Studies", "11-BST", true, true, "व्यवसाय की प्रकृति एवं स्वरूप"),
        SubjectItem("c11_com_eco", 11, "commerce", "अर्थशास्त्र", "Economics", "11-CECO", false, true, "सांख्यिकी एवं अर्थशास्त्र"),

        // Class 12 Science
        SubjectItem("c12_sci_hindi", 12, "science", "सामान्य हिंदी", "General Hindi", "12-HIN", true, true, "UPMSP कक्षा 12 बोर्ड हिंदी"),
        SubjectItem("c12_sci_english", 12, "science", "अंग्रेज़ी (English)", "English", "12-ENG", true, true, "UPMSP कक्षा 12 English हिंदी व्याख्या सहित"),
        SubjectItem("c12_sci_physics", 12, "science", "भौतिक विज्ञान", "Physics", "12-PHY", true, true, "वैद्युत आवेश, चुंबकत्व, प्रकाशिकी संरचना"),
        SubjectItem("c12_sci_chem", 12, "science", "रसायन विज्ञान", "Chemistry", "12-CHE", true, true, "विलयन, वैद्युत रसायन, कार्बनिक रसायन"),
        SubjectItem("c12_sci_math", 12, "science", "गणित (वैकल्पिक: PCM)", "Mathematics", "12-MAT", false, true, "आव्यूह, अवकलन, समाकलन (गणित वर्ग)"),
        SubjectItem("c12_sci_bio", 12, "science", "जीव विज्ञान (वैकल्पिक: PCB)", "Biology", "12-BIO", false, true, "वंशागति, जैव प्रौद्योगिकी (जीव विज्ञान वर्ग)"),

        // Class 12 Arts
        SubjectItem("c12_art_hindi", 12, "arts", "साहित्यिक हिंदी", "Hindi", "12-AHIN", true, true, "कक्षा 12 कला वर्ग हिंदी"),
        SubjectItem("c12_art_english", 12, "arts", "अंग्रेज़ी (English)", "English", "12-AENG", false, true, "वैकल्पिक अंग्रेज़ी"),
        SubjectItem("c12_art_history", 12, "arts", "इतिहास", "History", "12-HIS", false, true, "भारतीय इतिहास के मुख्य भाग"),
        SubjectItem("c12_art_geo", 12, "arts", "भूगोल", "Geography", "12-GEO", false, true, "मानव भूगोल व भारत संसाधन"),
        SubjectItem("c12_art_pol", 12, "arts", "नागरिक शास्त्र", "Civics", "12-POL", false, true, "समकालीन विश्व राजनीति व स्वतंत्र भारत"),

        // Class 12 Commerce
        SubjectItem("c12_com_hindi", 12, "commerce", "सामान्य हिंदी", "Hindi", "12-CHIN", true, true, "कक्षा 12 वाणिज्य हिंदी"),
        SubjectItem("c12_com_english", 12, "commerce", "अंग्रेज़ी (English)", "English", "12-CENG", false, true, "वाणिज्य वर्ग अंग्रेज़ी"),
        SubjectItem("c12_com_acc", 12, "commerce", "लेखाशास्त्र", "Accountancy", "12-ACC", true, true, "साझेदारी एवं कंपनी खाते"),
        SubjectItem("c12_com_bst", 12, "commerce", "व्यवसाय अध्ययन", "Business Studies", "12-BST", true, true, "प्रबंध के सिद्धांत एवं विपणन"),
        SubjectItem("c12_com_eco", 12, "commerce", "अर्थशास्त्र", "Economics", "12-CECO", false, true, "व्यष्टि एवं समष्टि अर्थशास्त्र")
    )

    private val comingSoonChapters: List<ChapterContent> = listOf(
        ChapterContent(
            id = "c10_sci_ch1_soon",
            subjectId = "c10_science",
            classNumber = 10,
            chapterNumber = 1,
            titleHi = "अध्याय संरचना (UPMSP कक्षा 10 विज्ञान)",
            titleEn = "Class 10 Science Chapter Structure",
            syllabusReference = "UPMSP कक्षा 10 • सत्यापन आवश्यक",
            verificationStatus = VerificationStatus.COMING_SOON,
            isContentReady = false
        ),
        ChapterContent(
            id = "c10_math_ch1_soon",
            subjectId = "c10_math",
            classNumber = 10,
            chapterNumber = 1,
            titleHi = "अध्याय संरचना (UPMSP कक्षा 10 गणित)",
            titleEn = "Class 10 Math Chapter Structure",
            syllabusReference = "UPMSP कक्षा 10 • सत्यापन आवश्यक",
            verificationStatus = VerificationStatus.COMING_SOON,
            isContentReady = false
        ),
        ChapterContent(
            id = "c11_phy_ch1_soon",
            subjectId = "c11_sci_physics",
            classNumber = 11,
            chapterNumber = 1,
            titleHi = "अध्याय संरचना (कक्षा 11 भौतिक विज्ञान)",
            titleEn = "Class 11 Physics Chapter Structure",
            syllabusReference = "UPMSP कक्षा 11 • सत्यापन आवश्यक",
            verificationStatus = VerificationStatus.COMING_SOON,
            isContentReady = false
        ),
        ChapterContent(
            id = "c12_phy_ch1_soon",
            subjectId = "c12_sci_physics",
            classNumber = 12,
            chapterNumber = 1,
            titleHi = "अध्याय संरचना (कक्षा 12 भौतिक विज्ञान)",
            titleEn = "Class 12 Physics Chapter Structure",
            syllabusReference = "UPMSP कक्षा 12 • सत्यापन आवश्यक",
            verificationStatus = VerificationStatus.COMING_SOON,
            isContentReady = false
        )
    )

    val builtInChapters: List<ChapterContent> =
        Class9ScienceContent.chapters + Class9OtherSubjectsContent.chapters + comingSoonChapters

    val formulas: List<FormulaItem> = listOf(
        FormulaItem(
            id = "f_c9_sci_1",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान (भौतिकी/रसायन)",
            chapterTitleHi = "हमारे आस-पास के पदार्थ",
            titleHi = "सेल्सियस से केल्विन परिवर्तन",
            expression = "T(K) = t(°C) + 273.15",
            symbolsAndUnits = listOf("T = परम तापमान (केल्विन, K)", "t = तापमान (सेल्सियस, °C)"),
            exampleHi = "यदि पानी का ताप 27°C है, तो केल्विन में = 27 + 273 = 300 K।"
        ),
        FormulaItem(
            id = "f_c9_sci_2",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान (भौतिकी/रसायन)",
            chapterTitleHi = "हमारे आस-पास के पदार्थ",
            titleHi = "घनत्व (Density)",
            expression = "ρ = m / V",
            symbolsAndUnits = listOf("ρ = घनत्व (kg/m³)", "m = द्रव्यमान (kg)", "V = आयतन (m³)"),
            exampleHi = "यदि 10 kg वस्तु का आयतन 2 m³ है, तो घनत्व = 10 / 2 = 5 kg/m³।"
        ),
        FormulaItem(
            id = "f_c9_sci_3",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान (भौतिकी)",
            chapterTitleHi = "गति",
            titleHi = "गति का प्रथम समीकरण",
            expression = "v = u + at",
            symbolsAndUnits = listOf("v = अंतिम वेग (m/s)", "u = प्रारंभिक वेग (m/s)", "a = त्वरण (m/s²)", "t = समय (s)"),
            exampleHi = "u = 0, a = 3 m/s², t = 4 s => v = 0 + 3×4 = 12 m/s।"
        ),
        FormulaItem(
            id = "f_c9_sci_4",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान (भौतिकी)",
            chapterTitleHi = "गति",
            titleHi = "गति का द्वितीय समीकरण",
            expression = "s = ut + ½at²",
            symbolsAndUnits = listOf("s = विस्थापन (m)", "u = प्रारंभिक वेग (m/s)", "a = त्वरण (m/s²)", "t = समय (s)"),
            exampleHi = "u = 2 m/s, a = 2 m/s², t = 3 s => s = 2×3 + ½×2×9 = 15 m।"
        ),
        FormulaItem(
            id = "f_c9_sci_5",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान (भौतिकी)",
            chapterTitleHi = "गति",
            titleHi = "गति का तृतीय समीकरण",
            expression = "v² − u² = 2as",
            symbolsAndUnits = listOf("v = अंतिम वेग", "u = प्रारंभिक वेग", "a = त्वरण", "s = विस्थापन"),
            exampleHi = "यदि u = 0, a = 5 m/s², s = 10 m => v² = 2×5×10 = 100 => v = 10 m/s।"
        ),
        FormulaItem(
            id = "f_c9_sci_6",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान (भौतिकी)",
            chapterTitleHi = "बल तथा गति के नियम",
            titleHi = "न्यूटन का द्वितीय नियम (बल) एवं संवेग",
            expression = "F = m × a   |   p = m × v",
            symbolsAndUnits = listOf("F = बल (न्यूटन, N)", "m = द्रव्यमान (kg)", "a = त्वरण (m/s²)", "p = संवेग (kg·m/s)"),
            exampleHi = "5 kg द्रव्यमान में 4 m/s² का त्वरण उत्पन्न करने के लिए बल F = 5 × 4 = 20 N।"
        ),
        FormulaItem(
            id = "f_c9_math_1",
            classNumber = 9,
            subjectId = "c9_math",
            subjectNameHi = "गणित",
            chapterTitleHi = "संख्या पद्धति",
            titleHi = "घातांक के मुख्य नियम",
            expression = "aᵐ · aⁿ = aᵐ⁺ⁿ   |   (aᵐ)ⁿ = aᵐⁿ   |   aᵐ / aⁿ = aᵐ⁻ⁿ",
            symbolsAndUnits = listOf("a = आधार (धनात्मक वास्तविक संख्या)", "m, n = परिमेय घातांक"),
            exampleHi = "2³ × 2² = 2^(3+2) = 2⁵ = 32।"
        ),
        FormulaItem(
            id = "f_c9_math_2",
            classNumber = 9,
            subjectId = "c9_math",
            subjectNameHi = "गणित",
            chapterTitleHi = "संख्या पद्धति",
            titleHi = "वर्गांतर व परिमेयीकरण सूत्र",
            expression = "(√a + √b)(√a − √b) = a − b",
            symbolsAndUnits = listOf("a, b = धनात्मक वास्तविक संख्याएँ"),
            exampleHi = "(√7 + √3)(√7 − √3) = 7 − 3 = 4।"
        ),
        FormulaItem(
            id = "f_c9_math_3",
            classNumber = 9,
            subjectId = "c9_math",
            subjectNameHi = "गणित",
            chapterTitleHi = "बहुपद",
            titleHi = "प्रमुख बीजीय सर्वसमिकाएँ",
            expression = "(a + b)² = a² + 2ab + b²   |   (a − b)² = a² − 2ab + b²",
            symbolsAndUnits = listOf("a, b = कोई भी बीजीय पद या संख्या"),
            exampleHi = "(x + 4)² = x² + 8x + 16।"
        ),
        FormulaItem(
            id = "f_c9_math_4",
            classNumber = 9,
            subjectId = "c9_math",
            subjectNameHi = "गणित",
            chapterTitleHi = "बहुपद",
            titleHi = "त्रिपदीय एवं घन सर्वसमिका",
            expression = "(a + b)³ = a³ + b³ + 3ab(a + b)",
            symbolsAndUnits = listOf("a, b = बीजीय राशियाँ"),
            exampleHi = "(x + 2)³ = x³ + 8 + 6x(x + 2) = x³ + 6x² + 12x + 8।"
        )
    )

    // No invented YouTube URLs! Empty/null URL triggers 'वीडियो जल्द उपलब्ध होगा' per specification.
    val defaultVideos: List<VideoLessonItem> = listOf(
        VideoLessonItem(
            id = "vid_c9_sci_1",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान",
            chapterId = "c9_sci_ch1",
            chapterTitleHi = "हमारे आस-पास के पदार्थ",
            titleHi = "अध्याय 1: पदार्थ के कण एवं अवस्था परिवर्तन",
            descriptionHi = "ठोस, द्रव, गैस और वाष्पीकरण की सरल व्याख्या (सत्यापित वीडियो लिंक एडमिन पैनल से जोड़ें)।",
            durationText = "अनुमानित 18 मिनट",
            youtubeUrl = null
        ),
        VideoLessonItem(
            id = "vid_c9_sci_8",
            classNumber = 9,
            subjectId = "c9_science",
            subjectNameHi = "विज्ञान",
            chapterId = "c9_sci_ch8",
            chapterTitleHi = "गति",
            titleHi = "अध्याय 8: दूरी, वेग, त्वरण और गति के समीकरण",
            descriptionHi = "आंकिक प्रश्नों और दूरी-समय ग्राफ के साथ वीडियो पाठ।",
            durationText = "अनुमानित 22 मिनट",
            youtubeUrl = null
        ),
        VideoLessonItem(
            id = "vid_c9_math_1",
            classNumber = 9,
            subjectId = "c9_math",
            subjectNameHi = "गणित",
            chapterId = "c9_math_ch1",
            chapterTitleHi = "संख्या पद्धति",
            titleHi = "परिमेय, अपरिमेय संख्याएँ एवं हर का परिमेयीकरण",
            descriptionHi = "UPMSP कक्षा 9 गणित अध्याय 1 पर आधारित वीडियो पाठ।",
            durationText = "अनुमानित 20 मिनट",
            youtubeUrl = null
        ),
        VideoLessonItem(
            id = "vid_c9_eng_1",
            classNumber = 9,
            subjectId = "c9_english",
            subjectNameHi = "अंग्रेज़ी (English)",
            chapterId = "c9_eng_ch1",
            chapterTitleHi = "English Prose & Grammar",
            titleHi = "Tenses & Translation सरल हिंदी में",
            descriptionHi = "Present, Past और Future Simple Tense को हिंदी में समझें।",
            durationText = null,
            youtubeUrl = null
        )
    )

    fun buildTests(allChapters: List<ChapterContent>): List<TestDefinition> {
        val chapterTests = allChapters.filter { it.mcqs.isNotEmpty() }.map { chapter ->
            TestDefinition(
                id = "test_ch_${chapter.id}",
                titleHi = "${chapter.titleHi} — अभ्यास टेस्ट",
                category = TestCategory.CHAPTER,
                classNumber = chapter.classNumber,
                subjectId = chapter.subjectId,
                chapterId = chapter.id,
                durationMinutes = maxOf(5, chapter.mcqs.size),
                questions = chapter.mcqs
            )
        }

        val sciQuestions = allChapters.filter { it.subjectId == "c9_science" }.flatMap { it.mcqs }
        val mathQuestions = allChapters.filter { it.subjectId == "c9_math" }.flatMap { it.mcqs }
        val allC9Questions = allChapters.filter { it.classNumber == 9 }.flatMap { it.mcqs }

        val subjectTests = listOfNotNull(
            if (sciQuestions.isNotEmpty()) TestDefinition(
                id = "test_sub_c9_science",
                titleHi = "कक्षा 9 विज्ञान — विषय-वार टेस्ट",
                category = TestCategory.SUBJECT,
                classNumber = 9,
                subjectId = "c9_science",
                chapterId = null,
                durationMinutes = 20,
                questions = sciQuestions.take(20)
            ) else null,
            if (mathQuestions.isNotEmpty()) TestDefinition(
                id = "test_sub_c9_math",
                titleHi = "कक्षा 9 गणित — विषय-वार टेस्ट",
                category = TestCategory.SUBJECT,
                classNumber = 9,
                subjectId = "c9_math",
                chapterId = null,
                durationMinutes = 15,
                questions = mathQuestions.take(15)
            ) else null
        )

        val mockTest = if (allC9Questions.isNotEmpty()) listOf(
            TestDefinition(
                id = "test_mock_c9_full",
                titleHi = "कक्षा 9 UP Board — पूर्ण पाठ्यक्रम डेमो मॉक टेस्ट",
                category = TestCategory.FULL_MOCK,
                classNumber = 9,
                subjectId = null,
                chapterId = null,
                durationMinutes = 25,
                questions = allC9Questions.take(25)
            )
        ) else emptyList()

        return chapterTests + subjectTests + mockTest
    }

    val defaultTimetable: List<TimetableSession> = listOf(
        TimetableSession(dayOfWeek = 1, timeSlot = "06:30 – 07:30 सुबह", subjectName = "गणित", topic = "संख्या पद्धति — उदाहरण व प्रश्न अभ्यास", isBreak = false, isCompleted = true),
        TimetableSession(dayOfWeek = 1, timeSlot = "07:30 – 07:45 सुबह", subjectName = "विश्राम / नाश्ता", topic = "15 मिनट का ताज़गी ब्रेक", isBreak = true, isCompleted = true),
        TimetableSession(dayOfWeek = 1, timeSlot = "04:30 – 05:30 शाम", subjectName = "विज्ञान", topic = "हमारे आस-पास के पदार्थ — नोट्स व 20 MCQ", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 1, timeSlot = "05:30 – 05:45 शाम", subjectName = "शाम का ब्रेक", topic = "थोड़ा टहलना और पानी पीना", isBreak = true, isCompleted = false),
        TimetableSession(dayOfWeek = 1, timeSlot = "06:00 – 06:45 शाम", subjectName = "अंग्रेज़ी (English)", topic = "Simple Tenses व हिंदी अनुवाद", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 2, timeSlot = "06:30 – 07:30 सुबह", subjectName = "विज्ञान", topic = "गति — समीकरण व ग्राफ अभ्यास", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 2, timeSlot = "05:00 – 06:00 शाम", subjectName = "सामाजिक विज्ञान", topic = "फ्रांसीसी क्रांति व भारत का भूगोल", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 3, timeSlot = "06:30 – 07:30 सुबह", subjectName = "हिंदी", topic = "कबीर की साखियाँ एवं दीर्घ संधि", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 4, timeSlot = "06:30 – 07:30 सुबह", subjectName = "गणित", topic = "बहुपद सर्वसमिकाएँ और गुणनखंड", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 5, timeSlot = "05:00 – 06:00 शाम", subjectName = "विज्ञान", topic = "जीवन की मौलिक इकाई (कोशिका)", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 6, timeSlot = "04:00 – 05:00 शाम", subjectName = "मॉक टेस्ट अभ्यास", topic = "साप्ताहिक MCQ टेस्ट व ग़लती सुधार", isBreak = false, isCompleted = false),
        TimetableSession(dayOfWeek = 7, timeSlot = "10:00 – 11:00 सुबह", subjectName = "पुनरावृत्ति (Revision)", topic = "सूत्र पुस्तकालय व पिछले नोट्स दोहराव", isBreak = false, isCompleted = false)
    )

    val defaultAnnouncements: List<AnnouncementItem> = listOf(
        AnnouncementItem(
            titleHi = "कक्षा 9 UP Board (डेमो कंटेंट) उपलब्ध",
            messageHi = "विज्ञान, गणित, हिंदी, अंग्रेज़ी, सामाजिक विज्ञान और संस्कृत के प्रारंभिक अध्याय, सूत्र और MCQ टेस्ट तैयार हैं।",
            tagHi = "नया अपडेट"
        ),
        AnnouncementItem(
            titleHi = "डेमो मोड एवं Firebase/Gemini सूचना",
            messageHi = "क्लाउड सेव और वास्तविक Gemini AI शिक्षक के लिए Firebase सेटअप आवश्यक है। अभी सभी ऑफ़लाइन डेमो सुविधाएँ सक्रिय हैं।",
            tagHi = "सिस्टम"
        )
    )
}
