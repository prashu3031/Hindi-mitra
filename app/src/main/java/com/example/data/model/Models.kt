package com.example.data.model

enum class ExplanationLanguage(val displayEnglish: String, val displayTamil: String) {
    TAMIL("Tamil", "தமிழ்"),
    ENGLISH("English", "ஆங்கிலம்"),
    BOTH("Tamil + English", "தமிழ் + English")
}

enum class AppThemeMode(val label: String, val subtitle: String) {
    GOOGLE_MATERIAL("Google Material UI", "Clean Material 3 tonal surfaces"),
    LIQUID_GLASS("Liquid Glass", "Frosted translucent glass & soft aura"),
    SUNNY_KIDS("Sunny Kids", "Warm uniform cream & playful cards"),
    OCEAN_BREEZE("Ocean Breeze", "Calm sky blue & aqua study mode"),
    FOREST_MINT("Forest Mint", "Fresh emerald & sage easy-read"),
    MIDNIGHT_DARK("Midnight Dark", "Sleek dark slate for night study")
}

enum class AccentPalette(val label: String) {
    GOOGLE_BLUE("Google Blue"),
    SAFFRON("Marigold Saffron"),
    PEACOCK_TEAL("Peacock Teal"),
    LOTUS_ROSE("Lotus Rose"),
    ROYAL_INDIGO("Royal Indigo")
}

enum class FontSizeScale(val label: String, val multiplier: Float) {
    SMALL("Small", 0.90f),
    NORMAL("Normal", 1.0f),
    LARGE("Large", 1.15f),
    EXTRA_LARGE("Extra Large", 1.30f)
}

enum class PracticeMode(
    val titleEnglish: String,
    val titleTamil: String,
    val subtitleEnglish: String,
    val subtitleTamil: String
) {
    FLASHCARDS(
        "Vocabulary Flashcards",
        "சொல் அட்டைகள்",
        "Flip cards, listen & master words",
        "அட்டைகளைத் திருப்பிச் சொற்களைக் கற்கவும்"
    ),
    MULTIPLE_CHOICE(
        "Multiple-Choice Quiz",
        "பல்தேர்வு வினாடி வினா",
        "Test meanings & Hindi recall",
        "சரியான பொருளைத் தேர்ந்தெடுக்கவும்"
    ),
    MATCH_HINDI_TAMIL(
        "Hindi → Tamil Match",
        "இந்தி → தமிழ் பொருத்துக",
        "Match Hindi words with Tamil meanings",
        "இந்தி சொற்களைத் தமிழ் பொருளுடன் பொருத்துக"
    ),
    MATCH_HINDI_ENGLISH(
        "Hindi → English Match",
        "இந்தி → ஆங்கிலம் பொருத்துக",
        "Match Hindi words with English meanings",
        "இந்தி சொற்களை ஆங்கிலப் பொருளுடன் பொருத்துக"
    ),
    FILL_BLANKS(
        "Fill in the Blanks",
        "கோடிட்ட இடங்களை நிரப்புக",
        "Complete natural Hindi sentences",
        "இந்தி வாக்கியங்களை நிறைவு செய்க"
    ),
    SENTENCE_ARRANGE(
        "Sentence Builder",
        "வாக்கியம் உருவாக்குக",
        "Tap words in order to build Hindi",
        "சொற்களை வரிசைப்படுத்தி வாக்கியம் அமைக்கவும்"
    ),
    LISTEN_IDENTIFY(
        "Listen & Identify",
        "கேட்டு அடையாளம் காண்க",
        "Hear Hindi audio & pick the right word",
        "ஒலியைக் கேட்டு சரியான சொல்லைத் தேர்க"
    ),
    TRANSLATION(
        "Translation Challenge",
        "மொழிபெயர்ப்பு சவால்",
        "Translate Tamil & English into Hindi",
        "தமிழ் மற்றும் ஆங்கிலத்தை இந்தியில் மொழிபெயர்க்கவும்"
    ),
    GRAMMAR(
        "Grammar Exercises",
        "இலக்கணப் பயிற்சி",
        "Gender, tense, plurals & postpositions",
        "பால், காலம், ஒருமை-பன்மை பயிற்சிகள்"
    ),
    READING_COMP(
        "Reading Comprehension",
        "படித்துப் புரிந்துகொள்ளல்",
        "Read short Hindi passages & answer",
        "பத்தியைப் படித்து வினாக்களுக்கு விடையளிக்கவும்"
    ),
    LISTEN_REPEAT(
        "Listen & Repeat Studio",
        "கேட்டுத் திரும்பச் சொல்லவும்",
        "Hear Hindi, record your voice & compare",
        "உச்சரிப்பைக் கேட்டுப் பதிவு செய்து ஒப்பிடவும்"
    ),
    DAILY_CHALLENGE(
        "Daily Challenge",
        "தினசரி சவால்",
        "Mixed daily quest to boost your streak",
        "உங்கள் தொடர்ச்சியை உயர்த்தும் தினசரி சவால்"
    )
}

