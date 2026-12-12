package com.example.data.curriculum

import com.example.model.ChapterContent
import com.example.model.DefinitionItem
import com.example.model.DiagramSpec
import com.example.model.DiagramType
import com.example.model.McqQuestion
import com.example.model.SolvedQuestionItem
import com.example.model.VerificationStatus

object Class9OtherSubjectsContent {

    val chapters: List<ChapterContent> = listOf(
        // MATHEMATICS - Chapter 1
        ChapterContent(
            id = "c9_math_ch1",
            subjectId = "c9_math",
            classNumber = 9,
            chapterNumber = 1,
            titleHi = "संख्या पद्धति",
            titleEn = "Number Systems",
            syllabusReference = "UPMSP कक्षा 9 गणित • इकाई 1 (संख्या पद्धति)",
            verificationStatus = VerificationStatus.SYLLABUS_ALIGNED,
            isContentReady = true,
            introduction = "संख्या पद्धति गणित की नींव है। इसमें हम प्राकृत संख्याएँ, पूर्ण संख्याएँ, पूर्णांक, परिमेय संख्याएँ (p/q) तथा अपरिमेय संख्याओं (जैसे √2, √3, π) और उनके दशमलव प्रसार के बारे में सीखेंगे।",
            learningObjectives = listOf(
                "परिमेय और अपरिमेय संख्याओं की पहचान करना।",
                "दो परिमेय संख्याओं के बीच नई परिमेय संख्याएँ ज्ञात करना।",
                "वास्तविक संख्याओं के घातांक नियम लागू करना।"
            ),
            simpleHindiNotes = listOf(
                "1. प्राकृत संख्याएँ (N): 1, 2, 3, 4, ...",
                "2. पूर्ण संख्याएँ (W): 0, 1, 2, 3, ... (शून्य शामिल होने से बनती हैं)।",
                "3. पूर्णांक (Z): ..., -2, -1, 0, 1, 2, ...",
                "4. परिमेय संख्या (Q): वह संख्या जिसे p/q के रूप में लिखा जा सके, जहाँ p, q पूर्णांक हैं और q ≠ 0।",
                "5. अपरिमेय संख्या: जिसे p/q रूप में न लिखा जा सके—जैसे √2, √3, √5, π। इनका दशमलव प्रसार अनवसानी अनावर्ती होता है।",
                "6. हर का परिमेयीकरण: 1/(√a + √b) को (√a − √b) से अंश व हर में गुणा करके हर से करणी हटाई जाती है।",
                "7. घातांक नियम: aᵐ · aⁿ = aᵐ⁺ⁿ, (aᵐ)ⁿ = aᵐⁿ, a⁰ = 1।"
            ),
            definitions = listOf(
                DefinitionItem("परिमेय संख्या", "p/q रूप की संख्या जहाँ q ≠ 0 तथा p, q पूर्णांक हैं।"),
                DefinitionItem("सांत दशमलव", "वह दशमलव प्रसार जो कुछ अंकों के बाद पूरा कट जाए (जैसे 1/4 = 0.25)।"),
                DefinitionItem("वास्तविक संख्याएँ", "सभी परिमेय और अपरिमेय संख्याओं का संग्रह।")
            ),
            examples = listOf(
                "उदाहरण 1: 1 और 2 के बीच तीन परिमेय संख्याएँ: 5/4, 3/2, 7/4।",
                "उदाहरण 2: 1/√2 के हर का परिमेयीकरण = (1 × √2)/(√2 × √2) = √2/2।"
            ),
            solvedQuestions = listOf(
                SolvedQuestionItem(
                    question = "0.333... (0.3̄) को p/q के रूप में व्यक्त कीजिए।",
                    answer = "1/3",
                    steps = listOf(
                        "माना x = 0.333... (समीकरण 1)",
                        "दोनों पक्षों में 10 से गुणा करने पर: 10x = 3.333... (समीकरण 2)",
                        "समीकरण (2) में से (1) घटाने पर: 9x = 3 => x = 3/9 = 1/3"
                    )
                )
            ),
            shortQuestions = listOf(
                SolvedQuestionItem(
                    question = "क्या शून्य एक परिमेय संख्या है? कारण लिखिए।",
                    answer = "हाँ, शून्य एक परिमेय संख्या है क्योंकि इसे 0/1, 0/2 आदि p/q के रूप में लिखा जा सकता है जहाँ q = 1 ≠ 0।"
                )
            ),
            longQuestions = listOf(
                SolvedQuestionItem(
                    question = "1/(7 + 3√2) के हर का परिमेयीकरण कीजिए।",
                    answer = "अंश व हर में (7 − 3√2) से गुणा करने पर:\n= (7 − 3√2) / (7² − (3√2)²)\n= (7 − 3√2) / (49 − 18)\n= (7 − 3√2) / 31"
                )
            ),
            quickRevisionPoints = listOf(
                "दो परिमेय संख्याओं के बीच अनंत परिमेय संख्याएँ होती हैं।",
                "π एक अपरिमेय संख्या है, जबकि 22/7 एक परिमेय सन्निकट मान है।",
                "√a × √b = √(ab)"
            ),
            diagramSpec = DiagramSpec(
                title = "पाइथागोरस प्रमेय द्वारा √2 का ज्यामितीय आधार",
                caption = "समकोण त्रिभुज (आधार 1, लंब 1) का कर्ण = √(1² + 1²) = √2",
                type = DiagramType.RIGHT_TRIANGLE_PYTHAGORAS
            ),
            formulaIds = listOf("f_c9_math_1", "f_c9_math_2"),
            mcqs = buildMathCh1Mcqs()
        ),

        // MATHEMATICS - Chapter 2
        ChapterContent(
            id = "c9_math_ch2",
            subjectId = "c9_math",
            classNumber = 9,
            chapterNumber = 2,
            titleHi = "बहुपद",
            titleEn = "Polynomials",
            syllabusReference = "UPMSP कक्षा 9 गणित • इकाई 2 (बीजगणित)",
            verificationStatus = VerificationStatus.SYLLABUS_ALIGNED,
            isContentReady = true,
            introduction = "बीजगणित में एक से अधिक पदों वाले व्यंजक जिनमें चर की घात पूर्ण संख्या (0, 1, 2...) हो, बहुपद कहलाते हैं। इस अध्याय में हम बहुपद की घात, शून्यक, शेषफल प्रमेय और बीजीय सर्वसमिकाएँ सीखेंगे।",
            learningObjectives = listOf(
                "एक चर वाले बहुपद और उसकी घात की पहचान करना।",
                "बहुपद के शून्यक निकालना।",
                "प्रमुख बीजीय सर्वसमिकाओं द्वारा गुणनखंड करना।"
            ),
            simpleHindiNotes = listOf(
                "1. रैखिक बहुपद: घात 1 (जैसे 3x + 5)। द्विघात बहुपद: घात 2 (जैसे x² − 5x + 6)। त्रिघात बहुपद: घात 3।",
                "2. बहुपद का शून्यक: x का वह मान जिस पर p(x) = 0 हो जाए।",
                "3. प्रमुख सर्वसमिकाएँ:\n   • (x + y)² = x² + 2xy + y²\n   • (x − y)² = x² − 2xy + y²\n   • x² − y² = (x + y)(x − y)"
            ),
            definitions = listOf(
                DefinitionItem("बहुपद की घात", "बहुपद में चर की अधिकतम धनात्मक पूर्णांक घात।"),
                DefinitionItem("गुणांक", "प्रत्येक पद में चर के साथ गुणा में लगी संख्या।")
            ),
            examples = listOf("उदाहरण: p(x) = 2x − 6 का शून्यक: 2x − 6 = 0 => x = 3।"),
            solvedQuestions = listOf(
                SolvedQuestionItem(
                    question = "103 × 107 का मान बिना सीधे गुणा किए सर्वसमिका से ज्ञात कीजिए।",
                    answer = "11021",
                    steps = listOf("(100 + 3)(100 + 7) = 100² + (3+7)×100 + 3×7", "= 10000 + 1000 + 21 = 11021")
                )
            ),
            shortQuestions = listOf(
                SolvedQuestionItem("बहुपद 5x³ + 4x² + 7x की घात क्या है?", "इस बहुपद में x की अधिकतम घात 3 है, अतः इसकी घात 3 है।")
            ),
            longQuestions = listOf(
                SolvedQuestionItem("गुणनखंड कीजिए: x² + 7x + 12", "मध्य पद तोड़ने पर: x² + 4x + 3x + 12 = x(x + 4) + 3(x + 4) = (x + 3)(x + 4)।")
            ),
            quickRevisionPoints = listOf(
                "शून्येतर अचर बहुपद की घात 0 होती है।",
                "प्रत्येक रैखिक बहुपद का एक और केवल एक शून्यक होता है।"
            ),
            formulaIds = listOf("f_c9_math_3", "f_c9_math_4"),
            mcqs = listOf(
                McqQuestion("c9_m2_q1", "c9_math_ch2", "c9_math", 9, "बहुपद 4x² − 3x + 7 की घात है:", listOf("1", "2", "3", "0"), 1, "चर x की उच्चतम घात 2 है।"),
                McqQuestion("c9_m2_q2", "c9_math_ch2", "c9_math", 9, "p(x) = x + 5 का शून्यक क्या होगा?", listOf("5", "-5", "0", "1"), 1, "x + 5 = 0 रखने पर x = -5।"),
                McqQuestion("c9_m2_q3", "c9_math_ch2", "c9_math", 9, "x² − 9 के गुणनखंड हैं:", listOf("(x−3)(x−3)", "(x+3)(x−3)", "(x+9)(x−1)", "(x+3)²"), 1, "x² − 3² = (x + 3)(x − 3)।")
            )
        ),

        // HINDI - Chapter 1
        ChapterContent(
            id = "c9_hin_ch1",
            subjectId = "c9_hindi",
            classNumber = 9,
            chapterNumber = 1,
            titleHi = "गद्य व काव्य परिचय: कबीर एवं प्रेमचंद",
            titleEn = "Hindi Prose & Poetry Intro",
            syllabusReference = "UPMSP कक्षा 9 हिंदी (काव्य एवं गद्य खंड)",
            verificationStatus = VerificationStatus.SYLLABUS_ALIGNED,
            isContentReady = true,
            introduction = "कक्षा 9 हिंदी में गद्य खंड, काव्य खंड तथा व्याकरण का समन्वय है। यहाँ कबीरदास जी की साखियों का मूल भाव और कथा सम्राट मुंशी प्रेमचंद की सरल कहानी-शैली तथा मुख्य व्याकरण नियमों का सार प्रस्तुत है।",
            learningObjectives = listOf(
                "कबीरदास जी की भक्ति भावना और सामाजिक संदेश समझना।",
                "प्रेमचंद के जीवन परिचय व साहित्यिक शैली को जानना।",
                "तत्सम-तद्भव, संधि और समास के बुनियादी नियम सीखना।"
            ),
            simpleHindiNotes = listOf(
                "1. कबीरदास (भक्तिकाल - ज्ञानाश्रयी शाखा): कबीर ने बाहरी आडंबर छोड़कर मन की शुद्धता, सत्य और प्रेम पर बल दिया। उनकी भाषा को 'सधुक्कड़ी' या 'पचमेल खिचड़ी' कहा जाता है।",
                "2. मुंशी प्रेमचंद (कथा सम्राट): जन्म 1880, लमही (वाराणसी)। प्रमुख कृतियाँ: गोदान, गबन, सेवा-सदन, मानसरोवर। वे आम किसान और ग्रामीण जीवन के सजीव चित्रकार थे।",
                "3. व्याकरण टिप — संधि: दो निकटवर्ती वर्णों के मेल से होने वाले विकार को संधि कहते हैं (जैसे विद्या + आलय = विद्यालय — दीर्घ स्वर संधि)।"
            ),
            definitions = listOf(
                DefinitionItem("साखी", "'साक्षी' का तद्भव रूप — कबीर के वे दोहे जो अनुभव व ज्ञान के साक्षी हैं।"),
                DefinitionItem("तत्सम शब्द", "संस्कृत के वे शब्द जो बिना बदलाव हिंदी में प्रयुक्त होते हैं (जैसे अग्नि, सूर्य)।")
            ),
            examples = listOf("उदाहरण (दीर्घ संधि): हिम + आलय = हिमालय; सूर्य + उदय = सूर्योदय (गुण संधि)।"),
            solvedQuestions = listOf(
                SolvedQuestionItem("कबीर की भाषा को 'सधुक्कड़ी' क्यों कहा जाता है?", "क्योंकि उनकी रचनाओं में राजस्थानी, पंजाबी, खड़ी बोली, अवधी और ब्रज भाषा के शब्दों का मिश्रण मिलता है।")
            ),
            shortQuestions = listOf(
                SolvedQuestionItem("मुंशी प्रेमचंद के दो प्रसिद्ध उपन्यास लिखिए।", "गोदान और गबन (तथा निर्मला, कर्मभूमि)।")
            ),
            longQuestions = listOf(
                SolvedQuestionItem("कबीरदास जी के काव्य की प्रमुख विशेषताएँ सरल शब्दों में लिखिए।", "1. निर्गुण ईश्वर की उपासना।\n2. जाति-पाँति व बाहरी आडंबरों का विरोध।\n3. गुरु को सर्वोच्च स्थान।\n4. सरल दोहा व पद शैली।")
            ),
            quickRevisionPoints = listOf(
                "कबीर की रचनाओं का संग्रह: बीजक (साखी, सबद, रमैनी)।",
                "प्रेमचंद का मूल नाम: धनपत राय।"
            ),
            mcqs = listOf(
                McqQuestion("c9_h1_q1", "c9_hin_ch1", "c9_hindi", 9, "कबीरदास की रचनाओं के संग्रह का नाम क्या है?", listOf("पद्मावत", "बीजक", "साकेत", "रामचरितमानस"), 1, "कबीर के शिष्य धर्मदास ने उनकी वाणी को 'बीजक' में संकलित किया।"),
                McqQuestion("c9_h1_q2", "c9_hin_ch1", "c9_hindi", 9, "'विद्यालय' में कौन-सी संधि है?", listOf("गुण संधि", "दीर्घ स्वर संधि", "यण संधि", "व्यंजन संधि"), 1, "विद्या + आलय (आ + आ = आ) — दीर्घ स्वर संधि।"),
                McqQuestion("c9_h1_q3", "c9_hin_ch1", "c9_hindi", 9, "मुंशी प्रेमचंद का जन्म उत्तर प्रदेश के किस स्थान पर हुआ था?", listOf("प्रयागराज", "लमही (वाराणसी)", "आगरा", "मेरठ"), 1, "प्रेमचंद का जन्म 31 जुलाई 1880 को वाराणसी के लमही गाँव में हुआ।")
            )
        ),

        // ENGLISH (With Simple Hindi Explanations)
        ChapterContent(
            id = "c9_eng_ch1",
            subjectId = "c9_english",
            classNumber = 9,
            chapterNumber = 1,
            titleHi = "English Prose & Grammar (हिंदी व्याख्या सहित)",
            titleEn = "The Future Classroom & Tenses",
            syllabusReference = "UPMSP कक्षा 9 English • Prose + Functional Grammar",
            verificationStatus = VerificationStatus.SYLLABUS_ALIGNED,
            isContentReady = true,
            introduction = "English विषय को आसान बनाने के लिए यहाँ मूल अंग्रेज़ी पाठ का सार (Original Summary) और Grammar (Tenses & Parts of Speech) को सरल हिंदी व्याख्या के साथ दिया गया है।",
            learningObjectives = listOf(
                "भविष्य की डिजिटल कक्षा बनाम पारंपरिक स्कूल के विचार को अंग्रेज़ी व हिंदी में समझना।",
                "Present, Past और Future Simple Tense के सही नियम सीखना।",
                "अंग्रेज़ी वाक्यों का हिंदी में सरल अनुवाद करना।"
            ),
            simpleHindiNotes = listOf(
                "1. Reading Theme (भविष्य बनाम आज का स्कूल): In the future (वर्ष 2157 के आसपास की कल्पना), students study on screens with mechanical teachers, missing real printed books and human classmates. (हिंदी अर्थ: भविष्य में बच्चे कंप्यूटर स्क्रीन और रोबोट शिक्षक से पढ़ते हैं, और वे पुराने कागज़ की किताबों व साथ मिलकर पढ़ने वाले स्कूलों को याद करते हैं।)",
                "2. Present Indefinite Tense: Subject + V1 (s/es with He/She/It).\n   Example: She reads a book daily. (वह रोज़ एक किताब पढ़ती है।)",
                "3. Past Indefinite Tense: Subject + V2 (Negative में did not + V1).\n   Example: He wrote a letter yesterday. (उसने कल एक पत्र लिखा।)",
                "4. Future Indefinite Tense: Subject + will/shall + V1.\n   Example: We will study science tomorrow. (हम कल विज्ञान पढ़ेंगे।)"
            ),
            definitions = listOf(
                DefinitionItem("Noun (संज्ञा)", "Name of a person, place, animal, or thing (जैसे: Ram, Lucknow, Book)."),
                DefinitionItem("Verb (क्रिया)", "An action or state word (जैसे: read, write, play, is).")
            ),
            examples = listOf(
                "English: Honest students always respect their teachers.\nहिंदी: ईमानदार छात्र हमेशा अपने शिक्षकों का सम्मान करते हैं।"
            ),
            solvedQuestions = listOf(
                SolvedQuestionItem(
                    question = "Translate into English: 'मैं प्रतिदिन स्कूल जाता हूँ।'",
                    answer = "I go to school every day.",
                    steps = listOf("Subject = I", "Present Indefinite में I के साथ V1 ('go') लगता है।")
                )
            ),
            shortQuestions = listOf(
                SolvedQuestionItem("Why did Margie dislike the mechanical teacher? (हिंदी में उत्तर भी लिखें)", "Margie disliked it because it gave her test after test in Geography and had no human warmth. (क्योंकि वह बार-बार कठिन टेस्ट देता था और उसमें मानवीय अपनापन नहीं था।)")
            ),
            longQuestions = listOf(
                SolvedQuestionItem("Write 5 differences between a printed book and an e-book.", "1. Printed books have paper pages; e-books appear on screens.\n2. Printed books stay fixed; e-books can scroll.\n3. Paper books need no battery; e-books need electricity.\n4. E-books can hold thousands of books in one device.\n5. Both help students learn effectively.")
            ),
            quickRevisionPoints = listOf(
                "He / She / It / Singular के साथ Present Simple में V1 + s/es लगाएँ।",
                "Did के साथ हमेशा क्रिया का पहला रूप (V1) आता है।"
            ),
            mcqs = listOf(
                McqQuestion("c9_e1_q1", "c9_eng_ch1", "c9_english", 9, "Choose the correct verb: 'Ravi ___ to school daily.'", listOf("go", "goes", "going", "gone"), 1, "Ravi एकवचन (Singular) है, इसलिए Present Simple में 'goes' सही है।"),
                McqQuestion("c9_e1_q2", "c9_eng_ch1", "c9_english", 9, "Past form (V2) of 'Write' is:", listOf("Wrote", "Written", "Writing", "Writes"), 0, "Write (V1) -> Wrote (V2) -> Written (V3)।"),
                McqQuestion("c9_e1_q3", "c9_eng_ch1", "c9_english", 9, "Identify the Noun in: 'The Ganga is a holy river.'", listOf("holy", "is", "Ganga", "a"), 2, "Ganga एक विशेष नदी का नाम (Proper Noun) है।")
            )
        ),

        // SOCIAL SCIENCE - Chapter 1
        ChapterContent(
            id = "c9_sst_ch1",
            subjectId = "c9_sst",
            classNumber = 9,
            chapterNumber = 1,
            titleHi = "फ्रांसीसी क्रांति एवं भारत: आकार व स्थिति",
            titleEn = "French Revolution & India Size",
            syllabusReference = "UPMSP कक्षा 9 सामाजिक विज्ञान (इतिहास व भूगोल)",
            verificationStatus = VerificationStatus.SYLLABUS_ALIGNED,
            isContentReady = true,
            introduction = "सामाजिक विज्ञान के अंतर्गत इतिहास में 1789 की फ्रांसीसी क्रांति ने विश्व को स्वतंत्रता, समानता और बंधुत्व के विचार दिए, वहीं भूगोल में हम भारत के अक्षांश, देशांतर और पड़ोसी देशों की स्थिति समझते हैं।",
            learningObjectives = listOf(
                "1789 की फ्रांसीसी क्रांति के प्रमुख कारण और परिणाम जानना।",
                "भारत की भौगोलिक स्थिति (कर्क रेखा व मानक याम्योत्तर) समझना।"
            ),
            simpleHindiNotes = listOf(
                "1. फ्रांसीसी क्रांति (14 जुलाई 1789): बास्तील के किले के पतन के साथ शुरू हुई। फ्रांसीसी समाज तीन एस्टेट्स में बँटा था—प्रथम (पादरी), द्वितीय (कुलीन), और तृतीय (किसान, मजदूर, मध्यम वर्ग)। सारा कर केवल तृतीय एस्टेट चुकाता था।",
                "2. प्रमुख विचारक: रूसो ('सामाजिक अनुबंध'), मॉन्टेस्क्यू ('सत्ता का विभाजन')।",
                "3. भारत की भौगोलिक स्थिति: भारत उत्तरी गोलार्ध में स्थित है। मुख्य भूमि 8°4' उत्तर से 37°6' उत्तर अक्षांश तथा 68°7' पूर्व से 97°25' पूर्व देशांतर के बीच फैली है।",
                "4. कर्क रेखा (23°30' उत्तर) भारत को लगभग दो बराबर भागों में बाँटती है (8 राज्यों से गुजरती है)।",
                "5. भारत की मानक याम्योत्तर रेखा (82°30' पूर्व) उत्तर प्रदेश के मिर्ज़ापुर से होकर गुजरती है।"
            ),
            definitions = listOf(
                DefinitionItem("टाइद (Tithe)", "चर्च द्वारा किसानों से वसूला जाने वाला धार्मिक कर (उपज का 1/10 भाग)।"),
                DefinitionItem("मानक याम्योत्तर", "पूरे देश के लिए एकसमान समय तय करने वाली देशांतर रेखा (82°30' E)।")
            ),
            examples = listOf("उदाहरण: अरुणाचल प्रदेश और गुजरात के बीच स्थानीय समय में लगभग 2 घंटे का अंतर है, इसलिए 82°30' पूर्व को मानक समय माना गया।"),
            solvedQuestions = listOf(
                SolvedQuestionItem("भारत के पड़ोसी देश कौन-कौन से हैं?", "स्थलीय सीमा: पाकिस्तान, अफगानिस्तान, चीन, नेपाल, भूटान, बांग्लादेश, म्यांमार। समुद्री पड़ोसी: श्रीलंका व मालदीव।")
            ),
            shortQuestions = listOf(
                SolvedQuestionItem("फ्रांसीसी क्रांति के तीन मुख्य आदर्श क्या थे?", "स्वतंत्रता (Liberty), समानता (Equality) और बंधुत्व (Fraternity)।")
            ),
            longQuestions = listOf(
                SolvedQuestionItem("फ्रांसीसी क्रांति के प्रमुख सामाजिक और आर्थिक कारण लिखिए।", "1. तीन एस्टेट्स में असमान कर व्यवस्था।\n2. लुई सोलहवें का खाली राजकोष व युद्ध खर्च।\n3. जनसंख्या वृद्धि और 'जीविका संकट' (पावरोटी की कीमतों में भारी वृद्धि)।\n4. दार्शनिकों के नए विचारों का प्रभाव।")
            ),
            quickRevisionPoints = listOf(
                "14 जुलाई 1789 — फ्रांसीसी क्रांति की शुरुआत।",
                "उत्तर प्रदेश के मिर्ज़ापुर से भारत की मानक समय रेखा गुजरती है।"
            ),
            mcqs = listOf(
                McqQuestion("c9_sst1_q1", "c9_sst_ch1", "c9_sst", 9, "फ्रांसीसी क्रांति किस वर्ष प्रारंभ हुई थी?", listOf("1776", "1789", "1815", "1857"), 1, "14 जुलाई 1789 को बास्तील के किले पर हमले के साथ क्रांति शुरू हुई।"),
                McqQuestion("c9_sst1_q2", "c9_sst_ch1", "c9_sst", 9, "भारत की मानक याम्योत्तर (82°30' पूर्व) उत्तर प्रदेश के किस नगर से गुजरती है?", listOf("कानपुर", "मिर्ज़ापुर", "मेरठ", "झाँसी"), 1, "यह रेखा उत्तर प्रदेश के मिर्ज़ापुर से गुजरती है।"),
                McqQuestion("c9_sst1_q3", "c9_sst_ch1", "c9_sst", 9, "कर्क रेखा भारत के कितने राज्यों से होकर गुजरती है?", listOf("6", "7", "8", "9"), 2, "कर्क रेखा गुजरात, राजस्थान, मध्य प्रदेश, छत्तीसगढ़, झारखंड, प. बंगाल, त्रिपुरा व मिज़ोरम (8 राज्यों) से गुजरती है।")
            )
        ),

        // SANSKRIT (Optional/Selected Subject)
        ChapterContent(
            id = "c9_san_ch1",
            subjectId = "c9_sanskrit",
            classNumber = 9,
            chapterNumber = 1,
            titleHi = "वन्दना एवं सुभाषितानि",
            titleEn = "Sanskrit Vandana & Subhashitani",
            syllabusReference = "UPMSP कक्षा 9 संस्कृत • पद्य खंड",
            verificationStatus = VerificationStatus.SYLLABUS_ALIGNED,
            isContentReady = true,
            introduction = "संस्कृत में 'वन्दना' ईश-स्तुति से आरंभ होती है तथा 'सुभाषितानि' का अर्थ है सुंदर व ज्ञानवर्धक वचन, जो विद्यार्थी जीवन में सत्य, विद्या और परिश्रम का महत्व बताते हैं।",
            learningObjectives = listOf(
                "सरल संस्कृत श्लोकों का हिंदी अर्थ समझना।",
                "शब्द-रूप (राम, लता) और धातु-रूप (पठ्, गम्) का प्रारंभिक ज्ञान।"
            ),
            simpleHindiNotes = listOf(
                "1. वन्दना भावार्थ: 'असतो मा सद्गमय, तमसो मा ज्योतिर्गमय' — हे ईश्वर! हमें असत्य से सत्य की ओर और अंधकार से प्रकाश की ओर ले चलो।",
                "2. सुभाषित भावार्थ: 'विद्या ददाति विनयम्' — विद्या मनुष्य को विनम्रता देती है, विनम्रता से योग्यता आती है।",
                "3. व्याकरण: 'पठति' (पठ् धातु, लट् लकार, प्रथम पुरुष, एकवचन) = वह पढ़ता है।"
            ),
            definitions = listOf(
                DefinitionItem("सुभाषित", "सु + भाषित = सुंदर और कल्याणकारी वचन।")
            ),
            examples = listOf("बालकः पुस्तकं पठति। = बालक पुस्तक पढ़ता है।"),
            solvedQuestions = listOf(
                SolvedQuestionItem("'विद्या ददाति विनयम्' का हिंदी अर्थ लिखिए।", "विद्या (ज्ञान) मनुष्य को विनम्रता प्रदान करती है।")
            ),
            shortQuestions = listOf(
                SolvedQuestionItem("'तमसो मा ज्योतिर्गमय' का अर्थ स्पष्ट कीजिए।", "अंधकार (अज्ञान) से प्रकाश (ज्ञान) की ओर ले चलिए।")
            ),
            longQuestions = listOf(
                SolvedQuestionItem("विद्यार्थी जीवन में सुभाषितों का महत्व समझाइए।", "सुभाषित कम शब्दों में जीवन के बड़े मूल्य—सत्य, आलस्य त्याग, गुरु सम्मान और परिश्रम—सिखाते हैं।")
            ),
            quickRevisionPoints = listOf(
                "लट् लकार = वर्तमान काल।",
                "लृट् लकार = भविष्यत् काल।"
            ),
            mcqs = listOf(
                McqQuestion("c9_san1_q1", "c9_san_ch1", "c9_sanskrit", 9, "'पठति' किस लकार का रूप है?", listOf("लृट् लकार", "लट् लकार", "लङ् लकार", "लोट् लकार"), 1, "पठति वर्तमान काल (लट् लकार) का रूप है।"),
                McqQuestion("c9_san1_q2", "c9_san_ch1", "c9_sanskrit", 9, "'विद्या ददाति ___' — रिक्त स्थान की पूर्ति करें:", listOf("धनम्", "विनयम्", "बलम्", "क्रोधम्"), 1, "प्रसिद्ध सूक्ति: विद्या ददाति विनयम्।")
            )
        )
    )

