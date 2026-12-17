package com.example.data.seed

import com.example.data.db.AchievementEntity
import com.example.data.db.LessonEntity
import com.example.data.db.QuizQuestionEntity
import com.example.data.seed.CurriculumSeedLevels1To3.v

object CurriculumSeedLevels4To6 {

    fun buildBundles(): List<SeedLessonBundle> = listOf(
        // ==================== LEVEL 4: INTERMEDIATE ====================
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 4,
                chapterOrder = 1,
                category = "Grammar: Gender",
                titleHindi = "लिंग (पुल्लिंग और स्त्रीलिंग)",
                titleTranslit = "Ling (Pulling aur Streeling)",
                titleTamil = "பால் இலக்கணம் (ஆண்பால் & பெண்பால்)",
                titleEnglish = "Hindi Gender (Ling)",
                descriptionTamil = "இந்தியில் உயிரற்ற பொருட்களுக்கும் ஆண்பால் (पुल्लिंग) மற்றும் பெண்பால் (स्त्रीलिंग) இருப்பதை எளிய விதிகளுடன் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Understand masculine and feminine nouns in Hindi—even for everyday objects—with memorable patterns.",
                grammarNoteTamil = "தமிழில் உயிரற்ற பொருட்கள் அஃறிணை. ஆனால் இந்தியில் ஒவ்வொரு பெயர்ச்சொல்லும் ஆண்பால் அல்லது பெண்பால்! குறிப்பு: '-आ' இல் முடியும் பல சொற்கள் ஆண்பால் (कमरा, लड़का), '-ई' இல் முடியும் பல சொற்கள் பெண்பால் (नदी, लड़की, कुर्सी).",
                grammarNoteEnglish = "Every Hindi noun is either masculine (पुल्लिंग) or feminine (स्त्रीलिंग). Helpful clue: nouns ending in -आ are usually masculine (कमरा, पैसा), while nouns ending in -ई are usually feminine (नदी, रोटी, कुर्सी)."
            ),
            vocab = listOf(
                v(4, "Gender", "लड़का → लड़की", "Ladka → Ladki", "சிறுவன் → சிறுமி", "Boy (m.) → Girl (f.)", "लड़का खेलता है और लड़की पढ़ती है।", "Ladka khelta hai aur ladki padhti hai.", "சிறுவன் விளையாடுகிறான், சிறுமி படிக்கிறாள்.", "The boy plays and the girl studies.", "लड़का = சிறுவன் = Boy | लड़की = சிறுமி = Girl"),
                v(4, "Gender", "कमरा (पुल्लिंग)", "Kamra (Masculine)", "அறை (ஆண்பால்)", "Room (masculine)", "यह कमरा बड़ा और हवादार है।", "Yah kamra bada aur hawaadaar hai.", "இந்த அறை பெரியதாகவும் காற்றோட்டமாகவும் உள்ளது.", "This room is big and airy.", "कमरा = அறை = Room | बड़ा = பெரிய = Big | हवादार = காற்றோட்டமான = Airy"),
                v(4, "Gender", "किताब (स्त्रीलिंग)", "Kitaab (Feminine)", "புத்தகம் (பெண்பால்)", "Book (feminine)", "यह किताब बहुत रोचक है।", "Yah kitaab bahut rochak hai.", "இந்தப் புத்தகம் மிகவும் சுவாரசியமாக உள்ளது.", "This book is very interesting.", "किताब = புத்தகம் = Book | रोचक = சுவாரசியமான = Interesting"),
                v(4, "Gender", "नदी (स्त्रीलिंग)", "Nadi (Feminine)", "ஆறு / நதி (பெண்பால்)", "River (feminine)", "कावेरी एक पवित्र नदी है।", "Kaaveri ek pavitra nadi hai.", "காவிரி ஒரு புனித நதி.", "Kaveri is a sacred river.", "पवित्र = புனிதமான = Sacred | नदी = ஆறு = River"),
                v(4, "Gender", "अध्यापक → अध्यापिका", "Adhyaapak → Adhyaapika", "ஆசிரியர் → ஆசிரியை", "Male teacher → Female teacher", "हमारी अध्यापिका प्यार से पढ़ाती हैं।", "Hamaari adhyaapika pyaar se padhaati hain.", "எங்கள் ஆசிரியை அன்பாகக் கற்பிக்கிறார்.", "Our teacher teaches with kindness.", "अध्यापिका = ஆசிரியை = Teacher (f.) | प्यार से = அன்பாக = Kindly")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 4,
                chapterOrder = 2,
                category = "Grammar: Plurals",
                titleHindi = "वचन (एकवचन और बहुवचन)",
                titleTranslit = "Vachan (Ekvachan aur Bahuvachan)",
                titleTamil = "ஒருமை மற்றும் பன்மை (वचन)",
                titleEnglish = "Singular & Plural (Vachan)",
                descriptionTamil = "ஒருமைப் பெயர்ச்சொற்களைப் பன்மையாக மாற்றும் நான்கு எளிய இந்தி விதிகளைப் பயிற்சி செய்யுங்கள்.",
                descriptionEnglish = "Transform singular nouns into plurals accurately across masculine and feminine patterns.",
                grammarNoteTamil = "4 எளிய விதிகள்: (1) ஆண்பால் '-आ' -> '-ए' (लड़का→लड़के). (2) பிற ஆண்பால் மாறாது (घर→घर). (3) பெண்பால் மெய் முடிவு -> '-एँ' (किताब→किताबें). (4) பெண்பால் '-ई' -> '-इयाँ' (नदी→नदियाँ).",
                grammarNoteEnglish = "Four clear rules: (1) Masc. -आ → -ए (केला→केले). (2) Other masc. stay the same (पेड़→पेड़). (3) Fem. consonant → +एँ (किताब→किताबें). (4) Fem. -ई → -इयाँ (लड़की→लड़कियाँ)."
            ),
            vocab = listOf(
                v(4, "Plurals", "केला → केले", "Kela → Kele", "வாழைப்பழம் → வாழைப்பழங்கள்", "Banana → Bananas", "टोकरी में पके केले रखे हैं।", "Tokri mein pake kele rakhe hain.", "கூடையில் பழுத்த வாழைப்பழங்கள் வைக்கப்பட்டுள்ளன.", "Ripe bananas are kept in the basket.", "टोकरी = கூடை = Basket | पके = பழுத்த = Ripe | केले = வாழைப்பழங்கள் = Bananas"),
                v(4, "Plurals", "किताब → किताबें", "Kitaab → Kitaabein", "புத்தகம் → புத்தகங்கள்", "Book → Books", "पुस्तकालय में कई किताबें हैं।", "Pustakaalay mein kai kitaabein hain.", "நூலகத்தில் பல புத்தகங்கள் உள்ளன.", "There are many books in the library.", "पुस्तकालय = நூலகம் = Library | कई = பல = Many"),
                v(4, "Plurals", "लड़की → लड़कियाँ", "Ladki → Ladkiyaan", "சிறுமி → சிறுமிகள்", "Girl → Girls", "लड़कियाँ गाना गा रही हैं।", "Ladkiyaan gaana gaa rahi hain.", "சிறுமிகள் பாடல் பாடிக்கொண்டிருக்கிறார்கள்.", "The girls are singing a song.", "गाना = பாடல் = Song | गा रही हैं = பாடுகிறார்கள் = Are singing"),
                v(4, "Plurals", "कमरा → कमरे", "Kamra → Kamre", "அறை → அறைகள்", "Room → Rooms", "इस घर में तीन कमरे हैं।", "Is ghar mein teen kamre hain.", "இந்த வீட்டில் மூன்று அறைகள் உள்ளன.", "There are three rooms in this house.", "कमरे = அறைகள் = Rooms"),
                v(4, "Plurals", "कहानी → कहानियाँ", "Kahaani → Kahaaniyaan", "கதை → கதைகள்", "Story → Stories", "बच्चों को कहानियाँ सुनना अच्छा लगता है।", "Bachchon ko kahaaniyaan sunna achha lagta hai.", "குழந்தைகளுக்குக் கதைகள் கேட்பது மிகவும் பிடிக்கும்.", "Children enjoy listening to stories.", "कहानियाँ = கதைகள் = Stories | सुनना = கேட்பது = Listening")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 4,
                chapterOrder = 3,
                category = "Adjectives & Adverbs",
                titleHindi = "संज्ञा, विशेषण और क्रिया-विशेषण",
                titleTranslit = "Sangya, Visheshan aur Kriya-Visheshan",
                titleTamil = "பெயர்ச்சொல், பெயரடை & வினையடை",
                titleEnglish = "Nouns, Adjectives & Adverbs",
                descriptionTamil = "உங்கள் இந்தி வாக்கியங்களை வண்ணமயமாகவும் தெளிவாகவும் மாற்றும் பெயரடைகள் மற்றும் வினையடைகள்.",
                descriptionEnglish = "Enrich your Hindi descriptions with vivid adjectives and natural adverbs.",
                grammarNoteTamil = "பெயரடை (विशेषण) பெயர்ச்சொல்லை விவரிக்கும்: मीठा आम (இனிப்பு மாம்பழம்). வினையடை (क्रिया-विशेषण) செயலை விவரிக்கும்: धीरे चलो (மெதுவாக நட), तेज़ दौड़ो (வேகமாக ஓடு).",
                grammarNoteEnglish = "Adjectives describe nouns (सुंदर फूल = beautiful flower). Adverbs describe actions (धीरे बोलो = speak slowly, जल्दी आओ = come quickly)."
            ),
            vocab = listOf(
                v(4, "Adjectives", "सुंदर", "Sundar", "அழகான", "Beautiful", "यह बगीचा बहुत सुंदर है।", "Yah bageecha bahut sundar hai.", "இந்தத் தோட்டம் மிகவும் அழகாக உள்ளது.", "This garden is very beautiful.", "बगीचा = தோட்டம் = Garden | सुंदर = அழகான = Beautiful"),
                v(4, "Adjectives", "ईमानदार", "Eemaandaar", "நேர்மையான", "Honest", "ईमानदार व्यक्ति का सब सम्मान करते हैं।", "Eemaandaar vyakti ka sab sammaan karte hain.", "நேர்மையான மனிதரை அனைவரும் மதிப்பார்கள்.", "Everyone respects an honest person.", "व्यक्ति = மனிதர் = Person | सम्मान = மரியாதை = Respect"),
                v(4, "Adjectives", "मेहनती", "Mehnati", "கடின உழைப்பாளி", "Hardworking", "मेहनती विद्यार्थी हमेशा सफल होते हैं।", "Mehnati vidyaarthi hamesha saphal hote hain.", "கடினமாக உழைக்கும் மாணவர்கள் எப்போதும் வெற்றி பெறுவார்கள்.", "Hardworking students always succeed.", "विद्यार्थी = மாணவர் = Student | हमेशा = எப்போதும் = Always | सफल = வெற்றி = Successful"),
                v(4, "Adverbs", "धीरे-धीरे", "Dheere-dheere", "மெதுமெதுவாக", "Slowly / Gradually", "धीरे-धीरे आप धाराप्रवाह हिंदी बोलने लगेंगे।", "Dheere-dheere aap dhaaraapravaah Hindi bolne lagenge.", "மெதுமெதுவாக நீங்கள் சரளமாக இந்தி பேசத் தொடங்குவீர்கள்.", "Gradually you will begin speaking fluent Hindi.", "धीरे-धीरे = மெதுவாக = Gradually | धाराप्रवाह = சரளமாக = Fluently"),
                v(4, "Adverbs", "जल्दी", "Jaldi", "விரைவாக / சீக்கிரம்", "Quickly / Early", "मैं रोज़ सुबह जल्दी उठता हूँ।", "Main roz subah jaldi uthta hoon.", "நான் தினமும் காலையில் சீக்கிரம் எழுந்திருக்கிறேன்.", "I wake up early every morning.", "जल्दी = சீக்கிரம் = Early | उठता हूँ = எழுகிறேன் = Wake up")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 4,
                chapterOrder = 4,
                category = "Postpositions",
                titleHindi = "कारक और परसर्ग (में, पर, से, का)",
                titleTranslit = "Kaarak aur Parsarg (Mein, Par, Se, Ka)",
                titleTamil = "வேற்றுமை உருபுகள் (में, पर, से, को, का)",
                titleEnglish = "Postpositions (Karaka)",
                descriptionTamil = "தமிழின் 'இல், மேல், இருந்து, உடைய, க்காக' போன்ற வேற்றுமை உருபுகளுக்கு இணையான இந்திச் சொற்களைக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Master Hindi postpositions that follow nouns just like Tamil case suffixes.",
                grammarNoteTamil = "ஆங்கிலத்தில் 'in the house' என்று முன்பு வரும்; ஆனால் தமிழிலும் இந்தியிலும் பெயர்ச்சொல்லுக்குப் பின்பு வரும்! घर में (வீட்டில்), मेज़ पर (மேசையின் மேல்), कलम से (பேனாவால்), मेरे लिए (எனக்காக).",
                grammarNoteEnglish = "Unlike English prepositions, Hindi uses postpositions right AFTER the noun—just like Tamil! का/के/की agrees with the OWNED noun: राम की किताब (Ram's book, f.)."
            ),
            vocab = listOf(
                v(4, "Postpositions", "में", "Mein", "இல் / உள்ளே", "In / Inside", "बस्ते में किताबें हैं।", "Baste mein kitaabein hain.", "பைக்குள் புத்தகங்கள் உள்ளன.", "The books are in the bag.", "बस्ते में = பையில் = In the bag"),
                v(4, "Postpositions", "पर", "Par", "மேல் / இல்", "On / At", "मेज़ पर एक गिलास रखा है।", "Mez par ek gilaas rakha hai.", "மேசையின் மேல் ஒரு குவளை வைக்கப்பட்டுள்ளது.", "A glass is kept on the table.", "मेज़ पर = மேசையின் மேல் = On the table"),
                v(4, "Postpositions", "से", "Se", "இருந்து / ஆல்", "From / With / By", "मैं बस से स्कूल जाता हूँ।", "Main bus se school jaata hoon.", "நான் பேருந்தில் பள்ளிக்குச் செல்கிறேன்.", "I go to school by bus.", "बस से = பேருந்தில் = By bus"),
                v(4, "Postpositions", "के लिए", "Ke liye", "க்காக", "For", "यह उपहार तुम्हारे लिए है।", "Yah upahaar tumhaare liye hai.", "இந்தப் பரிசு உனக்காக.", "This gift is for you.", "उपहार = பரிசு = Gift | तुम्हारे लिए = உனக்காக = For you"),
                v(4, "Postpositions", "का / के / की", "Ka / Ke / Ki", "உடைய / இன்", "Of / 's", "भारत की संस्कृति महान है।", "Bhaarat ki sanskriti mahaan hai.", "இந்தியாவின் பண்பாடு மகத்தானது.", "India's culture is great.", "भारत की = இந்தியாவின் = India's | संस्कृति = பண்பாடு = Culture | महान = மகத்தான = Great")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 4,
                chapterOrder = 5,
                category = "Paragraphs",
                titleHindi = "अनुच्छेद लेखन",
                titleTranslit = "Anuchhed Lekhan",
                titleTamil = "பத்தி அமைத்தல் (Paragraph Writing)",
                titleEnglish = "Paragraph Formation",
                descriptionTamil = "பல சிறு வாக்கியங்களை இணைத்து அழகான இந்திப் பத்திகளை உருவாக்கும் திறனை வளர்த்துக்கொள்ளுங்கள்.",
                descriptionEnglish = "Connect clear Hindi sentences into smooth, expressive short paragraphs.",
                grammarNoteTamil = "ஒரு நல்ல பத்திக்கு 3 பகுதிகள்: (1) தலைப்பு அறிமுகம், (2) 2–3 விளக்க வாக்கியங்கள், (3) முடிவுரை. 'और' (மற்றும்), 'क्योंकि' (ஏனென்றால்), 'इसलिए' (அதனால்) போன்ற இணைப்புச் சொற்களைப் பயன்படுத்தவும்.",
                grammarNoteEnglish = "Build clean paragraphs using connectors: और (and), फिर (then), क्योंकि (because), and इसलिए (therefore)."
            ),
            vocab = listOf(
                v(4, "Paragraphs", "मेरा परिवार", "Mera Parivaar", "என் குடும்பம்", "My Family (Paragraph)", "मेरा परिवार बहुत प्यारा है। मेरे घर में माता-पिता और मेरी बहन रहते हैं। हम सब शाम को साथ में भोजन करते हैं और एक-दूसरे की मदद करते हैं।", "Mera parivaar bahut pyaara hai. Mere ghar mein maata-pita aur meri bahan rehte hain. Hum sab shaam ko saath mein bhojan karte hain aur ek-doosre ki madad karte hain.", "என் குடும்பம் மிகவும் அன்பானது. என் வீட்டில் அம்மா-அப்பா மற்றும் என் சகோதரி வசிக்கிறோம். நாங்கள் அனைவரும் மாலையில் ஒன்றாக உணவு உண்டு ஒருவருக்கொருவர் உதவுகிறோம்.", "My family is very loving. My parents and sister live in my home. We all eat dinner together in the evening and help one another.", "परिवार = குடும்பம் = Family | साथ में = ஒன்றாக = Together | मदद = உதவி = Help"),
                v(4, "Paragraphs", "पेड़ों का महत्व", "Pedon ka Mahatva", "மரங்களின் முக்கியத்துவம்", "Importance of Trees", "पेड़ हमारे सच्चे मित्र हैं। वे हमें स्वच्छ हवा, छाया और मीठे फल देते हैं। हमें अधिक से अधिक पेड़ लगाने चाहिए।", "Ped hamaare sachche mitra hain. Ve humein swachh hawa, chhaaya aur meethe phal dete hain. Humein adhik se adhik ped lagaane chaahiye.", "மரங்கள் நம் உண்மையான நண்பர்கள். அவை நமக்குத் தூய காற்று, நிழல் மற்றும் இனிப்பான பழங்களைத் தருகின்றன. நாம் அதிக அளவில் மரங்களை நட வேண்டும்.", "Trees are our true friends. They give us clean air, shade, and sweet fruits. We should plant as many trees as possible.", "सच्चे मित्र = உண்மையான நண்பர்கள் = True friends | छाया = நிழல் = Shade | लगाने चाहिए = நட வேண்டும் = Should plant")
            )
        ),

        // ==================== LEVEL 5: UPPER INTERMEDIATE ====================
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 5,
                chapterOrder = 1,
                category = "Complex Sentences",
                titleHindi = "मिश्रित वाक्य और योजक",
                titleTranslit = "Mishrit Vaakya aur Yojak",
                titleTamil = "கூட்டு வாக்கியங்கள் & இணைப்புச் சொற்கள்",
                titleEnglish = "Complex Sentences & Conjunctions",
                descriptionTamil = "காரணம், நிபந்தனை மற்றும் முரண்பாடுகளைத் துல்லியமாக வெளிப்படுத்தும் இணைப்புச் சொற்களைக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Express reasons, contrasts, and conditions using rich Hindi conjunction pairs.",
                grammarNoteTamil = "இணைச் சொற்கள்: अगर...तो (இருந்தால்...அப்போது), जब...तब (எப்போது...அப்போது), हालाँकि...फिर भी (இருந்தாலும்...எனினும்). இவை உங்கள் இந்தியை இயல்பாகவும் வளமாகவும் ஆக்கும்.",
                grammarNoteEnglish = "Hindi loves correlative pairs: अगर...तो (if...then), जब...तब (when...then), जैसे...वैसे (as...so)."
            ),
            vocab = listOf(
                v(5, "Conjunctions", "क्योंकि", "Kyonki", "ஏனென்றால்", "Because", "मैं आज स्कूल नहीं गया क्योंकि मुझे बुखार था।", "Main aaj school nahin gaya kyonki mujhe bukhaar tha.", "எனக்குக் காய்ச்சல் இருந்ததால் இன்று நான் பள்ளிக்குச் செல்லவில்லை.", "I did not go to school today because I had a fever.", "क्योंकि = ஏனென்றால் = Because | बुखार = காய்ச்சல் = Fever"),
                v(5, "Conjunctions", "लेकिन / परंतु", "Lekin / Parantu", "ஆனால்", "But / However", "बारिश हो रही थी, लेकिन हम समय पर पहुँच गए।", "Baarish ho rahi thi, lekin hum samay par pahunch gaye.", "மழை பெய்து கொண்டிருந்தது, ஆனால் நாங்கள் சரியான நேரத்தில் சென்று சேர்ந்தோம்.", "It was raining, but we reached on time.", "लेकिन = ஆனால் = But | समय पर = சரியான நேரத்தில் = On time"),
                v(5, "Conjunctions", "इसलिए", "Isliye", "அதனால் / எனவே", "Therefore / So", "उसने खूब मेहनत की, इसलिए वह प्रथम आया।", "Usne khoob mehnat ki, isliye vah pratham aaya.", "அவன் கடுமையாக உழைத்தான், அதனால் முதல் இடத்தைப் பிடித்தான்.", "He worked very hard, so he came first.", "मेहनत = உழைப்பு = Hard work | इसलिए = அதனால் = Therefore | प्रथम = முதல் = First"),
                v(5, "Conjunctions", "अगर ... तो", "Agar ... to", "ஒருவேளை ... என்றால்", "If ... then", "अगर तुम रोज़ अभ्यास करोगे, तो जल्दी सीख जाओगे।", "Agar tum roz abhyaas karoge, to jaldi seekh jaaoge.", "நீ தினமும் பயிற்சி செய்தால், விரைவில் கற்றுக்கொள்வாய்.", "If you practice daily, you will learn quickly.", "अगर = என்றால் = If | अभ्यास = பயிற்சி = Practice | तो = அப்போது = Then")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 5,
                chapterOrder = 2,
                category = "Idioms",
                titleHindi = "लोकप्रिय हिंदी मुहावरे",
                titleTranslit = "Lokpriya Hindi Muhaavare",
                titleTamil = "பிரபலமான இந்தி மரபுத்தொடர்கள் (முஹாவரே)",
                titleEnglish = "Hindi Idioms & Phrases (Muhavare)",
                descriptionTamil = "நேரடிப் பொருளை விட ஆழமான உருவகப் பொருள் தரும் அழகிய இந்தி மரபுத்தொடர்கள்.",
                descriptionEnglish = "Sound like a fluent native speaker with expressive Hindi idioms and their real meanings.",
                grammarNoteTamil = "மரபுத்தொடர்களைச் சொல்-சொல்லாக மொழிபெயர்க்கக் கூடாது! எ.கா: 'आँखों का तारा' நேரடிப் பொருள் 'கண்ணின் நட்சத்திரம்', ஆனால் உண்மையான பொருள் 'மிகவும் அன்பானவர்' (கண்மணி போன்றவர்).",
                grammarNoteEnglish = "Idioms carry figurative meanings rather than literal ones. For example, 'नौ दो ग्यारह होना' literally means 'to become 9+2=11', but really means 'to flee swiftly'!"
            ),
            vocab = listOf(
                v(5, "Idioms", "आँखों का तारा", "Aankhon ka taara", "கண்மணி / மிகவும் அன்பானவர்", "Apple of one's eye (very dear)", "छोटा आरव अपने माता-पिता की आँखों का तारा है।", "Chhota Aarav apne maata-pita ki aankhon ka taara hai.", "சிறுவன் ஆரவ் தன் பெற்றோருக்குக் கண்மணி போன்றவன்.", "Little Aarav is the apple of his parents' eyes.", "आँखों का तारा = கண்மணி (நேரடி: கண்ணின் விண்மீன்) = Very dear"),
                v(5, "Idioms", "नौ दो ग्यारह होना", "Nau do gyaarah hona", "தப்பி ஓடுதல் / மாயமாதல்", "To run away quickly", "पुलिस को देखते ही चोर नौ दो ग्यारह हो गया।", "Police ko dekhte hi chor nau do gyaarah ho gaya.", "காவல்துறையைப் பார்த்தவுடன் திருடன் தப்பி ஓடிவிட்டான்.", "Seeing the police, the thief fled immediately.", "चोर = திருடன் = Thief | नौ दो ग्यारह होना = தப்பி ஓடுதல் = To flee"),
                v(5, "Idioms", "कमर कसना", "Kamar kasna", "முழு ஆயத்தமாதல் / உறுதி பூணுதல்", "To gear up / prepare firmly", "विद्यार्थियों ने परीक्षा के लिए कमर कस ली है।", "Vidyaarthiyon ne pareeksha ke liye kamar kas li hai.", "மாணவர்கள் தேர்வுக்காக முழுமையாகத் தயாராகிவிட்டார்கள்.", "The students have geared up for the examination.", "कमर कसना = தயாராதல் = To brace/prepare"),
                v(5, "Idioms", "ईद का चाँद होना", "Eid ka chaand hona", "மிகவும் அரிதாகக் காணப்படுதல்", "Rarely seen (once in a blue moon)", "अरे मित्र, तुम तो ईद का चाँद हो गए हो!", "Are mitra, tum to Eid ka chaand ho gaye ho!", "நண்பா, உன்னைப் பார்ப்பதே அரிதாகிவிட்டதே!", "Hey friend, you are rarely seen these days!", "ईद का चाँद = அரிதாகத் தென்படுபவர் = Rarely seen"),
                v(5, "Idioms", "हाथ बँटाना", "Haath bantaana", "கைகொடுத்து உதவுதல்", "To lend a helping hand", "हमें घर के काम में माता-पिता का हाथ बँटाना चाहिए।", "Humein ghar ke kaam mein maata-pita ka haath bantaana chaahiye.", "வீட்டு வேலைகளில் பெற்றோருக்கு நாம் உதவ வேண்டும்.", "We should lend our parents a helping hand with household chores.", "हाथ बँटाना = உதவுதல் = To help out")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 5,
                chapterOrder = 3,
                category = "Proverbs",
                titleHindi = "हिंदी लोकोक्तियाँ (कहावतें)",
                titleTranslit = "Hindi Lokoktiyaan (Kahaavatein)",
                titleTamil = "இந்திப் பழமொழிகள் (Proverbs)",
                titleEnglish = "Hindi Proverbs & Wisdom",
                descriptionTamil = "தமிழ்ப் பழமொழிகளுடன் ஒப்பிட்டுப் புரிந்துகொள்ளக்கூடிய சுவையான இந்திப் பழமொழிகள்.",
                descriptionEnglish = "Discover timeless Hindi proverbs alongside their closest Tamil & English equivalents.",
                grammarNoteTamil = "பல இந்திப் பழமொழிகளுக்கு அப்படியே பொருந்தும் தமிழ்ப் பழமொழிகள் உள்ளன! எ.கா: 'आसमान से गिरा, खजूर में अटका' = 'வானத்திலிருந்து விழுந்து பேரீச்சையில் சிக்கியது' (புலி வாயிலிருந்து தப்பி முதலை வாயில்).",
                grammarNoteEnglish = "Proverbs (लोकोक्तियाँ) are complete wise sayings used independently to summarize a life lesson."
            ),
            vocab = listOf(
                v(5, "Proverbs", "नाच न जाने आँगन टेढ़ा", "Naach na jaane aangan tedha", "ஆடத் தெரியாதவளுக்குக் கூடம் கோணல்", "A bad workman blames his tools", "खुद अभ्यास नहीं किया और पेपर को कठिन बताया — इसे कहते हैं नाच न जाने आँगन टेढ़ा।", "Khud abhyaas nahin kiya aur paper ko kathin bataaya — ise kehte hain naach na jaane aangan tedha.", "தானே படிக்காமல் வினாத்தாள் கடினம் என்கிறான் — ஆடத் தெரியாதவளுக்குக் கூடம் கோணல்!", "He didn't practice and blamed the exam paper — a bad workman blames his tools.", "आँगन = முற்றம் = Courtyard | टेढ़ा = கோணல் = Crooked"),
                v(5, "Proverbs", "अकेला चना भाड़ नहीं फोड़ सकता", "Akela chana bhaad nahin phod sakta", "தனி மரம் தோப்பாகாது", "One person alone cannot do a huge task (unity is strength)", "सफ़ाई अभियान सबके सहयोग से सफल होगा, क्योंकि अकेला चना भाड़ नहीं फोड़ सकता।", "Safaai abhiyaan sabke sahyog se saphal hoga, kyonki akela chana bhaad nahin phod sakta.", "அனைவரின் ஒத்துழைப்பால்தான் தூய்மை இயக்கம் வெற்றி பெறும்; தனி மரம் தோப்பாகாது.", "The cleanliness drive succeeds with everyone's cooperation, for one person alone cannot do it all.", "अकेला = தனி = Alone | सहयोग = ஒத்துழைப்பு = Cooperation"),
                v(5, "Proverbs", "बूँद-बूँद से घड़ा भरता है", "Boond-boond se ghada bharta hai", "சிறு துளி பெரு வெள்ளம்", "Drop by drop fills the pot (small efforts add up)", "रोज़ पाँच शब्द सीखो; बूँद-बूँद से घड़ा भरता है।", "Roz paanch shabd seekho; boond-boond se ghada bharta hai.", "தினமும் ஐந்து சொற்கள் கற்றுக்கொள்ளுங்கள்; சிறு துளி பெரு வெள்ளம்!", "Learn five words a day; drop by drop fills the pot.", "बूँद = துளி = Drop | घड़ा = குடம் = Pot | भरता है = நிரம்புகிறது = Fills"),
                v(5, "Proverbs", "जैसी करनी वैसी भरनी", "Jaisi karni waisi bharni", "வினை விதைத்தவன் வினை அறுப்பான்", "As you sow, so shall you reap", "हमेशा अच्छे कर्म करो, क्योंकि जैसी करनी वैसी भरनी।", "Hamesha achhe karm karo, kyonki jaisi karni waisi bharni.", "எப்போதும் நற்செயல்களே செய்க; வினை விதைத்தவன் வினை அறுப்பான்.", "Always do good deeds, for as you sow, so shall you reap.", "करनी = செயல் = Deeds | भरनी = பலன் = Harvest/Result")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 5,
                chapterOrder = 4,
                category = "Letter & Essay Writing",
                titleHindi = "पत्र लेखन और निबंध",
                titleTranslit = "Patra Lekhan aur Nibandh",
                titleTamil = "கடிதம் & கட்டுரை எழுதுதல்",
                titleEnglish = "Letter & Essay Writing",
                descriptionTamil = "பள்ளி விடுப்புக் கடிதம் (औपचारिक पत्र), நண்பருக்குக் கடிதம் (अनौपचारिक पत्र) மற்றும் கட்டுரை அமைப்பைக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Write well-structured formal applications, friendly letters, and exam-ready Hindi essays.",
                grammarNoteTamil = "அலுவலக/பள்ளி கடிதம் (औपचारिक पत्र) 'सेवा में' (பெறுநர்) என்று தொடங்கி 'आपका आज्ञाकारी शिष्य/शिष्या' என்று முடியும். நண்பருக்கு 'प्रिय मित्र' என்று தொடங்கி 'तुम्हारा मित्र' என்று முடியும்.",
                grammarNoteEnglish = "Formal letters open with 'सेवा में' (To), include 'विषय' (Subject), and close with 'भवदीय' or 'आपका आज्ञाकारी छात्र'."
            ),
            vocab = listOf(
                v(5, "Letter Writing", "सेवा में, प्रधानाचार्य महोदय", "Seva mein, Pradhaanaachaarya Mahoday", "பெறுநர்: தலைமை ஆசிரியர் அவர்களுக்கு", "To, The Respected Principal", "सेवा में, प्रधानाचार्य महोदय, विषय: दो दिन के अवकाश हेतु प्रार्थना पत्र।", "Seva mein, Pradhaanaachaarya Mahoday, Vishay: do din ke avakaash hetu praarthana patra.", "பெறுநர்: தலைமை ஆசிரியர் அவர்களுக்கு, பொருள்: இரண்டு நாள் விடுப்பு விண்ணப்பம்.", "To, The Principal, Subject: Application for two days' leave.", "विषय = பொருள் = Subject | अवकाश = விடுப்பு = Leave | प्रार्थना पत्र = விண்ணப்பக் கடிதம் = Application"),
                v(5, "Letter Writing", "सविनय निवेदन है कि...", "Savinay nivedan hai ki...", "பணிவான வேண்டுகோள் என்னவென்றால்...", "I humbly request / state that...", "सविनय निवेदन है कि मुझे कल से बुखार है, अतः कृपया दो दिन का अवकाश प्रदान करें।", "Savinay nivedan hai ki mujhe kal se bukhaar hai, atah kripaya do din ka avakaash pradaan karein.", "நேற்றிலிருந்து எனக்குக் காய்ச்சல் இருப்பதால், தயவுசெய்து இரண்டு நாள் விடுப்பு வழங்குமாறு பணிவுடன் கேட்டுக்கொள்கிறேன்.", "I humbly state that I have had a fever since yesterday, so please grant me two days' leave.", "सविनय निवेदन = பணிவான வேண்டுகோள் = Humble request | प्रदान करें = வழங்கவும் = Please grant"),
                v(5, "Letter Writing", "प्रिय मित्र / सखी", "Priya Mitra / Sakhi", "அன்புள்ள நண்பா / தோழி", "Dear Friend", "प्रिय मित्र कार्तिक, आशा है कि तुम और तुम्हारा परिवार सकुशल होंगे।", "Priya mitra Kaartik, aasha hai ki tum aur tumhaara parivaar sakushal honge.", "அன்புள்ள நண்பன் கார்த்திக், நீயும் உன் குடும்பத்தினரும் நலமாக இருப்பீர்கள் என நம்புகிறேன்.", "Dear friend Karthik, I hope you and your family are doing well.", "आशा है = நம்புகிறேன் = Hope | सकुशल = நலமாக = Well and safe"),
                v(5, "Essay Writing", "प्रस्तावना और उपसंहार", "Prastaavana aur Upsanhaar", "முன்னுரை மற்றும் முடிவுரை", "Introduction & Conclusion", "निबंध की शुरुआत प्रभावशाली प्रस्तावना से और अंत सार्थक उपसंहार से करें।", "Nibandh ki shuruaat prabhaavshaali prastaavana se aur ant saarthak upsanhaar se karein.", "கட்டுரையைச் சிறந்த முன்னுரையுடன் தொடங்கி அர்த்தமுள்ள முடிவுரையுடன் முடிக்கவும்.", "Begin an essay with an engaging introduction and end with a meaningful conclusion.", "निबंध = கட்டுரை = Essay | प्रस्तावना = முன்னுரை = Introduction | उपसंहार = முடிவுரை = Conclusion")
            )
        ),

        // ==================== LEVEL 6: ADVANCED ====================
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 6,
                chapterOrder = 1,
                category = "Advanced Grammar",
                titleHindi = "संधि, समास और वाच्य",
                titleTranslit = "Sandhi, Samaas aur Vaachya",
                titleTamil = "புணர்ச்சி (संधि), தொகை (समास) & செய்வினை-செயப்பாட்டுவினை",
                titleEnglish = "Sandhi, Samas & Active/Passive Voice",
                descriptionTamil = "உயர்நிலைத் தேர்வுகளுக்குத் தேவையான சந்தி, சமாஸ் மற்றும் வாச்சிய இலக்கண நுணுக்கங்கள்.",
                descriptionEnglish = "Master word-joining (Sandhi), compound words (Samas), and Active/Passive voice (Vaachya).",
                grammarNoteTamil = "தமிழ் இலக்கணத்தின் புணர்ச்சி (சந்தி) மற்றும் தொகைநிலைத் தொடர் (சமாஸ்) ஆகியவற்றோடு ஒப்பிட்டுப் பார்த்தால் இந்தி உயர்நிலை இலக்கணம் மிகவும் எளிதாகப் புரியும்! எ.கா: विद्या + आलय = विद्यालय.",
                grammarNoteEnglish = "Sandhi blends neighboring sounds (सूर्य + उदय = सूर्योदय). Samas compresses phrases into rich compound words (रसोई के लिए घर = रसोईघर)."
            ),
            vocab = listOf(
                v(6, "Advanced Grammar", "विद्या + आलय = विद्यालय", "Vidya + Aalay = Vidyaalay", "கல்வி + இல்லம் = பள்ளிக்கூடம் (தீர்க்க சந்தி)", "Knowledge + Abode = School (Deergha Sandhi)", "विद्यालय ज्ञान का मंदिर है।", "Vidyaalay gyaan ka mandir hai.", "பள்ளி அறிவின் கோயில்.", "School is a temple of knowledge.", "विद्या = கல்வி = Knowledge | आलय = இல்லம் = Abode"),
                v(6, "Advanced Grammar", "सूर्य + उदय = सूर्योदय", "Soorya + Uday = Sooryoday", "சூரியன் + உதயம் = சூரியோதயம் (குண சந்தி)", "Sun + Rise = Sunrise (Guna Sandhi)", "कन्याकुमारी का सूर्योदय अद्भुत होता है।", "Kanyakumari ka sooryoday adbhut hota hai.", "கன்னியாகுமரியின் சூரியோதயம் அற்புதமானது.", "The sunrise at Kanyakumari is breathtaking.", "सूर्योदय = சூரியோதயம் = Sunrise | अद्भुत = அற்புதமான = Wonderful"),
                v(6, "Advanced Grammar", "द्वंद्व समास: माता-पिता", "Dvandva Samaas: Maata-Pita", "உம்மைத்தொகை: தாயும் தந்தையும்", "Copulative Compound: Parents", "माता-पिता की सेवा करना हमारा कर्तव्य है।", "Maata-pita ki seva karna hamaara kartavya hai.", "பெற்றோருக்குச் சேவை செய்வது நம் கடமை.", "Serving our parents is our duty.", "कर्तव्य = கடமை = Duty | सेवा = சேவை = Service"),
                v(6, "Advanced Grammar", "कर्मवाच्य (द्वारा)", "Karmavaachya (Passive Voice)", "செயப்பாட்டு வினை ('ஆல்')", "Passive Voice ('by')", "विद्यार्थियों द्वारा सुंदर चित्र बनाया गया।", "Vidyaarthiyon dwaara sundar chitra banaaya gaya.", "மாணவர்களால் அழகிய ஓவியம் வரையப்பட்டது.", "A beautiful painting was made by the students.", "द्वारा = ஆல் = By | चित्र = ஓவியம் = Painting | बनाया गया = வரையப்பட்டது = Was made")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 6,
                chapterOrder = 2,
                category = "Literature & Poetry",
                titleHindi = "हिंदी साहित्य और कबीर-रहीम के दोहे",
                titleTranslit = "Hindi Saahitya aur Kabir-Rahim ke Dohe",
                titleTamil = "இந்தி இலக்கியம் & கபீர்-ரஹீம் குறள்கள்",
                titleEnglish = "Hindi Literature & Classic Poetry",
                descriptionTamil = "திருக்குறள் போலவே வாழ்வியல் அறம் கூறும் கபீர்தாசர் மற்றும் ரஹீம் அவர்களின் புகழ்பெற்ற தோஹாக்கள்.",
                descriptionEnglish = "Appreciate timeless two-line Dohas by Saint Kabir and Poet Rahim with Tamil & English reflections.",
                grammarNoteTamil = "தமிழில் திருக்குறள் ஈரடி வெண்பா போல, இந்தியில் 'दोहा' (தோஹா) ஈரடிச் செய்யுள்! குறுகிய சொற்களில் ஆழமான வாழ்க்கை உண்மைகளைக் கூறுவது இதன் சிறப்பு.",
                grammarNoteEnglish = "Like Tamil Thirukkural couplets, Hindi 'Dohe' pack profound philosophy into two rhythmic, memorable lines."
            ),
            vocab = listOf(
                v(6, "Poetry", "ऐसी वाणी बोलिए, मन का आपा खोय।", "Aisi vaani boliye, man ka aapa khoy.", "மனதில் ஆணவமின்றி இனிய சொற்களையே பேசுங்கள்.", "Speak such gentle words that ego dissolves.", "ऐसी वाणी बोलिए, मन का आपा खोय। औरन को शीतल करे, आपहुँ शीतल होय॥", "Aisi vaani boliye, man ka aapa khoy. Auran ko sheetal kare, aapahun sheetal hoy.", "ஆணவமற்ற இனிய சொற்களைப் பேசினால் கேட்பவர்களின் மனமும் குளிரும், நம் மனமும் அமைதி பெறும். (கபீர்)", "Speak kindly without ego; it soothes others and brings peace to your own heart too. — Kabir", "वाणी = சொல் = Speech | शीतल = குளிர்ச்சி/அமைதி = Soothing"),
                v(6, "Poetry", "काल करे सो आज कर, आज करे सो अब।", "Kaal kare so aaj kar, aaj kare so ab.", "நாளை செய்வதை இன்றே செய், இன்று செய்வதை இப்போதே செய்.", "Do today what you plan for tomorrow; do now what you plan for today.", "काल करे सो आज कर, आज करे सो अब। पल में परलय होएगी, बहुरि करेगा कब॥", "Kaal kare so aaj kar, aaj kare so ab. Pal mein parlay hoyegi, bahuri karega kab.", "நாளை செய்ய வேண்டியதை இன்றே செய்; இன்று செய்ய வேண்டியதை இப்போதே செய். காலம் காத்திருக்காது! (கபீர்)", "Never postpone good work: do tomorrow's task today, and today's task right now! — Kabir", "काल = நாளை = Tomorrow | आज = இன்று = Today | अब = இப்போது = Now"),
                v(6, "Poetry", "रहिमन धागा प्रेम का, मत तोड़ो चटकाय।", "Rahiman dhaaga prem ka, mat todo chatkaay.", "அன்பெனும் நூலை அவசரப்பட்டு அறுத்துவிடாதே.", "Do not snap the delicate thread of love in haste.", "रहिमन धागा प्रेम का, मत तोड़ो चटकाय। टूटे से फिर ना जुड़े, जुड़े गाँठ परि जाय॥", "Rahiman dhaaga prem ka, mat todo chatkaay. Toote se phir na jude, jude gaanth pari jaay.", "அன்பெனும் நூலை அறுக்காதே; அறுந்தால் மீண்டும் இணையாது, இணைந்தாலும் முடிச்சு விழுந்துவிடும். (ரஹீம்)", "Never break the thread of affection; once snapped, it never rejoins without leaving a knot. — Rahim", "धागा = நூல் = Thread | प्रेम = அன்பு = Love | गाँठ = முடிச்சு = Knot")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 6,
                chapterOrder = 3,
                category = "Formal & Professional Hindi",
                titleHindi = "औपचारिक और कार्यालयी हिंदी",
                titleTranslit = "Aupachaarik aur Kaaryaalayi Hindi",
                titleTamil = "அலுவலக & தொழில்முறை இந்தி",
                titleEnglish = "Formal & Professional Hindi",
                descriptionTamil = "அலுவலகக் கூட்டங்கள், நேர்காணல்கள், மின்னஞ்சல்கள் மற்றும் முறையான உரையாடல்களுக்கான உயர்தர இந்தி.",
                descriptionEnglish = "Communicate crisply in workplaces, interviews, presentations, and official correspondence.",
                grammarNoteTamil = "அலுவலக இந்தியில் மரியாதைச் சொற்கள் மிக முக்கியம்: 'महोदय/महोदया' (ஐயா/அம்மா), 'सहयोग' (ஒத்துழைப்பு), 'आभार' (நன்றி), 'निवेदन' (வேண்டுகோள்).",
                grammarNoteEnglish = "Professional Hindi uses polite Sanskritized vocabulary (तत्सम शब्द) such as धन्यवाद/आभार (gratitude), परियोजना (project), and चर्चा (discussion)."
            ),
            vocab = listOf(
                v(6, "Professional", "परियोजना", "Pariyojana", "திட்டம் (Project)", "Project", "हमारी टीम ने यह परियोजना समय पर पूरी की।", "Hamaari team ne yah pariyojana samay par poori ki.", "எங்கள் குழு இந்தத் திட்டத்தைக் குறித்த நேரத்தில் முடித்தது.", "Our team completed this project on time.", "परियोजना = திட்டம் = Project | पूरी की = முடித்தது = Completed"),
                v(6, "Professional", "बैठक / सभा", "Baithak / Sabha", "கூட்டம் (Meeting)", "Meeting", "आज दोपहर तीन बजे महत्वपूर्ण बैठक है।", "Aaj dopahar teen baje mahatvapoorna baithak hai.", "இன்று மதியம் மூன்று மணிக்கு முக்கியமான கூட்டம் உள்ளது.", "There is an important meeting at 3 PM today.", "महत्वपूर्ण = முக்கியமான = Important | बैठक = கூட்டம் = Meeting"),
                v(6, "Professional", "साक्षात्कार", "Saakshaatkaar", "நேர்காணல் (Interview)", "Interview", "साक्षात्कार में आत्मविश्वास से उत्तर दीजिए।", "Saakshaatkaar mein aatmavishvaas se uttar deejiye.", "நேர்காணலில் தன்னம்பிக்கையுடன் பதிலளியுங்கள்.", "Answer with confidence in the interview.", "साक्षात्कार = நேர்காணல் = Interview | आत्मविश्वास = தன்னம்பிக்கை = Self-confidence"),
                v(6, "Professional", "हार्दिक आभार", "Haardik Aabhaar", "மனமார்ந்த நன்றி", "Heartfelt gratitude", "आपके अमूल्य मार्गदर्शन के लिए हार्दिक आभार।", "Aapke amoolya maargdarshan ke liye haardik aabhaar.", "உங்கள் விலைமதிப்பற்ற வழிகாட்டுதலுக்கு மனமார்ந்த நன்றி.", "Heartfelt gratitude for your invaluable guidance.", "अमूल्य = விலைமதிப்பற்ற = Invaluable | मार्गदर्शन = வழிகாட்டுதல் = Guidance | आभार = நன்றி = Gratitude"),
                v(6, "Professional", "विविधता में एकता", "Vividhata mein Ekta", "வேற்றுமையில் ஒற்றுமை", "Unity in diversity", "विविधता में एकता भारत की सबसे बड़ी शक्ति है।", "Vividhata mein ekta Bhaarat ki sabse badi shakti hai.", "வேற்றுமையில் ஒற்றுமையே இந்தியாவின் மிகப்பெரிய பலம்.", "Unity in diversity is India's greatest strength.", "विविधता = வேற்றுமை = Diversity | एकता = ஒற்றுமை = Unity | शक्ति = பலம் = Strength")
            )
        )
    )

    fun buildQuizQuestions(lessonIdsByLevel: Map<Int, Long>): List<QuizQuestionEntity> {
        fun lid(level: Int) = lessonIdsByLevel[level] ?: 1L
        return listOf(
            // Level 1 quizzes
            QuizQuestionEntity(
                lessonId = lid(1), levelNumber = 1, questionType = "MCQ",
                promptHindi = "नमस्ते", promptTranslit = "Namaste",
                promptTamil = "'नमस्ते' என்பதன் சரியான பொருள் என்ன?",
                promptEnglish = "What does 'नमस्ते' mean?",
                optionsPipe = "வணக்கம் / Hello|நன்றி / Thank you|மன்னிக்கவும் / Sorry|இனிய இரவு / Good night",
                correctAnswer = "வணக்கம் / Hello",
                explanationTamil = "'नमस्ते' என்பது இந்தியாவின் மரியாதையான வணக்கம்.",
                explanationEnglish = "'Namaste' is the warm, polite Hindi greeting meaning Hello."
            ),
            QuizQuestionEntity(
                lessonId = lid(1), levelNumber = 1, questionType = "MCQ",
                promptHindi = "आ", promptTranslit = "Aa",
                promptTamil = "'आ' உயிரெழுத்தில் தொடங்கும் பழம் எது?",
                promptEnglish = "Which fruit starts with the long vowel 'आ'?",
                optionsPipe = "आम (Mango / மாம்பழம்)|अनार (Pomegranate / மாதுளை)|इमली (Tamarind / புளி)|ऊँट (Camel / ஒட்டகம்)",
                correctAnswer = "आम (Mango / மாம்பழம்)",
                explanationTamil = "आ से आम — 'आम' என்றால் மாம்பழம்.",
                explanationEnglish = "आ से आम! 'Aam' means Mango."
            ),
            QuizQuestionEntity(
                lessonId = lid(1), levelNumber = 1, questionType = "LISTEN_IDENTIFY",
                promptHindi = "धन्यवाद", promptTranslit = "Dhanyavaad",
                promptTamil = "ஒலியைக் கேட்டு சரியான பொருளைத் தேர்ந்தெடுக்கவும்:",
                promptEnglish = "Listen to the Hindi word and choose its meaning:",
                optionsPipe = "Thank you / நன்றி|Please / தயவுசெய்து|Good morning / காலை வணக்கம்|Sunday / ஞாயிறு",
                correctAnswer = "Thank you / நன்றி",
                explanationTamil = "'धन्यवाद' (Dhanyavaad) என்றால் நன்றி.",
                explanationEnglish = "'धन्यवाद' (Dhanyavaad) means Thank you."
            ),
            QuizQuestionEntity(
                lessonId = lid(1), levelNumber = 1, questionType = "FILL_BLANK",
                promptHindi = "सप्ताह में ___ दिन होते हैं।", promptTranslit = "Saptaah mein ___ din hote hain.",
                promptTamil = "வாரத்தில் ___ நாட்கள் உள்ளன.",
                promptEnglish = "There are ___ days in a week.",
                optionsPipe = "सात (7)|पाँच (5)|दस (10)|दो (2)",
                correctAnswer = "सात (7)",
                explanationTamil = "ஒரு வாரத்தில் सात (ஏழு) நாட்கள் உள்ளன.",
                explanationEnglish = "'सात' (saat) means seven."
            ),

            // Level 2 quizzes
            QuizQuestionEntity(
                lessonId = lid(2), levelNumber = 2, questionType = "MCQ",
                promptHindi = "मोर", promptTranslit = "Mor",
                promptTamil = "'मोर' என்பது எந்தப் பறவை?",
                promptEnglish = "Which bird is 'मोर'?",
                optionsPipe = "மயில் / Peacock|கிளி / Parrot|காகம் / Crow|குயில் / Cuckoo",
                correctAnswer = "மயில் / Peacock",
                explanationTamil = "'मोर' என்றால் மயில். இது இந்தியாவின் தேசியப் பறவை.",
                explanationEnglish = "'Mor' means Peacock, India's national bird."
            ),
            QuizQuestionEntity(
                lessonId = lid(2), levelNumber = 2, questionType = "TRANSLATION",
                promptHindi = "Please give me water.", promptTranslit = "Kripaya paani deejiye.",
                promptTamil = "'தயவுசெய்து தண்ணீர் கொடுங்கள்' என்பதை இந்தியில் எப்படிச் சொல்வீர்கள்?",
                promptEnglish = "How do you say 'Please give me water' in Hindi?",
                optionsPipe = "कृपया पानी दीजिए।|मुझे सेब पसंद है।|दरवाज़ा खोलिए।|मेरा घर बड़ा है।",
                correctAnswer = "कृपया पानी दीजिए।",
                explanationTamil = "कृपया (தயவுசெய்து) + पानी (தண்ணீர்) + दीजिए (கொடுங்கள்).",
                explanationEnglish = "कृपया (please) + पानी (water) + दीजिए (please give)."
            ),
            QuizQuestionEntity(
                lessonId = lid(2), levelNumber = 2, questionType = "LISTEN_IDENTIFY",
                promptHindi = "किताब", promptTranslit = "Kitaab",
                promptTamil = "கேட்ட இந்திச் சொல்லின் பொருள் என்ன?",
                promptEnglish = "What does the spoken Hindi word mean?",
                optionsPipe = "Book / புத்தகம்|Chair / நாற்காலி|Door / கதவு|Pen / பேனா",
                correctAnswer = "Book / புத்தகம்",
                explanationTamil = "'किताब' (Kitaab) என்றால் புத்தகம்.",
                explanationEnglish = "'किताब' (Kitaab) means Book."
            ),

            // Level 3 quizzes
            QuizQuestionEntity(
                lessonId = lid(3), levelNumber = 3, questionType = "SENTENCE_ARRANGE",
                promptHindi = "मैं स्कूल जाता हूँ।", promptTranslit = "Main school jaata hoon.",
                promptTamil = "சொற்களை வரிசைப்படுத்துக: 'நான் பள்ளிக்குச் செல்கிறேன்.'",
                promptEnglish = "Arrange the words to say: 'I go to school.'",
                optionsPipe = "मैं|स्कूल|जाता|हूँ।",
                correctAnswer = "मैं स्कूल जाता हूँ।",
                explanationTamil = "இந்தி வாக்கிய அமைப்பு: मैं (நான்) + स्कूल (பள்ளிக்கு) + जाता हूँ (செல்கிறேன்).",
                explanationEnglish = "Hindi uses Subject-Object-Verb order: मैं (I) स्कूल (school) जाता हूँ (go)."
            ),
            QuizQuestionEntity(
                lessonId = lid(3), levelNumber = 3, questionType = "SENTENCE_ARRANGE",
                promptHindi = "आपका नाम क्या है?", promptTranslit = "Aapka naam kya hai?",
                promptTamil = "சொற்களை வரிசைப்படுத்துக: 'உங்கள் பெயர் என்ன?'",
                promptEnglish = "Arrange the words to ask: 'What is your name?'",
                optionsPipe = "आपका|नाम|क्या|है?",
                correctAnswer = "आपका नाम क्या है?",
                explanationTamil = "आपका (உங்கள்) + नाम (பெயர்) + क्या (என்ன) + है (உள்ளது)?",
                explanationEnglish = "आपका (Your) नाम (name) क्या (what) है (is)?"
            ),
            QuizQuestionEntity(
                lessonId = lid(3), levelNumber = 3, questionType = "FILL_BLANK",
                promptHindi = "मेरी बहन हिंदी ___ है।", promptTranslit = "Meri bahan Hindi ___ hai.",
                promptTamil = "என் சகோதரி இந்தி ___ (படிக்கிறாள்).",
                promptEnglish = "My sister ___ Hindi (studies).",
                optionsPipe = "पढ़ती|पढ़ता|पढ़ते|पढ़ूँगा",
                correctAnswer = "पढ़ती",
                explanationTamil = "'बहन' (சகோதரி) பெண்பால் என்பதால் 'पढ़ती है' சரியான வினை.",
                explanationEnglish = "Since 'बहन' (sister) is feminine, the verb takes the feminine ending 'पढ़ती है'."
            ),
            QuizQuestionEntity(
                lessonId = lid(3), levelNumber = 3, questionType = "TRANSLATION",
                promptHindi = "I love learning Hindi.", promptTranslit = "Mujhe Hindi seekhna pasand hai.",
                promptTamil = "'எனக்கு இந்தி கற்றுக்கொள்வது பிடிக்கும்' — சரியான இந்தி வாக்கியம் எது?",
                promptEnglish = "Choose the natural Hindi translation for 'I like learning Hindi':",
                optionsPipe = "मुझे हिंदी सीखना पसंद है।|मैं हिंदी सीखना पसंद है।|मेरा हिंदी सीखना है।|हम हिंदी पसंद था।",
                correctAnswer = "मुझे हिंदी सीखना पसंद है।",
                explanationTamil = "'पसंद है' (பிடிக்கும்) உடன் எப்போதும் 'मुझे' (எனக்கு) வரும்.",
                explanationEnglish = "With 'पसंद है' (like), always use 'मुझे' (to me), matching Tamil 'எனக்குப் பிடிக்கும்'."
            ),

            // Level 4 quizzes
            QuizQuestionEntity(
                lessonId = lid(4), levelNumber = 4, questionType = "GRAMMAR",
                promptHindi = "किताब → ?", promptTranslit = "Kitaab → ?",
                promptTamil = "'किताब' (புத்தகம் - பெண்பால்) என்பதன் பன்மை எது?",
                promptEnglish = "What is the plural of 'किताब' (book, feminine)?",
                optionsPipe = "किताबें|किताबे|किताबियाँ|किताबों",
                correctAnswer = "किताबें",
                explanationTamil = "மெய் ஒலியில் முடியும் பெண்பால் சொல்லுடன் '-एँ' சேரும்: किताब → किताबें.",
                explanationEnglish = "Feminine nouns ending in a consonant add -एँ for plural: किताब → किताबें."
            ),
            QuizQuestionEntity(
                lessonId = lid(4), levelNumber = 4, questionType = "GRAMMAR",
                promptHindi = "मेज़ ___ एक किताब रखी है।", promptTranslit = "Mez ___ ek kitaab rakhi hai.",
                promptTamil = "மேசையின் ___ (மேல்) ஒரு புத்தகம் உள்ளது.",
                promptEnglish = "A book is kept ___ (on) the table.",
                optionsPipe = "पर|में|से|को",
                correctAnswer = "पर",
                explanationTamil = "'पर' என்றால் 'மேல்' (on). मेज़ पर = மேசையின் மேல்.",
                explanationEnglish = "'पर' means 'on': मेज़ पर = on the table."
            ),
            QuizQuestionEntity(
                lessonId = lid(4), levelNumber = 4, questionType = "GRAMMAR",
                promptHindi = "यह ___ कमरा है।", promptTranslit = "Yah ___ kamra hai.",
                promptTamil = "'कमरा' (அறை - ஆண்பால்) என்பதற்குப் பொருந்தும் பெயரடை எது?",
                promptEnglish = "Pick the matching adjective for 'कमरा' (room, masculine):",
                optionsPipe = "बड़ा|बड़ी|बड़ियाँ|बड़ों",
                correctAnswer = "बड़ा",
                explanationTamil = "'कमरा' ஆண்பால் ஒருமை என்பதால் 'बड़ा' (பெரிய) சரியானது.",
                explanationEnglish = "'कमरा' is masculine singular, so the adjective takes the -आ ending: बड़ा."
            ),

            // Level 5 quizzes
            QuizQuestionEntity(
                lessonId = lid(5), levelNumber = 5, questionType = "MCQ",
                promptHindi = "आँखों का तारा", promptTranslit = "Aankhon ka taara",
                promptTamil = "'आँखों का तारा' என்ற மரபுத்தொடரின் பொருள் என்ன?",
                promptEnglish = "What does the idiom 'आँखों का तारा' mean?",
                optionsPipe = "மிகவும் அன்பானவர் / Very dear|தப்பி ஓடுதல் / Run away|கோபப்படுதல் / Get angry|தூங்குதல் / Sleep",
                correctAnswer = "மிகவும் அன்பானவர் / Very dear",
                explanationTamil = "'आँखों का तारा' என்றால் கண்மணி போல் மிகவும் அன்பானவர்.",
                explanationEnglish = "'Aankhon ka taara' means someone dearly loved (the apple of one's eye)."
            ),
            QuizQuestionEntity(
                lessonId = lid(5), levelNumber = 5, questionType = "FILL_BLANK",
                promptHindi = "बूँद-बूँद से ___ भरता है।", promptTranslit = "Boond-boond se ___ bharta hai.",
                promptTamil = "பழமொழியை நிறைவு செய்க (சிறு துளி பெரு வெள்ளம்):",
                promptEnglish = "Complete the proverb (Small drops fill the ___):",
                optionsPipe = "घड़ा|कमरा|सूरज|बगीचा",
                correctAnswer = "घड़ा",
                explanationTamil = "'बूँद-बूँद से घड़ा भरता है' — ஒவ்வொரு துளியும் சேர்ந்து குடம் நிரம்பும்!",
                explanationEnglish = "'घड़ा' (earthen pot): drop by drop fills the pot."
            ),
            QuizQuestionEntity(
                lessonId = lid(5), levelNumber = 5, questionType = "READING_COMP",
                promptHindi = "पेड़ हमारे सच्चे मित्र हैं। वे हमें स्वच्छ हवा, छाया और मीठे फल देते हैं। हमें अधिक से अधिक पेड़ लगाने चाहिए।",
                promptTranslit = "Ped hamaare sachche mitra hain. Ve humein swachh hawa, chhaaya aur meethe phal dete hain.",
                promptTamil = "பத்தியைப் படித்து விடையளிக்கவும்: மரங்கள் நமக்கு என்ன தருகின்றன?",
                promptEnglish = "Reading Comprehension: What do trees give us according to the passage?",
                optionsPipe = "Clean air, shade & sweet fruits / தூய காற்று, நிழல் & பழங்கள்|Books & pens / புத்தகங்கள் & பேனாக்கள்|Cars & trains / கார்கள் & ரயில்கள்|Shoes & bags / காலணிகள் & பைகள்",
                correctAnswer = "Clean air, shade & sweet fruits / தூய காற்று, நிழல் & பழங்கள்",
                explanationTamil = "பத்தியில் 'स्वच्छ हवा, छाया और मीठे फल' (தூய காற்று, நிழல் மற்றும் இனிப்புப் பழங்கள்) எனக் கூறப்பட்டுள்ளது.",
                explanationEnglish = "The passage explicitly states trees give us 'स्वच्छ हवा, छाया और मीठे फल'."
            ),

            // Level 6 quizzes
            QuizQuestionEntity(
                lessonId = lid(6), levelNumber = 6, questionType = "GRAMMAR",
                promptHindi = "सूर्य + उदय = ?", promptTranslit = "Soorya + Uday = ?",
                promptTamil = "'सूर्य + उदय' சந்தி இணைந்தால் என்ன சொல் கிடைக்கும்?",
                promptEnglish = "What compound word is formed by Sandhi of 'सूर्य + उदय'?",
                optionsPipe = "सूर्योदय|सूर्यादय|सूर्युदय|सूर्यदय",
                correctAnswer = "सूर्योदय",
                explanationTamil = "अ + उ = ओ (குண சந்தி): सूर्य + उदय = सूर्योदय (சூரியோதயம்).",
                explanationEnglish = "By Guna Sandhi (a + u → o), सूर्य + उदय becomes सूर्योदय (sunrise)."
            ),
            QuizQuestionEntity(
                lessonId = lid(6), levelNumber = 6, questionType = "READING_COMP",
                promptHindi = "काल करे सो आज कर, आज करे सो अब। पल में परलय होएगी, बहुरि करेगा कब॥",
                promptTranslit = "Kaal kare so aaj kar, aaj kare so ab.",
                promptTamil = "கபீரின் இந்த ஈரடிச் செய்யுள் நமக்கு என்ன அறிவுரை கூறுகிறது?",
                promptEnglish = "What is the main message of Kabir's famous couplet?",
                optionsPipe = "Do not delay; act now / தாமதிக்காமல் இப்போதே செயல்படு|Sleep all day / நாள் முழுவதும் தூங்கு|Never travel / பயணம் செய்யாதே|Speak loudly / சத்தமாகப் பேசு",
                correctAnswer = "Do not delay; act now / தாமதிக்காமல் இப்போதே செயல்படு",
                explanationTamil = "நாளை செய்ய வேண்டிய நற்செயலை இன்றே, இப்போதே செய்ய வேண்டும் என்பதே கபீரின் அறிவுரை.",
                explanationEnglish = "Kabir advises never procrastinating—do tomorrow's work today, and today's work right now."
            ),
            QuizQuestionEntity(
                lessonId = lid(6), levelNumber = 6, questionType = "SENTENCE_ARRANGE",
                promptHindi = "हम हिंदी सीख रहे हैं।", promptTranslit = "Hum Hindi seekh rahe hain.",
                promptTamil = "சொற்களை வரிசைப்படுத்துக: 'நாம் இந்தி கற்றுக்கொண்டிருக்கிறோம்.'",
                promptEnglish = "Arrange the words: 'We are learning Hindi.'",
                optionsPipe = "हम|हिंदी|सीख|रहे हैं।",
                correctAnswer = "हम हिंदी सीख रहे हैं।",
                explanationTamil = "हम (நாம்) + हिंदी (இந்தி) + सीख रहे हैं (கற்றுக்கொண்டிருக்கிறோம்).",
                explanationEnglish = "हम (We) हिंदी (Hindi) सीख रहे हैं (are learning)."
            )
        )
    }

    fun buildInitialAchievements(): List<AchievementEntity> = listOf(
        AchievementEntity(
            id = "first_word",
            titleEnglish = "First Hindi Word",
            titleTamil = "முதல் இந்திச் சொல்",
            descriptionEnglish = "Learn your very first Hindi word",
            descriptionTamil = "உங்கள் முதல் இந்திச் சொல்லைக் கற்றுக்கொள்ளுங்கள்",
            iconKey = "star",
            targetCount = 1
        ),
        AchievementEntity(
            id = "alphabet_master",
            titleEnglish = "Alphabet Master",
            titleTamil = "எழுத்து வித்தகர்",
            descriptionEnglish = "Complete Level 1 alphabet & basics lessons",
            descriptionTamil = "நிலை 1 எழுத்துப் பாடங்களை நிறைவு செய்யுங்கள்",
            iconKey = "school",
            targetCount = 3
        ),
        AchievementEntity(
            id = "words_25",
            titleEnglish = "Word Collector",
            titleTamil = "25 சொற்கள் சாதனை",
            descriptionEnglish = "Mark 25 Hindi words as learned",
            descriptionTamil = "25 இந்திச் சொற்களைக் கற்று முடித்திடுங்கள்",
            iconKey = "auto_stories",
            targetCount = 25
        ),
        AchievementEntity(
            id = "words_100",
            titleEnglish = "100 Words Learned",
            titleTamil = "100 சொற்கள் சாதனையாளர்",
            descriptionEnglish = "Master 100 Hindi vocabulary items",
            descriptionTamil = "100 இந்திச் சொற்களில் தேர்ச்சி பெறுங்கள்",
            iconKey = "emoji_events",
            targetCount = 100
        ),
        AchievementEntity(
            id = "grammar_explorer",
            titleEnglish = "Grammar Explorer",
            titleTamil = "இலக்கண ஆராய்வாளர்",
            descriptionEnglish = "Answer 10 quiz questions accurately",
            descriptionTamil = "10 வினாக்களுக்குச் சரியாக விடையளியுங்கள்",
            iconKey = "psychology",
            targetCount = 10
        ),
        AchievementEntity(
            id = "conversation_starter",
            titleEnglish = "Conversation Starter",
            titleTamil = "உரையாடல் தொடக்கர்",
            descriptionEnglish = "Practice 3 real-world Hindi conversations",
            descriptionTamil = "3 நிஜ வாழ்க்கை இந்தி உரையாடல்களைப் பயிற்சி செய்யுங்கள்",
            iconKey = "forum",
            targetCount = 3
        ),
        AchievementEntity(
            id = "story_reader",
            titleEnglish = "Story Reader",
            titleTamil = "கதை வாசகர்",
            descriptionEnglish = "Read 2 Hindi stories or poems",
            descriptionTamil = "2 இந்திக் கதைகள் அல்லது கவிதைகளைப் படியுங்கள்",
            iconKey = "menu_book",
            targetCount = 2
        ),
        AchievementEntity(
            id = "hindi_champion",
            titleEnglish = "Hindi Champion",
            titleTamil = "இந்தி வெற்றியாளர்",
            descriptionEnglish = "Complete 10 lessons across levels",
            descriptionTamil = "பல்வேறு நிலைகளில் 10 பாடங்களை நிறைவு செய்யுங்கள்",
            iconKey = "workspace_premium",
            targetCount = 10
        )
    )
}