data class LevelMetadata(
    val levelNumber: Int,
    val titleHindi: String,
    val titleEnglish: String,
    val titleTamil: String,
    val subtitleEnglish: String,
    val subtitleTamil: String,
    val badgeHindi: String
)

object CurriculumLevels {
    val all: List<LevelMetadata> = listOf(
        LevelMetadata(
            levelNumber = 1,
            titleHindi = "स्तर १ • प्रारंभिक",
            titleEnglish = "Level 1: Absolute Beginner",
            titleTamil = "நிலை 1: அடிப்படைத் தொடக்கம்",
            subtitleEnglish = "Vowels, consonants, matras, numbers, days & greetings",
            subtitleTamil = "உயிர், மெய் எழுத்துகள், மாத்திரைகள், எண்கள் & வாழ்த்துகள்",
            badgeHindi = "अ"
        ),
        LevelMetadata(
            levelNumber = 2,
            titleHindi = "स्तर २ • आरंभिक",
            titleEnglish = "Level 2: Beginner",
            titleTamil = "நிலை 2: தொடக்க நிலை",
            subtitleEnglish = "Fruits, animals, colors, family, body, food & everyday objects",
            subtitleTamil = "பழங்கள், விலங்குகள், நிறங்கள், குடும்பம், உணவு & பொருட்கள்",
            badgeHindi = "क"
        ),
        LevelMetadata(
            levelNumber = 3,
            titleHindi = "स्तर ३ • प्राथमिक",
            titleEnglish = "Level 3: Elementary",
            titleTamil = "நிலை 3: ஆரம்ப உரையாடல்",
            subtitleEnglish = "Self-introduction, questions, verbs, pronouns & tenses",
            subtitleTamil = "சுய அறிமுகம், கேள்விகள், வினைச்சொற்கள் & காலங்கள்",
            badgeHindi = "नम"
        ),
        LevelMetadata(
            levelNumber = 4,
            titleHindi = "स्तर ४ • मध्यम",
            titleEnglish = "Level 4: Intermediate",
            titleTamil = "நிலை 4: இடைநிலை இலக்கணம்",
            subtitleEnglish = "Gender, plurals, adjectives, postpositions & paragraphs",
            subtitleTamil = "பால், வச்சனம், பெயரடை, வேற்றுமை உருபுகள் & பத்தி அமைப்பு",
            badgeHindi = "व्या"
        ),
        LevelMetadata(
            levelNumber = 5,
            titleHindi = "स्तर ५ • उच्च मध्यम",
            titleEnglish = "Level 5: Upper Intermediate",
            titleTamil = "நிலை 5: மேல் இடைநிலை",
            subtitleEnglish = "Complex sentences, idioms, proverbs, letters & essays",
            subtitleTamil = "கூட்டு வாக்கியங்கள், மரபுத்தொடர்கள், பழமொழிகள் & கடிதங்கள்",
            badgeHindi = "मु"
        ),
        LevelMetadata(
            levelNumber = 6,
            titleHindi = "स्तर ६ • उन्नत",
            titleEnglish = "Level 6: Advanced",
            titleTamil = "நிலை 6: மேம்பட்ட நிலை",
            subtitleEnglish = "Literature, poetry, prose, formal & professional Hindi",
            subtitleTamil = "இலக்கியம், கவிதை, உரைநடை & அலுவலக இந்தி",
            badgeHindi = "सा"
        )
    )

    fun get(levelNumber: Int): LevelMetadata =
        all.firstOrNull { it.levelNumber == levelNumber } ?: all.first()
}

data class DialogueLine(
    val speaker: String,
    val isFirstSpeaker: Boolean,
    val hindi: String,
    val transliteration: String,
    val tamil: String,
    val english: String
)

data class StorySentence(
    val hindi: String,
    val transliteration: String,
    val tamil: String,
    val english: String
)

data class WordGloss(
    val hindi: String,
    val transliteration: String,
    val tamil: String,
    val english: String
)

data class UserPreferences(
    val onboardingCompleted: Boolean = false,
    val explanationLanguage: ExplanationLanguage = ExplanationLanguage.ENGLISH,
    val themeMode: AppThemeMode = AppThemeMode.GOOGLE_MATERIAL,
    val accentPalette: AccentPalette = AccentPalette.ROYAL_INDIGO,
    val fontSizeScale: FontSizeScale = FontSizeScale.NORMAL,
    val speechRate: Float = 1.0f,
    val selectedVoiceName: String = "",
    val dailyReminderEnabled: Boolean = false,
    val dailyReminderHour: Int = 19,
    val dailyReminderMinute: Int = 0,
    val highContrastMode: Boolean = false,
    val showTransliteration: Boolean = true
)