    private fun buildMathCh1Mcqs(): List<McqQuestion> = listOf(
        McqQuestion("c9_m1_q1", "c9_math_ch1", "c9_math", 9, "प्रत्येक परिमेय संख्या होती है:", listOf("प्राकृत संख्या", "पूर्ण संख्या", "पूर्णांक", "वास्तविक संख्या"), 3, "सभी परिमेय और अपरिमेय संख्याएँ वास्तविक संख्याएँ होती हैं।"),
        McqQuestion("c9_m1_q2", "c9_math_ch1", "c9_math", 9, "निम्न में से कौन अपरिमेय संख्या है?", listOf("√4", "√9", "√2", "3/5"), 2, "√2 का मान अनवसानी अनावर्ती होता है, अतः यह अपरिमेय है।"),
        McqQuestion("c9_m1_q3", "c9_math_ch1", "c9_math", 9, "दो परिमेय संख्याओं के बीच कितनी परिमेय संख्याएँ हो सकती हैं?", listOf("केवल एक", "शून्य", "दस", "अपरिमित रूप से अनेक"), 3, "दो परिमेय संख्याओं के बीच अनंत परिमेय संख्याएँ होती हैं।"),
        McqQuestion("c9_m1_q4", "c9_math_ch1", "c9_math", 9, "64^(1/2) का मान क्या होगा?", listOf("8", "32", "4", "16"), 0, "64^(1/2) = √64 = 8।"),
        McqQuestion("c9_m1_q5", "c9_math_ch1", "c9_math", 9, "0.333... का p/q रूप है:", listOf("1/2", "1/3", "3/10", "1/9"), 1, "0.3̄ = 3/9 = 1/3।"),
        McqQuestion("c9_m1_q6", "c9_math_ch1", "c9_math", 9, "1/√5 के हर का परिमेयीकरण करने पर प्राप्त होगा:", listOf("√5", "√5/5", "5/√5", "1/5"), 1, "(1 × √5)/(√5 × √5) = √5/5।"),
        McqQuestion("c9_m1_q7", "c9_math_ch1", "c9_math", 9, "सबसे छोटी प्राकृत संख्या कौन-सी है?", listOf("0", "1", "-1", "2"), 1, "प्राकृत संख्याएँ 1 से प्रारंभ होती हैं।"),
        McqQuestion("c9_m1_q8", "c9_math_ch1", "c9_math", 9, "2⁰ + 3⁰ का मान क्या है?", listOf("0", "1", "2", "5"), 2, "किसी शून्येतर संख्या की घात 0 होने पर मान 1 होता है; अतः 1 + 1 = 2।"),
        McqQuestion("c9_m1_q9", "c9_math_ch1", "c9_math", 9, "1/4 का दशमलव प्रसार किस प्रकार का है?", listOf("सांत", "असांत आवर्ती", "अनावर्ती", "कोई नहीं"), 0, "1/4 = 0.25 (सांत दशमलव)।"),
        McqQuestion("c9_m1_q10", "c9_math_ch1", "c9_math", 9, "π एक ___ संख्या है।", listOf("परिमेय", "अपरिमेय", "पूर्ण", "सम"), 1, "π एक अपरिमेय संख्या है।")
    )
}
