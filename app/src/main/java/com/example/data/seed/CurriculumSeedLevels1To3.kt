package com.example.data.seed

import com.example.data.db.LessonEntity
import com.example.data.db.VocabItemEntity

data class SeedLessonBundle(
    val lesson: LessonEntity,
    val vocab: List<VocabItemEntity>
)

object CurriculumSeedLevels1To3 {

    fun buildBundles(): List<SeedLessonBundle> = listOf(
        // ==================== LEVEL 1: ABSOLUTE BEGINNER ====================
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 1,
                chapterOrder = 1,
                category = "Alphabet",
                titleHindi = "हिंदी स्वर (अ से अः)",
                titleTranslit = "Hindi Swar (A se Ah)",
                titleTamil = "இந்தி உயிரெழுத்துகள் (स्वर)",
                titleEnglish = "Hindi Vowels (Swar)",
                descriptionTamil = "இந்தியின் அடிப்படை உயிரெழுத்துகளையும் அவற்றின் சரியான உச்சரிப்பையும் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Learn all Hindi vowels, their clear pronunciation, and an easy first word for each sound.",
                grammarNoteTamil = "இந்தியில் 11 முக்கிய உயிரெழுத்துகளும் (अ–औ) 2 துணை ஒலிகளும் (अं, अः) உள்ளன. தமிழ் உயிரெழுத்துகளைப் போலவே இவை குறில் (अ, इ, उ) மற்றும் நெடில் (आ, ई, ऊ) எனப் பிரியும்.",
                grammarNoteEnglish = "Hindi has 11 core vowels (अ–औ) plus nasal अं (anusvara) and breathy अः (visarga). Just like Tamil, Hindi distinguishes short vowels (अ, इ, उ) and long vowels (आ, ई, ऊ)."
            ),
            vocab = listOf(
                v(1, "Alphabet", "अ", "a (as in America)", "அ", "Short vowel 'a'", "अ से अनार।", "A se anaar.", "அ — மாதுளை (அனார்).", "A is for Pomegranate (Anaar).", "अ = அ = A | से = இருந்து = For | अनार = மாதுளை = Pomegranate"),
                v(1, "Alphabet", "आ", "aa (as in father)", "ஆ", "Long vowel 'aa'", "आ से आम मीठा है।", "Aa se aam meetha hai.", "ஆ — மாம்பழம் இனிப்பாக உள்ளது.", "Aa is for Mango — the mango is sweet.", "आ = ஆ = Aa | आम = மாம்பழம் = Mango | मीठा = இனிப்பு = Sweet | है = உள்ளது = Is"),
                v(1, "Alphabet", "इ", "i (as in sit)", "இ", "Short vowel 'i'", "इ से इमली खट्टी है।", "I se imli khatti hai.", "இ — புளி புளிப்பாக இருக்கும்.", "I is for Tamarind — tamarind is sour.", "इमली = புளி = Tamarind | खट्टी = புளிப்பு = Sour | है = உள்ளது = Is"),
                v(1, "Alphabet", "ई", "ee (as in tree)", "ஈ", "Long vowel 'ee'", "ई से ईख लंबी है।", "Ee se eekh lambi hai.", "ஈ — கரும்பு நீளமானது.", "Ee is for Sugarcane — sugarcane is tall.", "ईख = கரும்பு = Sugarcane | लंबी = நீளமான = Tall/Long | है = உள்ளது = Is"),
                v(1, "Alphabet", "उ", "u (as in put)", "உ", "Short vowel 'u'", "उ से उल्लू रात में जागता है।", "U se ullu raat mein jaagta hai.", "உ — ஆந்தை இரவில் விழித்திருக்கும்.", "U is for Owl — the owl stays awake at night.", "उल्लू = ஆந்தை = Owl | रात में = இரவில் = At night | जागता है = விழித்திருக்கும் = Stays awake"),
                v(1, "Alphabet", "ऊ", "oo (as in moon)", "ஊ", "Long vowel 'oo'", "ऊ से ऊन गरम होती है।", "Oo se oon garam hoti hai.", "ஊ — கம்பளி கதகதப்பாக இருக்கும்.", "Oo is for Wool — wool is warm.", "ऊन = கம்பளி = Wool | गरम = சூடான/கதகதப்பான = Warm"),
                v(1, "Alphabet", "ऋ", "ri (as in Krishna)", "ரு / ரி", "Vocalic 'ri'", "ऋ से ऋषि ध्यान करते हैं।", "Ri se rishi dhyaan karte hain.", "ரிஷி தியானம் செய்கிறார்.", "Ri is for Sage — the sage meditates.", "ऋषि = முனிவர் = Sage | ध्यान = தியானம் = Meditation | करते हैं = செய்கிறார் = Does"),
                v(1, "Alphabet", "ए", "e (as in café)", "ஏ", "Vowel 'e'", "ए से एक तारा चमकता है।", "E se ek taara chamakta hai.", "ஒரு நட்சத்திரம் மின்னுகிறது.", "E is for One — one star shines.", "एक = ஒன்று = One | तारा = நட்சத்திரம் = Star | चमकता है = மின்னுகிறது = Shines"),
                v(1, "Alphabet", "ऐ", "ai (as in apple/air)", "ஐ", "Vowel 'ai'", "ऐ से ऐनक साफ है।", "Ai se ainak saaf hai.", "மூக்குக்கண்ணாடி சுத்தமாக உள்ளது.", "Ai is for Spectacles — the glasses are clean.", "ऐनक = மூக்குக்கண்ணாடி = Spectacles | साफ = சுத்தம் = Clean"),
                v(1, "Alphabet", "ओ", "o (as in go)", "ஓ", "Vowel 'o'", "ओ से ओस की बूँद सुंदर है।", "O se os ki boond sundar hai.", "பனித்துளி அழகாக உள்ளது.", "O is for Dew — the dewdrop is beautiful.", "ओस = பனி = Dew | की = உடைய = Of | बूँद = துளி = Drop | सुंदर = அழகு = Beautiful"),
                v(1, "Alphabet", "औ", "au (as in ought)", "ஔ", "Vowel 'au'", "औ से औरत मुस्कुराती है।", "Au se aurat muskuraati hai.", "பெண்மணி புன்னகைக்கிறார்.", "Au is for Woman — the woman smiles.", "औरत = பெண்மணி = Woman | मुस्कुराती है = புன்னகைக்கிறார் = Smiles"),
                v(1, "Alphabet", "अं", "am / an (nasal)", "அம் / அன்", "Anusvara (nasal sound)", "अं से अंगूर हरे हैं।", "Am se angoor hare hain.", "திராட்சை பச்சையாக உள்ளது.", "Am is for Grapes — the grapes are green.", "अंगूर = திராட்சை = Grapes | हरे = பச்சை = Green | हैं = உள்ளன = Are"),
                v(1, "Alphabet", "अः", "aha (soft breath)", "அஹ", "Visarga (breathy ending)", "प्रातः सूर्य उगता है।", "Praatah soorya ugta hai.", "அதிகாலையில் சூரியன் உதிக்கிறது.", "In the morning, the sun rises.", "प्रातः = அதிகாலை = Morning | सूर्य = சூரியன் = Sun | उगता है = உதிக்கிறது = Rises")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 1,
                chapterOrder = 2,
                category = "Alphabet",
                titleHindi = "हिंदी व्यंजन (क से ह)",
                titleTranslit = "Hindi Vyanjan (Ka se Ha)",
                titleTamil = "இந்தி மெய்யெழுத்துகள் (व्यंजन)",
                titleEnglish = "Hindi Consonants (Vyanjan)",
                descriptionTamil = "இந்தி மெய்யெழுத்துகளின் வர்க்கங்களையும், வல்லின-மெல்லின ஒலி வேறுபாடுகளையும் எளிதில் புரிந்துகொள்ளுங்கள்.",
                descriptionEnglish = "Master the Devanagari consonant groups with clear breath (aspirated vs unaspirated) contrasts.",
                grammarNoteTamil = "தமிழில் ஒரே 'க' எழுத்து போல் இல்லாமல், இந்தியில் चार ஒலிகள் உள்ளன: क (க), ख (க்ஹ - மூச்சுடன்), ग (க - மென்மையான g), घ (க்ஹ - அழுத்தமான gh). ஒலிப்பு பொத்தானை அழுத்தி வேறுபாட்டைக் கேளுங்கள்!",
                grammarNoteEnglish = "Unlike Tamil where one letter covers multiple sounds, Hindi writes each sound distinctly: unaspirated vs aspirated (with a puff of air), e.g., क (ka) vs ख (kha), ग (ga) vs घ (gha)."
            ),
            vocab = listOf(
                v(1, "Alphabet", "क", "ka", "க (க்+அ)", "Velar consonant 'ka'", "क से कमल खिलता है।", "Ka se kamal khilta hai.", "தாமரை மலர்கிறது.", "Ka is for Lotus — the lotus blooms.", "कमल = தாமரை = Lotus | खिलता है = மலர்கிறது = Blooms"),
                v(1, "Alphabet", "ख", "kha (with breath)", "க (மூச்சுடன் - kha)", "Aspirated 'kha'", "ख से खरगोश तेज़ दौड़ता है।", "Kha se khargosh tez daudta hai.", "முயல் வேகமாக ஓடுகிறது.", "Kha is for Rabbit — the rabbit runs fast.", "खरगोश = முயல் = Rabbit | तेज़ = வேகமாக = Fast | दौड़ता है = ஓடுகிறது = Runs"),
                v(1, "Alphabet", "ग", "ga", "க (ga)", "Voiced 'ga'", "ग से गमला हरा है।", "Ga se gamla hara hai.", "பூந்தொட்டி பச்சையாக உள்ளது.", "Ga is for Flowerpot — the flowerpot is green.", "गमला = பூந்தொட்டி = Flowerpot | हरा = பச்சை = Green"),
                v(1, "Alphabet", "घ", "gha (deep breath)", "க (அழுத்தமான gha)", "Voiced aspirated 'gha'", "घ से घर सुंदर है।", "Gha se ghar sundar hai.", "வீடு அழகாக உள்ளது.", "Gha is for House — the house is beautiful.", "घर = வீடு = House | सुंदर = அழகான = Beautiful"),
                v(1, "Alphabet", "च", "cha", "ச (cha)", "Palatal 'cha'", "च से चम्मच मेज़ पर है।", "Cha se chammach mez par hai.", "கரண்டி மேசையின் மேல் உள்ளது.", "Cha is for Spoon — the spoon is on the table.", "चम्मच = கரண்டி = Spoon | मेज़ पर = மேசையின் மேல் = On the table"),
                v(1, "Alphabet", "ज", "ja", "ஜ", "Voiced 'ja'", "ज से जल जीवन है।", "Ja se jal jeevan hai.", "நீர் உயிர் ஆதாரம்.", "Ja is for Water — water is life.", "जल = நீர் = Water | जीवन = வாழ்க்கை/உயிர் = Life"),
                v(1, "Alphabet", "ट", "ta (retroflex)", "ட", "Retroflex 'ta'", "ट से टमाटर लाल है।", "Ta se tamaatar laal hai.", "தக்காளி சிவப்பாக உள்ளது.", "Ta is for Tomato — the tomato is red.", "टमाटर = தக்காளி = Tomato | लाल = சிவப்பு = Red"),
                v(1, "Alphabet", "त", "ta (soft dental)", "த", "Dental 'ta'", "त से तारा चमकता है।", "Ta se taara chamakta hai.", "நட்சத்திரம் பிரகாசிக்கிறது.", "Ta is for Star — the star shines.", "तारा = நட்சத்திரம் = Star"),
                v(1, "Alphabet", "न", "na", "ந / ன", "Dental 'na'", "न से नल से पानी आता है।", "Na se nal se paani aata hai.", "குழாயிலிருந்து தண்ணீர் வருகிறது.", "Na is for Tap — water comes from the tap.", "नल = குழாய் = Tap | से = இருந்து = From | पानी = தண்ணீர் = Water"),
                v(1, "Alphabet", "प", "pa", "ப (pa)", "Labial 'pa'", "प से पतंग उड़ती है।", "Pa se patang udti hai.", "பட்டம் பறக்கிறது.", "Pa is for Kite — the kite flies.", "पतंग = பட்டம் = Kite | उड़ती है = பறக்கிறது = Flies"),
                v(1, "Alphabet", "फ", "pha / fa", "ப (மூச்சுடன் pha)", "Aspirated 'pha'", "फ से फल ताज़ा है।", "Pha se phal taaza hai.", "பழம் புதிதாக உள்ளது.", "Pha is for Fruit — the fruit is fresh.", "फल = பழம் = Fruit | ताज़ा = புதிய = Fresh"),
                v(1, "Alphabet", "म", "ma", "ம", "Labial 'ma'", "म से मछली तैरती है।", "Ma se machhli tairti hai.", "மீன் நீந்துகிறது.", "Ma is for Fish — the fish swims.", "मछली = மீன் = Fish | तैरती है = நீந்துகிறது = Swims"),
                v(1, "Alphabet", "र", "ra", "ர", "Liquid 'ra'", "र से रथ चलता है।", "Ra se rath chalta hai.", "தேர் ஓடுகிறது.", "Ra is for Chariot — the chariot moves.", "रथ = தேர் = Chariot | चलता है = ஓடுகிறது = Moves"),
                v(1, "Alphabet", "ल", "la", "ல", "Liquid 'la'", "ल से लड़का पढ़ता है।", "La se ladka padhta hai.", "சிறுவன் படிக்கிறான்.", "La is for Boy — the boy studies.", "लड़का = சிறுவன் = Boy | पढ़ता है = படிக்கிறான் = Studies"),
                v(1, "Alphabet", "स", "sa", "ஸ / ச", "Sibilant 'sa'", "स से सूरज चमकता है।", "Sa se sooraj chamakta hai.", "சூரியன் பிரகாசிக்கிறது.", "Sa is for Sun — the sun shines.", "सूरज = சூரியன் = Sun"),
                v(1, "Alphabet", "ह", "ha", "ஹ", "Glottal 'ha'", "ह से हाथी बड़ा है।", "Ha se haathi bada hai.", "யானை பெரியது.", "Ha is for Elephant — the elephant is big.", "हाथी = யானை = Elephant | बड़ा = பெரிய = Big")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 1,
                chapterOrder = 3,
                category = "Matras",
                titleHindi = "मात्राएँ (क से कौ)",
                titleTranslit = "Maatraayein (Ka se Kau)",
                titleTamil = "உயிர்மெய் மாத்திரைகள் (मात्राएँ)",
                titleEnglish = "Vowel Signs / Matras",
                descriptionTamil = "தமிழில் க, கா, கி, கீ போல இந்தியில் மெய்யெழுத்துடன் உயிர்க் குறியீடுகள் (மாத்திரைகள்) இணையும் விதம்.",
                descriptionEnglish = "Discover how vowel marks (matras) attach to consonants to build every Hindi syllable.",
                grammarNoteTamil = "தமிழின் கா, கி, கீ, கு, கூ, கெ, கை, கொ, கௌ வரிசையைப் போலவே இந்தியில் 'बारहखड़ी' (பாரஹ்கடி) உள்ளது. குறிப்பு: 'ि' (குறில் இ) எப்போதும் எழுத்திற்கு முன்பு இடதுபுறம் எழுதப்படும்!",
                grammarNoteEnglish = "Matras attach around a consonant to change its vowel sound. Key tip: short 'i' (ि) stands on the LEFT of the consonant (कि = ki), while long 'ee' (ी) stands on the RIGHT (की = kee)."
            ),
            vocab = listOf(
                v(1, "Matras", "का (क + ा)", "kaa", "கா", "Aa-matra (ा)", "काला कौआ गाता है।", "Kaala kauaa gaata hai.", "கருப்பு காகம் கரைகிறது.", "The black crow caws.", "काला = கருப்பு = Black | कौआ = காகம் = Crow"),
                v(1, "Matras", "कि (क + ि)", "ki (short)", "கி", "Short I-matra (ि)", "मेरी किताब अच्छी है।", "Meri kitaab achhi hai.", "என் புத்தகம் நன்றாக உள்ளது.", "My book is good.", "मेरी = என் = My | किताब = புத்தகம் = Book | अच्छी = நல்ல = Good"),
                v(1, "Matras", "की (क + ी)", "kee (long)", "கீ", "Long Ee-matra (ी)", "यह किसकी चाबी है?", "Yah kiski chaabi hai?", "இது யாருடைய சாவி?", "Whose key is this?", "यह = இது = This | किसकी = யாருடைய = Whose | चाबी = சாவி = Key"),
                v(1, "Matras", "कु (क + ु)", "ku (short)", "கு", "Short U-matra (ु)", "कुत्ता वफ़ादार होता है।", "Kutta wafaadaar hota hai.", "நாய் நன்றியுள்ளது.", "A dog is loyal.", "कुत्ता = நாய் = Dog | वफ़ादार = நன்றியுள்ள = Loyal"),
                v(1, "Matras", "कू (क + ू)", "koo (long)", "கூ", "Long Oo-matra (ू)", "फूल बहुत सुंदर है।", "Phool bahut sundar hai.", "பூ மிகவும் அழகாக உள்ளது.", "The flower is very beautiful.", "फूल = பூ = Flower | बहुत = மிகவும் = Very"),
                v(1, "Matras", "के (क + े)", "ke", "கே", "E-matra (े)", "केला मीठा फल है।", "Kela meetha phal hai.", "வாழைப்பழம் இனிப்பான பழம்.", "Banana is a sweet fruit.", "केला = வாழைப்பழம் = Banana | फल = பழம் = Fruit"),
                v(1, "Matras", "कै (क + ै)", "kai", "கை", "Ai-matra (ै)", "आप कैसे हैं?", "Aap kaise hain?", "நீங்கள் எப்படி இருக்கிறீர்கள்?", "How are you?", "आप = நீங்கள் = You (polite) | कैसे = எப்படி = How | हैं = இருக்கிறீர்கள் = Are"),
                v(1, "Matras", "को (क + ो)", "ko", "கோ", "O-matra (ो)", "कोयल मीठा गाती है।", "Koyal meetha gaati hai.", "குயில் இனிமையாகப் பாடுகிறது.", "The cuckoo sings sweetly.", "कोयल = குயில் = Cuckoo | गाती है = பாடுகிறது = Sings"),
                v(1, "Matras", "कौ (क + ौ)", "kau", "கௌ", "Au-matra (ौ)", "यह कौन है?", "Yah kaun hai?", "இவர் யார்?", "Who is this?", "यह = இவர்/இது = This | कौन = யார் = Who"),
                v(1, "Matras", "कं (क + ं)", "kam / kan", "கம் / கன்", "Anusvara dot (ं)", "कंगन सोने का है।", "Kangan sone ka hai.", "வளையல் தங்கத்தால் ஆனது.", "The bangle is made of gold.", "कंगन = வளையல் = Bangle | सोने का = தங்கத்தின் = Of gold")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 1,
                chapterOrder = 4,
                category = "Numbers",
                titleHindi = "हिंदी गिनती (१ से १००)",
                titleTranslit = "Hindi Ginti (1 se 100)",
                titleTamil = "இந்தி எண்கள் (1 முதல் 100)",
                titleEnglish = "Hindi Numbers",
                descriptionTamil = "தினசரி வாழ்க்கைக்குத் தேவையான இந்தி எண்களை ஒலிப்புடன் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Count effortlessly in Hindi from 1 to 10, plus key tens up to 100.",
                grammarNoteTamil = "இந்தி எண்கள் பெயர்ச்சொல்லுக்கு முன்பு வரும்: एक किताब (ஒரு புத்தகம்), दो सेब (இரண்டு ஆப்பிள்கள்), दस रुपये (பத்து ரூபாய்).",
                grammarNoteEnglish = "Hindi numbers go right before the noun without changing for gender: एक लड़का (one boy), एक लड़की (one girl)."
            ),
            vocab = listOf(
                v(1, "Numbers", "एक (१)", "Ek", "ஒன்று (1)", "One (1)", "मेरे पास एक किताब है।", "Mere paas ek kitaab hai.", "என்னிடம் ஒரு புத்தகம் உள்ளது.", "I have one book.", "मेरे पास = என்னிடம் = I have | एक = ஒன்று = One | किताब = புத்தகம் = Book"),
                v(1, "Numbers", "दो (२)", "Do", "இரண்டு (2)", "Two (2)", "मुझे दो आम चाहिए।", "Mujhe do aam chaahiye.", "எனக்கு இரண்டு மாம்பழங்கள் வேண்டும்.", "I want two mangoes.", "मुझे = எனக்கு = To me | दो = இரண்டு = Two | आम = மாம்பழம் = Mango | चाहिए = வேண்டும் = Want"),
                v(1, "Numbers", "तीन (३)", "Teen", "மூன்று (3)", "Three (3)", "तीन बच्चे खेल रहे हैं।", "Teen bachche khel rahe hain.", "மூன்று குழந்தைகள் விளையாடுகிறார்கள்.", "Three children are playing.", "तीन = மூன்று = Three | बच्चे = குழந்தைகள் = Children | खेल रहे हैं = விளையாடுகிறார்கள் = Are playing"),
                v(1, "Numbers", "चार (४)", "Chaar", "நான்கு (4)", "Four (4)", "मेज़ के चार पैर हैं।", "Mez ke chaar pair hain.", "மேசைக்கு நான்கு கால்கள் உள்ளன.", "The table has four legs.", "मेज़ = மேசை = Table | चार = நான்கு = Four | पैर = கால்கள் = Legs"),
                v(1, "Numbers", "पाँच (५)", "Paanch", "ஐந்து (5)", "Five (5)", "एक हाथ में पाँच उँगलियाँ हैं।", "Ek haath mein paanch ungliyaan hain.", "ஒரு கையில் ஐந்து விரல்கள் உள்ளன.", "There are five fingers on one hand.", "हाथ = கை = Hand | पाँच = ஐந்து = Five | उँगलियाँ = விரல்கள் = Fingers"),
                v(1, "Numbers", "छह (६)", "Chhah", "ஆறு (6)", "Six (6)", "मैं छह बजे उठता हूँ।", "Main chhah baje uthta hoon.", "நான் ஆறு மணிக்கு எழுந்திருக்கிறேன்.", "I wake up at six o'clock.", "छह बजे = ஆறு மணிக்கு = At 6 o'clock | उठता हूँ = எழுகிறேன் = Wake up"),
                v(1, "Numbers", "सात (७)", "Saat", "ஏழு (7)", "Seven (7)", "सप्ताह में सात दिन होते हैं।", "Saptaah mein saat din hote hain.", "வாரத்தில் ஏழு நாட்கள் உள்ளன.", "There are seven days in a week.", "सप्ताह = வாரம் = Week | सात = ஏழு = Seven | दिन = நாட்கள் = Days"),
                v(1, "Numbers", "आठ (८)", "Aath", "எட்டு (8)", "Eight (8)", "आठ बजे स्कूल खुलता है।", "Aath baje school khulta hai.", "எட்டு மணிக்கு பள்ளி திறக்கிறது.", "School opens at eight o'clock.", "आठ बजे = எட்டு மணிக்கு = At 8 o'clock | खुलता है = திறக்கிறது = Opens"),
                v(1, "Numbers", "नौ (९)", "Nau", "ஒன்பது (9)", "Nine (9)", "मेरे पास नौ पेंसिलें हैं।", "Mere paas nau pensilein hain.", "என்னிடம் ஒன்பது பென்சில்கள் உள்ளன.", "I have nine pencils.", "नौ = ஒன்பது = Nine"),
                v(1, "Numbers", "दस (१०)", "Das", "பத்து (10)", "Ten (10)", "यह पेन दस रुपये का है।", "Yah pen das rupaye ka hai.", "இந்தப் பேனா பத்து ரூபாய்.", "This pen costs ten rupees.", "दस = பத்து = Ten | रुपये = ரூபாய் = Rupees"),
                v(1, "Numbers", "बीस (२०)", "Bees", "இருபது (20)", "Twenty (20)", "कक्षा में बीस छात्र हैं।", "Kaksha mein bees chhaatra hain.", "வகுப்பில் இருபது மாணவர்கள் உள்ளனர்.", "There are twenty students in the class.", "कक्षा = வகுப்பு = Class | बीस = இருபது = Twenty | छात्र = மாணவர்கள் = Students"),
                v(1, "Numbers", "पचास (५०)", "Pachaas", "ஐம்பது (50)", "Fifty (50)", "पचास रुपये दीजिए।", "Pachaas rupaye deejiye.", "ஐம்பது ரூபாய் கொடுங்கள்.", "Please give fifty rupees.", "पचास = ஐம்பது = Fifty | दीजिए = கொடுங்கள் = Please give"),
                v(1, "Numbers", "सौ (१००)", "Sau", "நூறு (100)", "One Hundred (100)", "उसने सौ अंक पाए।", "Usne sau ank paaye.", "அவர் நூறு மதிப்பெண்கள் பெற்றார்.", "He scored one hundred marks.", "सौ = நூறு = Hundred | अंक = மதிப்பெண் = Marks")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 1,
                chapterOrder = 5,
                category = "Greetings & Time",
                titleHindi = "अभिवादन, दिन और महीने",
                titleTranslit = "Abhivaadan, Din aur Maheene",
                titleTamil = "வாழ்த்துகள், நாட்கள் & மாதங்கள்",
                titleEnglish = "Greetings, Days & Months",
                descriptionTamil = "அன்றாட மரியாதைச் சொற்கள், வாரத்தின் நாட்கள் மற்றும் மாதங்களின் பெயர்களைக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Greet politely in Hindi and talk about days of the week and months of the year.",
                grammarNoteTamil = "'नमस्ते' (நமஸ்தே) எந்த நேரத்திலும் பெரியவர்களுக்கும் சிறியவர்களுக்கும் பயன்படுத்தக்கூடிய மரியாதையான வாழ்த்து. நன்றி சொல்ல 'धन्यवाद' அல்லது 'शुक्रिया' பயன்படுத்தவும்.",
                grammarNoteEnglish = "'नमस्ते' (Namaste) works warmly at any time of day for both elders and friends. Add 'जी' (jee) after a name or 'हाँ जी' (haan jee) to sound extra respectful."
            ),
            vocab = listOf(
                v(1, "Greetings", "नमस्ते", "Namaste", "வணக்கம்", "Hello / Greetings", "नमस्ते! आप कैसे हैं?", "Namaste! Aap kaise hain?", "வணக்கம்! நீங்கள் எப்படி இருக்கிறீர்கள்?", "Hello! How are you?", "नमस्ते = வணக்கம் = Hello | आप = நீங்கள் = You | कैसे हैं = எப்படி இருக்கிறீர்கள் = How are you"),
                v(1, "Greetings", "शुभ प्रभात", "Shubh Prabhaat", "காலை வணக்கம்", "Good morning", "शुभ प्रभात, अध्यापक जी!", "Shubh prabhaat, adhyaapak jee!", "காலை வணக்கம், ஆசிரியரே!", "Good morning, Teacher!", "शुभ = நல் = Good | प्रभात = காலை = Morning | अध्यापक = ஆசிரியர் = Teacher"),
                v(1, "Greetings", "शुभ रात्रि", "Shubh Raatri", "இனிய இரவு வணக்கம்", "Good night", "शुभ रात्रि, अच्छे सपने देखो।", "Shubh raatri, achhe sapne dekho.", "இனிய இரவு வணக்கம், நல்ல கனவுகள் காண்க.", "Good night, sweet dreams.", "रात्रि = இரவு = Night | सपने = கனவுகள் = Dreams"),
                v(1, "Greetings", "धन्यवाद", "Dhanyavaad", "நன்றி", "Thank you", "आपकी मदद के लिए धन्यवाद।", "Aapki madad ke liye dhanyavaad.", "உங்கள் உதவிக்கு நன்றி.", "Thank you for your help.", "आपकी = உங்கள் = Your | मदद = உதவி = Help | के लिए = க்காக = For | धन्यवाद = நன்றி = Thank you"),
                v(1, "Greetings", "कृपया", "Kripaya", "தயவுசெய்து", "Please", "कृपया यहाँ बैठिए।", "Kripaya yahaan baithiye.", "தயவுசெய்து இங்கே அமருங்கள்.", "Please sit here.", "कृपया = தயவுசெய்து = Please | यहाँ = இங்கே = Here | बैठिए = அமருங்கள் = Please sit"),
                v(1, "Greetings", "माफ़ कीजिए", "Maaf keejiye", "மன்னிக்கவும்", "Excuse me / Sorry", "माफ़ कीजिए, मुझे देर हो गई।", "Maaf keejiye, mujhe der ho gayi.", "மன்னிக்கவும், எனக்கு தாமதமாகிவிட்டது.", "Sorry, I am late.", "माफ़ कीजिए = மன்னிக்கவும் = Excuse me | देर = தாமதம் = Late"),
                v(1, "Days & Months", "सोमवार", "Somvaar", "திங்கட்கிழமை", "Monday", "सोमवार को स्कूल खुलता है।", "Somvaar ko school khulta hai.", "திங்கட்கிழமை பள்ளி திறக்கிறது.", "School opens on Monday.", "सोमवार को = திங்கட்கிழமை = On Monday"),
                v(1, "Days & Months", "मंगलवार", "Mangalvaar", "செவ்வாய்க்கிழமை", "Tuesday", "मंगलवार को हिंदी कक्षा है।", "Mangalvaar ko Hindi kaksha hai.", "செவ்வாய்க்கிழமை இந்தி வகுப்பு உள்ளது.", "Hindi class is on Tuesday.", "मंगलवार = செவ்வாய் = Tuesday | कक्षा = வகுப்பு = Class"),
                v(1, "Days & Months", "बुधवार", "Budhvaar", "புதன்கிழமை", "Wednesday", "बुधवार को बाज़ार लगता है।", "Budhvaar ko baazaar lagta hai.", "புதன்கிழமை சந்தை கூடுகிறது.", "The market is held on Wednesday.", "बुधवार = புதன் = Wednesday | बाज़ार = சந்தை = Market"),
                v(1, "Days & Months", "गुरुवार", "Guruvaar", "வியாழக்கிழமை", "Thursday", "गुरुवार को हम मंदिर जाते हैं।", "Guruvaar ko hum mandir jaate hain.", "வியாழக்கிழமை நாம் கோயிலுக்குச் செல்கிறோம்.", "We go to the temple on Thursday.", "गुरुवार = வியாழன் = Thursday | मंदिर = கோயில் = Temple"),
                v(1, "Days & Months", "शुक्रवार", "Shukravaar", "வெள்ளிக்கிழமை", "Friday", "शुक्रवार को परीक्षा है।", "Shukravaar ko pareeksha hai.", "வெள்ளிக்கிழமை தேர்வு உள்ளது.", "There is an exam on Friday.", "शुक्रवार = வெள்ளி = Friday | परीक्षा = தேர்வு = Exam"),
                v(1, "Days & Months", "शनिवार", "Shanivaar", "சனிக்கிழமை", "Saturday", "शनिवार को हम खेलते हैं।", "Shanivaar ko hum khelte hain.", "சனிக்கிழமை நாம் விளையாடுகிறோம்.", "We play on Saturday.", "शनिवार = சனி = Saturday | खेलते हैं = விளையாடுகிறோம் = Play"),
                v(1, "Days & Months", "रविवार", "Ravivaar", "ஞாயிற்றுக்கிழமை", "Sunday", "रविवार को छुट्टी होती है।", "Ravivaar ko chhutti hoti hai.", "ஞாயிற்றுக்கிழமை விடுமுறை இருக்கும்.", "Sunday is a holiday.", "रविवार = ஞாயிறு = Sunday | छुट्टी = விடுமுறை = Holiday"),
                v(1, "Days & Months", "जनवरी / अगस्त / दिसंबर", "Janvari / Agast / Disambar", "ஜனவரி / ஆகஸ்ட் / டிசம்பர்", "January / August / December", "अगस्त में स्वतंत्रता दिवस आता है।", "Agast mein swatantrata diwas aata hai.", "ஆகஸ்ட் மாதத்தில் சுதந்திர தினம் வருகிறது.", "Independence Day comes in August.", "अगस्त में = ஆகஸ்டில் = In August | स्वतंत्रता दिवस = சுதந்திர தினம் = Independence Day")
            )
        ),

        // ==================== LEVEL 2: BEGINNER ====================
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 2,
                chapterOrder = 1,
                category = "Fruits & Vegetables",
                titleHindi = "फल और सब्ज़ियाँ",
                titleTranslit = "Phal aur Sabziyaan",
                titleTamil = "பழங்கள் மற்றும் காய்கறிகள்",
                titleEnglish = "Fruits and Vegetables",
                descriptionTamil = "நாம் தினமும் உண்ணும் பழங்கள் மற்றும் காய்கறிகளின் இந்திப் பெயர்களைக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Everyday names of delicious fruits and fresh vegetables with shopping sentences.",
                grammarNoteTamil = "'फल' (பழம்) ஆண்பால், 'सब्ज़ी' (காய்கறி) பெண்பால். எனவே 'मीठा आम' (இனிப்பு மாம்பழம்) மற்றும் 'ताज़ी सब्ज़ी' (புதிய காய்கறி) எனப் பொருத்த வேண்டும்.",
                grammarNoteEnglish = "Adjectives match the noun's gender: आम (mango) is masculine → मीठा आम, while सब्ज़ी (vegetable) is feminine → ताज़ी सब्ज़ी."
            ),
            vocab = listOf(
                v(2, "Fruits & Vegetables", "आम", "Aam", "மாம்பழம்", "Mango", "आम फलों का राजा है।", "Aam phalon ka raaja hai.", "மாம்பழம் பழங்களின் அரசன்.", "Mango is the king of fruits.", "आम = மாம்பழம் = Mango | फलों का = பழங்களின் = Of fruits | राजा = அரசன் = King"),
                v(2, "Fruits & Vegetables", "सेब", "Seb", "ஆப்பிள்", "Apple", "रोज़ एक सेब खाना अच्छा है।", "Roz ek seb khaana achha hai.", "தினமும் ஒரு ஆப்பிள் சாப்பிடுவது நல்லது.", "Eating one apple daily is good.", "रोज़ = தினமும் = Daily | सेब = ஆப்பிள் = Apple | खाना = சாப்பிடுவது = Eating"),
                v(2, "Fruits & Vegetables", "केला", "Kela", "வாழைப்பழம்", "Banana", "केला पीला और मीठा है।", "Kela peela aur meetha hai.", "வாழைப்பழம் மஞ்சள் நிறம் மற்றும் இனிப்பானது.", "The banana is yellow and sweet.", "केला = வாழைப்பழம் = Banana | पीला = மஞ்சள் = Yellow | और = மற்றும் = And"),
                v(2, "Fruits & Vegetables", "अनार", "Anaar", "மாதுளை", "Pomegranate", "अनार के दाने लाल होते हैं।", "Anaar ke daane laal hote hain.", "மாதுளை முத்துக்கள் சிவப்பாக இருக்கும்.", "Pomegranate seeds are red.", "अनार = மாதுளை = Pomegranate | दाने = விதைகள்/முத்துக்கள் = Seeds | लाल = சிவப்பு = Red"),
                v(2, "Fruits & Vegetables", "संतरा", "Santara", "ஆரஞ்சு", "Orange", "संतरे का रस ताज़ा है।", "Santare ka ras taaza hai.", "ஆரஞ்சு சாறு புதிதாக உள்ளது.", "The orange juice is fresh.", "संतरे का = ஆரஞ்சின் = Of orange | रस = சாறு = Juice | ताज़ा = புதிய = Fresh"),
                v(2, "Fruits & Vegetables", "आलू", "Aaloo", "உருளைக்கிழங்கு", "Potato", "आलू हर घर में मिलता है।", "Aaloo har ghar mein milta hai.", "உருளைக்கிழங்கு எல்லா வீட்டிலும் கிடைக்கும்.", "Potatoes are found in every home.", "आलू = உருளைக்கிழங்கு = Potato | हर घर में = ஒவ்வொரு வீட்டிலும் = In every home"),
                v(2, "Fruits & Vegetables", "टमाटर", "Tamaatar", "தக்காளி", "Tomato", "टमाटर की चटनी स्वादिष्ट है।", "Tamaatar ki chatni swaadisht hai.", "தக்காளி சட்னி சுவையாக உள்ளது.", "Tomato chutney is tasty.", "टमाटर = தக்காளி = Tomato | स्वादिष्ट = சுவையான = Delicious"),
                v(2, "Fruits & Vegetables", "प्याज़", "Pyaaz", "வெங்காயம்", "Onion", "सब्ज़ी में प्याज़ डालिए।", "Sabzi mein pyaaz daaliye.", "கூட்டில் வெங்காயம் சேர்க்கவும்.", "Please add onion to the curry.", "सब्ज़ी में = காய்கறியில் = In the curry | डालिए = போடுங்கள் = Please add"),
                v(2, "Fruits & Vegetables", "गाजर", "Gaajar", "கேரட்", "Carrot", "गाजर आँखों के लिए अच्छी है।", "Gaajar aankhon ke liye achhi hai.", "கேரட் கண்களுக்கு நல்லது.", "Carrot is good for the eyes.", "गाजर = கேரட் = Carrot | आँखों के लिए = கண்களுக்கு = For the eyes"),
                v(2, "Fruits & Vegetables", "भिंडी", "Bhindi", "வெண்டைக்காய்", "Okra / Lady's finger", "मुझे भिंडी की सब्ज़ी पसंद है।", "Mujhe bhindi ki sabzi pasand hai.", "எனக்கு வெண்டைக்காய் பொரியல் பிடிக்கும்.", "I like okra curry.", "मुझे = எனக்கு = To me | पसंद है = பிடிக்கும் = Like")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 2,
                chapterOrder = 2,
                category = "Animals & Birds",
                titleHindi = "जानवर और पक्षी",
                titleTranslit = "Jaanwar aur Pakshi",
                titleTamil = "விலங்குகள் மற்றும் பறவைகள்",
                titleEnglish = "Animals and Birds",
                descriptionTamil = "வீட்டு விலங்குகள், காட்டு விலங்குகள் மற்றும் அழகிய பறவைகளின் இந்திப் பெயர்கள்.",
                descriptionEnglish = "Meet friendly domestic animals, wild animals, and colorful Indian birds.",
                grammarNoteTamil = "'पक्षी' (பறவை) மற்றும் 'चिड़िया' (சிறு பறவை) ஆகிய இரண்டையும் கவனியுங்கள். 'मोर' (மயில்) இந்தியாவின் தேசியப் பறவை.",
                grammarNoteEnglish = "Notice how action verbs describe each animal: उड़ना (to fly), दौड़ना (to run), तैरना (to swim)."
            ),
            vocab = listOf(
                v(2, "Animals & Birds", "हाथी", "Haathi", "யானை", "Elephant", "हाथी की सूँड लंबी होती है।", "Haathi ki soond lambi hoti hai.", "யானையின் தும்பிக்கை நீளமானது.", "An elephant has a long trunk.", "हाथी = யானை = Elephant | सूँड = தும்பிக்கை = Trunk | लंबी = நீளமான = Long"),
                v(2, "Animals & Birds", "शेर", "Sher", "சிங்கம்", "Lion", "शेर जंगल का राजा है।", "Sher jangal ka raaja hai.", "சிங்கம் காட்டின் அரசன்.", "The lion is the king of the forest.", "शेर = சிங்கம் = Lion | जंगल = காடு = Forest | राजा = அரசன் = King"),
                v(2, "Animals & Birds", "गाय", "Gaay", "பசு", "Cow", "गाय हमें दूध देती है।", "Gaay humein doodh deti hai.", "பசு நமக்குப் பால் தருகிறது.", "The cow gives us milk.", "गाय = பசு = Cow | हमें = நமக்கு = To us | दूध = பால் = Milk | देती है = தருகிறது = Gives"),
                v(2, "Animals & Birds", "कुत्ता", "Kutta", "நாய்", "Dog", "कुत्ता घर की रखवाली करता है।", "Kutta ghar ki rakhwaali karta hai.", "நாய் வீட்டைக் காவல் காக்கிறது.", "The dog guards the house.", "कुत्ता = நாய் = Dog | घर की = வீட்டின் = Of house | रखवाली = காவல் = Guarding"),
                v(2, "Animals & Birds", "बिल्ली", "Billi", "பூனை", "Cat", "बिल्ली दूध पी रही है।", "Billi doodh pee rahi hai.", "பூனை பால் குடித்துக் கொண்டிருக்கிறது.", "The cat is drinking milk.", "बिल्ली = பூனை = Cat | पी रही है = குடிக்கிறது = Is drinking"),
                v(2, "Animals & Birds", "मोर", "Mor", "மயில்", "Peacock", "मोर बारिश में नाचता है।", "Mor baarish mein naachta hai.", "மயில் மழையில் ஆடுகிறது.", "The peacock dances in the rain.", "मोर = மயில் = Peacock | बारिश में = மழையில் = In rain | नाचता है = ஆடுகிறது = Dances"),
                v(2, "Animals & Birds", "तोता", "Tota", "கிளி", "Parrot", "तोता हरे रंग का होता है।", "Tota hare rang ka hota hai.", "கிளி பச்சை நிறத்தில் இருக்கும்.", "A parrot is green in color.", "तोता = கிளி = Parrot | हरे रंग का = பச்சை நிறம் = Green colored"),
                v(2, "Animals & Birds", "कौआ", "Kauaa", "காகம்", "Crow", "कौआ पेड़ पर बैठा है।", "Kauaa ped par baitha hai.", "காகம் மரத்தின் மேல் அமர்ந்திருக்கிறது.", "The crow is sitting on the tree.", "कौआ = காகம் = Crow | पेड़ पर = மரத்தின் மேல் = On tree | बैठा है = அமர்ந்துள்ளது = Is sitting")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 2,
                chapterOrder = 3,
                category = "Colors & Body Parts",
                titleHindi = "रंग और शरीर के अंग",
                titleTranslit = "Rang aur Shareer ke Ang",
                titleTamil = "நிறங்கள் & உடல் உறுப்புகள்",
                titleEnglish = "Colors and Body Parts",
                descriptionTamil = "வண்ணங்களின் பெயர்களையும் மனித உடல் உறுப்புகளின் இந்திப் பெயர்களையும் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Learn bright Hindi colors and essential body parts for everyday conversation.",
                grammarNoteTamil = "'लाल' (சிவப்பு), 'सफ़ेद' (வெள்ளை) போன்ற நிறங்கள் மாறாது. ஆனால் 'पीला/पीली', 'नीला/नीली', 'हरा/हरी', 'काला/काली' ஆகியவை ஆண்பால்/பெண்பாலுக்கு ஏற்ப மாறும்.",
                grammarNoteEnglish = "Colors ending in -आ change for gender: नीला आकाश (blue sky, m.) vs नीली साड़ी (blue saree, f.). Colors like लाल (red) and सफ़ेद (white) never change."
            ),
            vocab = listOf(
                v(2, "Colors", "लाल", "Laal", "சிவப்பு", "Red", "गुलाब लाल रंग का है।", "Gulaab laal rang ka hai.", "ரோஜா சிவப்பு நிறத்தில் உள்ளது.", "The rose is red.", "गुलाब = ரோஜா = Rose | लाल = சிவப்பு = Red"),
                v(2, "Colors", "नीला", "Neela", "நீலம்", "Blue", "आसमान नीला है।", "Aasmaan neela hai.", "வானம் நீல நிறமாக உள்ளது.", "The sky is blue.", "आसमान = வானம் = Sky | नीला = நீலம் = Blue"),
                v(2, "Colors", "पीला", "Peela", "மஞ்சள்", "Yellow", "सूरजमुखी पीला है।", "Soorajmukhi peela hai.", "சூரியகாந்தி மஞ்சள் நிறம்.", "The sunflower is yellow.", "सूरजमुखी = சூரியகாந்தி = Sunflower | पीला = மஞ்சள் = Yellow"),
                v(2, "Colors", "हरा", "Hara", "பச்சை", "Green", "पत्ते हरे होते हैं।", "Patte hare hote hain.", "இலைகள் பச்சையாக இருக்கும்.", "Leaves are green.", "पत्ते = இலைகள் = Leaves | हरे = பச்சை = Green"),
                v(2, "Colors", "सफ़ेद", "Safed", "வெள்ளை", "White", "दूध सफ़ेद होता है।", "Doodh safed hota hai.", "பால் வெண்மையாக இருக்கும்.", "Milk is white.", "दूध = பால் = Milk | सफ़ेद = வெள்ளை = White"),
                v(2, "Body Parts", "आँख", "Aankh", "கண்", "Eye", "हम आँखों से देखते हैं।", "Hum aankhon se dekhte hain.", "நாம் கண்களால் பார்க்கிறோம்.", "We see with our eyes.", "हम = நாம் = We | आँखों से = கண்களால் = With eyes | देखते हैं = பார்க்கிறோம் = See"),
                v(2, "Body Parts", "कान", "Kaan", "காது", "Ear", "हम कानों से सुनते हैं।", "Hum kaanon se sunte hain.", "நாம் காதுகளால் கேட்கிறோம்.", "We listen with our ears.", "कानों से = காதுகளால் = With ears | सुनते हैं = கேட்கிறோம் = Listen"),
                v(2, "Body Parts", "हाथ", "Haath", "கை", "Hand", "खाने से पहले हाथ धोओ।", "Khaane se pehle haath dhoo.", "சாப்பிடும் முன் கை கழுவுங்கள்.", "Wash your hands before eating.", "खाने से पहले = சாப்பிடும் முன் = Before eating | हाथ = கை = Hand | धोओ = கழுவு = Wash"),
                v(2, "Body Parts", "सिर", "Sir", "தலை", "Head", "मेरा सिर दर्द कर रहा है।", "Mera sir dard kar raha hai.", "எனக்குத் தலை வலிக்கிறது.", "My head is aching.", "मेरा = என் = My | सिर = தலை = Head | दर्द = வலி = Pain"),
                v(2, "Body Parts", "दिल", "Dil", "இதயம்", "Heart", "अच्छे लोगों का दिल बड़ा होता है।", "Achhe logon ka dil bada hota hai.", "நல்ல மனிதர்களின் இதயம் பெரியது.", "Good people have a big heart.", "दिल = இதயம் = Heart | बड़ा = பெரிய = Big")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 2,
                chapterOrder = 4,
                category = "Family",
                titleHindi = "परिवार के रिश्ते",
                titleTranslit = "Parivaar ke Rishte",
                titleTamil = "குடும்ப உறவுகள்",
                titleEnglish = "Family & Relationships",
                descriptionTamil = "அம்மா, அப்பா, தாத்தா, பாட்டி, சகோதரர் மற்றும் நண்பர்களை இந்தியில் அன்புடன் அழைக்கக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Speak warmly about parents, siblings, grandparents, and friends in Hindi.",
                grammarNoteTamil = "தமிழில் 'அப்பா' / 'அம்மா' என்பதற்கு மரியாதை சேர்த்து 'पिताजी' (பிதாஜி), 'माताजी' (மாதாஜி) என்று சொல்வார்கள். 'मेरा' (என் - ஆண்பால்), 'मेरी' (என் - பெண்பால்) கவனம் தேவை.",
                grammarNoteEnglish = "Use 'मेरा' (my) before masculine relatives (मेरा भाई = my brother) and 'मेरी' (my) before feminine relatives (मेरी बहन = my sister). For elders, add 'जी' (पिताजी, दादाजी)."
            ),
            vocab = listOf(
                v(2, "Family", "माँ / माताजी", "Maan / Maataajee", "அம்மா", "Mother", "मेरी माँ बहुत अच्छा खाना बनाती हैं।", "Meri maan bahut achha khaana banaati hain.", "என் அம்மா மிகவும் சுவையாகச் சமைப்பார்.", "My mother cooks delicious food.", "मेरी माँ = என் அம்மா = My mother | खाना = உணவு = Food | बनाती हैं = சமைக்கிறார் = Cooks"),
                v(2, "Family", "पिताजी / पापा", "Pitaajee / Paapa", "அப்பா", "Father", "मेरे पिताजी दफ़्तर जाते हैं।", "Mere pitaajee daftar jaate hain.", "என் அப்பா அலுவலகத்திற்குச் செல்கிறார்.", "My father goes to the office.", "मेरे पिताजी = என் அப்பா = My father | दफ़्तर = அலுவலகம் = Office | जाते हैं = செல்கிறார் = Goes"),
                v(2, "Family", "भाई", "Bhaai", "சகோதரன் / அண்ணன் / தம்பி", "Brother", "मेरा छोटा भाई स्कूल में पढ़ता है।", "Mera chhota bhaai school mein padhta hai.", "என் தம்பி பள்ளியில் படிக்கிறான்.", "My younger brother studies in school.", "छोटा भाई = தம்பி = Younger brother | पढ़ता है = படிக்கிறான் = Studies"),
                v(2, "Family", "बहन", "Bahan", "சகோதரி / அக்கா / தங்கை", "Sister", "मेरी बड़ी बहन डॉक्टर है।", "Meri badi bahan doctor hai.", "என் அக்கா மருத்துவர்.", "My elder sister is a doctor.", "बड़ी बहन = அக்கா = Elder sister"),
                v(2, "Family", "दादाजी", "Daadaajee", "தாத்தா (அப்பாவின் அப்பா)", "Paternal Grandfather", "दादाजी हमें कहानियाँ सुनाते हैं।", "Daadaajee humein kahaaniyaan sunaate hain.", "தாத்தா எங்களுக்குக் கதைகள் சொல்வார்.", "Grandfather tells us stories.", "कहानियाँ = கதைகள் = Stories | सुनाते हैं = சொல்கிறார் = Tells"),
                v(2, "Family", "दादीजी", "Daadeejee", "பாட்டி (அப்பாவின் அம்மா)", "Paternal Grandmother", "दादीजी बहुत स्नेही हैं।", "Daadeejee bahut snehi hain.", "பாட்டி மிகவும் அன்பானவர்.", "Grandmother is very affectionate.", "स्नेही = அன்பான = Affectionate"),
                v(2, "Family", "दोस्त / मित्र", "Dost / Mitra", "நண்பர் / தோழி", "Friend", "रवि मेरा सबसे अच्छा मित्र है।", "Ravi mera sabse achha mitra hai.", "ரவி என் மிகச்சிறந்த நண்பன்.", "Ravi is my best friend.", "सबसे अच्छा = மிகச்சிறந்த = Best | मित्र = நண்பன் = Friend")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 2,
                chapterOrder = 5,
                category = "Food, School & Home",
                titleHindi = "भोजन, विद्यालय और घर",
                titleTranslit = "Bhojan, Vidyaalay aur Ghar",
                titleTamil = "உணவு, பள்ளி & வீட்டுப் பொருட்கள்",
                titleEnglish = "Food, School & Household Objects",
                descriptionTamil = "உணவுப் பொருட்கள், பள்ளி உபகரணங்கள் மற்றும் வீட்டில் உள்ள அன்றாடப் பொருட்களின் பெயர்கள்.",
                descriptionEnglish = "Build instant fluency with food, classroom items, and common household words.",
                grammarNoteTamil = "'यह' (இது) அருகில் உள்ள பொருளுக்கும் 'वह' (அது) தொலைவில் உள்ள பொருளுக்கும் பயன்படும். எ.கா: यह मेरी किताब है (இது என் புத்தகம்).",
                grammarNoteEnglish = "Combine these everyday nouns with 'यह' (this) and 'वह' (that): यह पानी ठंडा है (This water is cold)."
            ),
            vocab = listOf(
                v(2, "Food", "पानी", "Paani", "தண்ணீர்", "Water", "कृपया एक गिलास पानी दीजिए।", "Kripaya ek gilaas paani deejiye.", "தயவுசெய்து ஒரு குவளை தண்ணீர் கொடுங்கள்.", "Please give me a glass of water.", "कृपया = தயவுசெய்து = Please | पानी = தண்ணீர் = Water | दीजिए = கொடுங்கள் = Give"),
                v(2, "Food", "चावल", "Chaawal", "அரிசி / சாதம்", "Rice", "दक्षिण भारत में चावल बहुत लोकप्रिय है।", "Dakshin Bhaarat mein chaawal bahut lokpriya hai.", "தென்னிந்தியாவில் சாதம் மிகவும் பிரபலமானது.", "Rice is very popular in South India.", "दक्षिण भारत = தென்னிந்தியா = South India | चावल = சாதம் = Rice"),
                v(2, "Food", "रोटी", "Roti", "சப்பாத்தி / ரொட்டி", "Flatbread / Roti", "गरम रोटी और दाल खाओ।", "Garam roti aur daal khaao.", "சூடான ரொட்டியும் பருப்பும் சாப்பிடு.", "Eat hot roti and lentils.", "गरम = சூடான = Hot | दाल = பருப்பு = Lentils | खाओ = சாப்பிடு = Eat"),
                v(2, "School", "किताब / पुस्तक", "Kitaab / Pustak", "புத்தகம்", "Book", "यह हिंदी की किताब है।", "Yah Hindi ki kitaab hai.", "இது இந்திப் புத்தகம்.", "This is a Hindi book.", "हिंदी की = இந்தியின் = Of Hindi | किताब = புத்தகம் = Book"),
                v(2, "School", "कलम", "Kalam", "பேனா", "Pen", "मैं कलम से लिखता हूँ।", "Main kalam se likhta hoon.", "நான் பேனாவால் எழுதுகிறேன்.", "I write with a pen.", "कलम से = பேனாவால் = With a pen | लिखता हूँ = எழுதுகிறேன் = Write"),
                v(2, "School", "विद्यालय / स्कूल", "Vidyaalay / School", "பள்ளி", "School", "मेरा विद्यालय बहुत स्वच्छ है।", "Mera vidyaalay bahut swachh hai.", "என் பள்ளி மிகவும் சுத்தமாக உள்ளது.", "My school is very clean.", "विद्यालय = பள்ளி = School | स्वच्छ = சுத்தமான = Clean"),
                v(2, "Home", "घर", "Ghar", "வீடு", "Home / House", "मेरा घर चेन्नई में है।", "Mera ghar Chennai mein hai.", "என் வீடு சென்னையில் உள்ளது.", "My home is in Chennai.", "घर = வீடு = Home | में = இல் = In"),
                v(2, "Home", "कुर्सी", "Kursi", "நாற்காலி", "Chair", "कृपया कुर्सी पर बैठिए।", "Kripaya kursi par baithiye.", "தயவுசெய்து நாற்காலியில் அமருங்கள்.", "Please sit on the chair.", "कुर्सी पर = நாற்காலியில் = On the chair | बैठिए = அமருங்கள் = Please sit"),
                v(2, "Home", "दरवाज़ा", "Darwaaza", "கதவு", "Door", "दरवाज़ा खोलिए।", "Darwaaza kholiye.", "கதவைத் திறங்கள்.", "Please open the door.", "दरवाज़ा = கதவு = Door | खोलिए = திறங்கள் = Please open")
            )
        ),

        // ==================== LEVEL 3: ELEMENTARY ====================
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 3,
                chapterOrder = 1,
                category = "Self-Introduction",
                titleHindi = "आत्म-परिचय और सर्वनाम",
                titleTranslit = "Aatm-Parichay aur Sarvanaam",
                titleTamil = "சுய அறிமுகம் & பிரதிபெயர்கள்",
                titleEnglish = "Self-Introduction & Pronouns",
                descriptionTamil = "உங்களைப் பற்றி இந்தியில் தெளிவாக அறிமுகப்படுத்தவும், मैं, तुम, आप போன்ற பிரதிபெயர்களைச் சரியாகப் பயன்படுத்தவும் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Introduce yourself confidently and master Hindi personal pronouns (I, you, we, they).",
                grammarNoteTamil = "இந்தி வாக்கிய அமைப்பு தமிழ் போலவே இருக்கும்: எழுவாய் + செயப்படுபொருள் + வினை (SOV). எ.கா: मैं (நான்) हिंदी (இந்தி) सीखता हूँ (கற்கிறேன்). பெரியவர்களுக்கு எப்போதும் 'आप' (நீங்கள்) பயன்படுத்தவும்!",
                grammarNoteEnglish = "Hindi shares the exact Subject-Object-Verb (SOV) word order with Tamil! Use 'तुम' for close friends/children and 'आप' for elders, teachers, and polite conversation."
            ),
            vocab = listOf(
                v(3, "Pronouns", "मैं", "Main", "நான்", "I", "मेरा नाम अनन्या है और मैं छात्रा हूँ।", "Mera naam Ananya hai aur main chhaatra hoon.", "என் பெயர் அனன்யா, நான் ஒரு மாணவி.", "My name is Ananya and I am a student.", "मेरा नाम = என் பெயர் = My name | मैं = நான் = I | छात्रा = மாணவி = Female student | हूँ = இருக்கிறேன் = Am"),
                v(3, "Pronouns", "आप", "Aap", "நீங்கள் (மரியாதை)", "You (polite/formal)", "आप कहाँ से हैं?", "Aap kahaan se hain?", "நீங்கள் எங்கிருந்து வருகிறீர்கள்?", "Where are you from?", "आप = நீங்கள் = You | कहाँ से = எங்கிருந்து = From where | हैं = இருக்கிறீர்கள் = Are"),
                v(3, "Pronouns", "तुम", "Tum", "நீ (நண்பர் / சிறியவர்)", "You (friendly/informal)", "तुम क्या पढ़ रहे हो?", "Tum kya padh rahe ho?", "நீ என்ன படித்துக் கொண்டிருக்கிறாய்?", "What are you reading?", "तुम = நீ = You | क्या = என்ன = What | पढ़ रहे हो = படிக்கிறாய் = Are reading"),
                v(3, "Pronouns", "हम", "Hum", "நாம் / நாங்கள்", "We", "हम सब दोस्त हैं।", "Hum sab dost hain.", "நாம் அனைவரும் நண்பர்கள்.", "We are all friends.", "हम सब = நாம் அனைவரும் = All of us | दोस्त = நண்பர்கள் = Friends"),
                v(3, "Pronouns", "वह / वे", "Vah / Ve", "அவன் / அவள் / அவர் / அவர்கள்", "He / She / That / They", "वे मेरे हिंदी शिक्षक हैं।", "Ve mere Hindi shikshak hain.", "அவர் என் இந்தி ஆசிரியர்.", "He is my Hindi teacher.", "वे = அவர் = He (respectful) | शिक्षक = ஆசிரியர் = Teacher"),
                v(3, "Self-Intro", "मैं तमिलनाडु से हूँ।", "Main Tamil Nadu se hoon.", "நான் தமிழ்நாட்டைச் சேர்ந்தவன்/சேர்ந்தவள்.", "I am from Tamil Nadu.", "मैं तमिलनाडु से हूँ और हिंदी सीख रहा हूँ।", "Main Tamil Nadu se hoon aur Hindi seekh raha hoon.", "நான் தமிழ்நாட்டைச் சேர்ந்தவன், இந்தி கற்றுக்கொண்டிருக்கிறேன்.", "I am from Tamil Nadu and learning Hindi.", "मैं = நான் = I | से = இருந்து = From | सीख रहा हूँ = கற்கிறேன் = Am learning")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 3,
                chapterOrder = 2,
                category = "Questions",
                titleHindi = "प्रश्न पूछना और उत्तर देना",
                titleTranslit = "Prashna Poochhna aur Uttar Dena",
                titleTamil = "கேள்விகள் கேட்பதும் பதிலளிப்பதும்",
                titleEnglish = "Asking & Answering Questions",
                descriptionTamil = "என்ன, எங்கே, எப்போது, ஏன், எப்படி, யார் போன்ற முக்கிய வினாச்சொற்களைப் பயன்படுத்தக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Ask clear questions using the Hindi 'K-words' (क्या, कहाँ, कब, क्यों, कैसे, कौन) and answer naturally.",
                grammarNoteTamil = "இந்தியின் எல்லா வினாச்சொற்களும் 'क' எழுத்தில் தொடங்கும்! ஆம்/இல்லை கேள்விக்கு வாக்கியத்தின் தொடக்கத்தில் 'क्या' சேர்க்கவும்: क्या आपको हिंदी पसंद है? (உங்களுக்கு இந்தி பிடிக்குமா?).",
                grammarNoteEnglish = "Almost all Hindi question words start with 'क' (K)! Put 'क्या' at the very beginning to make a Yes/No question, or right before the verb to ask 'What'."
            ),
            vocab = listOf(
                v(3, "Questions", "क्या", "Kya", "என்ன", "What", "आपका नाम क्या है?", "Aapka naam kya hai?", "உங்கள் பெயர் என்ன?", "What is your name?", "आपका = உங்கள் = Your | नाम = பெயர் = Name | क्या = என்ன = What | है = உள்ளது = Is"),
                v(3, "Questions", "कहाँ", "Kahaan", "எங்கே", "Where", "रेलवे स्टेशन कहाँ है?", "Railway station kahaan hai?", "ரயில் நிலையம் எங்கே உள்ளது?", "Where is the railway station?", "कहाँ = எங்கே = Where | है = உள்ளது = Is"),
                v(3, "Questions", "कब", "Kab", "எப்போது", "When", "कक्षा कब शुरू होगी?", "Kaksha kab shuru hogi?", "வகுப்பு எப்போது தொடங்கும்?", "When will the class begin?", "कक्षा = வகுப்பு = Class | कब = எப்போது = When | शुरू होगी = தொடங்கும் = Will start"),
                v(3, "Questions", "क्यों", "Kyon", "ஏன்", "Why", "आप क्यों हँस रहे हैं?", "Aap kyon hans rahe hain?", "நீங்கள் ஏன் சிரிக்கிறீர்கள்?", "Why are you laughing?", "क्यों = ஏன் = Why | हँस रहे हैं = சிரிக்கிறீர்கள் = Are laughing"),
                v(3, "Questions", "कैसे", "Kaise", "எப்படி", "How", "यह शब्द कैसे बोलते हैं?", "Yah shabd kaise bolte hain?", "இந்தச் சொல்லை எப்படி உச்சரிப்பார்கள்?", "How do you pronounce this word?", "शब्द = சொல் = Word | कैसे = எப்படி = How | बोलते हैं = சொல்கிறார்கள் = Speak"),
                v(3, "Questions", "कौन", "Kaun", "யார்", "Who", "दरवाज़े पर कौन है?", "Darwaaze par kaun hai?", "கதவருகில் யார் இருக்கிறார்கள்?", "Who is at the door?", "दरवाज़े पर = கதவருகில் = At the door | कौन = யார் = Who"),
                v(3, "Questions", "कितना / कितने", "Kitna / Kitne", "எவ்வளவு / எத்தனை", "How much / How many", "इस किताब की कीमत कितनी है?", "Is kitaab ki keemat kitni hai?", "இந்தப் புத்தகத்தின் விலை எவ்வளவு?", "How much does this book cost?", "कीमत = விலை = Price | कितनी = எவ்வளவு = How much")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 3,
                chapterOrder = 3,
                category = "Present Tense & Verbs",
                titleHindi = "क्रियाएँ और वर्तमान काल",
                titleTranslit = "Kriyaayein aur Vartamaan Kaal",
                titleTamil = "வினைச்சொற்கள் & நிகழ்காலம்",
                titleEnglish = "Common Verbs & Present Tense",
                descriptionTamil = "அன்றாட வினைச்சொற்களையும் (जाना, खाना, पढ़ना) ஆண்பால்-பெண்பால் நிகழ்கால வினை அமைப்பையும் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Use essential daily verbs in present tense with natural masculine and feminine verb endings.",
                grammarNoteTamil = "நிகழ்காலத்தில் வினைச்சொல்லின் '-ना' நீக்கி: ஆண்பால் ஒருமை -> '-ता हूँ/है' (मैं जाता हूँ - நான் செல்கிறேன்), பெண்பால் -> '-ती हूँ/है' (मैं जाती हूँ - நான் செல்கிறேன்), பன்மை -> '-ते हैं' (हम जाते हैं).",
                grammarNoteEnglish = "Drop '-ना' from the verb root and add: -ता (masc. sg.), -ती (fem.), or -ते (masc. pl.) + हूँ/है/हैं. Example: मैं स्कूल जाता हूँ (boy) / मैं स्कूल जाती हूँ (girl)."
            ),
            vocab = listOf(
                v(3, "Verbs", "जाना (जाता हूँ / जाती हूँ)", "Jaana (jaata hoon / jaati hoon)", "செல்லுதல் (செல்கிறேன்)", "To go (I go)", "मैं स्कूल जाता हूँ।", "Main school jaata hoon.", "நான் பள்ளிக்குச் செல்கிறேன்.", "I go to school.", "मैं = நான் = I | स्कूल = பள்ளி = School | जाता = செல்கிறேன் = Go | हूँ = இருக்கிறேன் = Am"),
                v(3, "Verbs", "खाना (खाता हूँ / खाती हूँ)", "Khaana", "சாப்பிடுதல்", "To eat", "वह रोज़ फल खाती है।", "Vah roz phal khaati hai.", "அவள் தினமும் பழம் சாப்பிடுகிறாள்.", "She eats fruit every day.", "वह = அவள் = She | रोज़ = தினமும் = Daily | फल = பழம் = Fruit | खाती है = சாப்பிடுகிறாள் = Eats"),
                v(3, "Verbs", "पीना (पीता हूँ / पीती हूँ)", "Peena", "குடித்தல்", "To drink", "मैं सुबह दूध पीता हूँ।", "Main subah doodh peeta hoon.", "நான் காலையில் பால் குடிக்கிறேன்.", "I drink milk in the morning.", "सुबह = காலை = Morning | दूध = பால் = Milk | पीता हूँ = குடிக்கிறேன் = Drink"),
                v(3, "Verbs", "पढ़ना (पढ़ता हूँ / पढ़ती हूँ)", "Padhna", "படித்தல்", "To read / study", "हम हिंदी पढ़ते हैं।", "Hum Hindi padhte hain.", "நாம் இந்தி படிக்கிறோம்.", "We study Hindi.", "हम = நாம் = We | पढ़ते हैं = படிக்கிறோம் = Study"),
                v(3, "Verbs", "लिखना (लिखता हूँ / लिखती हूँ)", "Likhna", "எழுதுதல்", "To write", "मेरी बहन सुंदर लिखती है।", "Meri bahan sundar likhti hai.", "என் சகோதரி அழகாக எழுதுகிறாள்.", "My sister writes beautifully.", "सुंदर = அழகாக = Beautifully | लिखती है = எழுதுகிறாள் = Writes"),
                v(3, "Verbs", "बोलना (बोलता हूँ / बोलती हूँ)", "Bolna", "பேசுதல்", "To speak", "क्या आप तमिल और हिंदी बोलते हैं?", "Kya aap Tamil aur Hindi bolte hain?", "நீங்கள் தமிழும் இந்தியும் பேசுவீர்களா?", "Do you speak Tamil and Hindi?", "बोलते हैं = பேசுகிறீர்கள் = Speak")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 3,
                chapterOrder = 4,
                category = "Past & Future Tense",
                titleHindi = "भूतकाल और भविष्यकाल",
                titleTranslit = "Bhootkaal aur Bhavishyakaal",
                titleTamil = "இறந்தகாலம் & எதிர்காலம்",
                titleEnglish = "Past & Future Tense",
                descriptionTamil = "நேற்று நடந்தவற்றையும் (भूतकाल) நாளை நடக்கப் போவதையும் (भविष्यकाल) இந்தியில் தெளிவாகக் கூறக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Talk about yesterday and tomorrow smoothly using past and future tense patterns.",
                grammarNoteTamil = "இறந்தகாலத்தில் 'था/थी/थे' (இருந்தது) அல்லது '-आ/-ई/-ए' சேரும். எதிர்காலத்தில் ஆண்பாலுக்கு '-ऊँगा/-एगा' (जाऊँगा), பெண்பாலுக்கு '-ऊँगी/-एगी' (जाऊँगी) வரும். 'कल' என்றால் நேற்று மற்றும் நாளை இரண்டையும் குறிக்கும் — வினைச்சொல் காலத்தைக் காட்டும்!",
                grammarNoteEnglish = "Fun Hindi fact: 'कल' (kal) means BOTH yesterday and tomorrow! The verb tense tells you which one: कल मैं गया था (Yesterday I went) vs कल मैं जाऊँगा (Tomorrow I will go)."
            ),
            vocab = listOf(
                v(3, "Tenses", "था / थी / थे", "Tha / Thi / The", "இருந்தான் / இருந்தாள் / இருந்தார்கள்", "Was / Were", "कल मौसम बहुत अच्छा था।", "Kal mausam bahut achha tha.", "நேற்று வானிலை மிகவும் நன்றாக இருந்தது.", "Yesterday the weather was very nice.", "कल = நேற்று = Yesterday | मौसम = வானிலை = Weather | था = இருந்தது = Was"),
                v(3, "Tenses", "गया / गई / गए", "Gaya / Gayi / Gaye", "சென்றான் / சென்றாள் / சென்றனர்", "Went", "हम कल बाज़ार गए थे।", "Hum kal baazaar gaye the.", "நாம் நேற்று சந்தைக்குச் சென்றோம்.", "We went to the market yesterday.", "बाज़ार = சந்தை = Market | गए थे = சென்றோம் = Went"),
                v(3, "Tenses", "खाया / खाई", "Khaaya / Khaayi", "சாப்பிட்டான் / சாப்பிட்டாள்", "Ate", "मैंने आज इडली खाई।", "Maine aaj idli khaayi.", "நான் இன்று இட்லி சாப்பிட்டேன்.", "I ate idli today.", "मैंने = நான் = I (ergative) | आज = இன்று = Today | खाई = சாப்பிட்டேன் = Ate"),
                v(3, "Tenses", "जाऊँगा / जाऊँगी", "Jaaoonga / Jaaoongi", "செல்வேன் (ஆண் / பெண்)", "Will go (I)", "मैं कल स्कूल जाऊँगी।", "Main kal school jaaoongi.", "நான் நாளை பள்ளிக்குச் செல்வேன்.", "I will go to school tomorrow.", "कल = நாளை = Tomorrow | जाऊँगी = செல்வேன் = Will go"),
                v(3, "Tenses", "सीखेंगे", "Seekhenge", "கற்றுக்கொள்வோம்", "Will learn (We)", "हम हर दिन नया पाठ सीखेंगे।", "Hum har din naya paath seekhenge.", "நாம் தினமும் ஒரு புதிய பாடம் கற்றுக்கொள்வோம்.", "We will learn a new lesson every day.", "हर दिन = தினமும் = Every day | नया पाठ = புதிய பாடம் = New lesson | सीखेंगे = கற்போம் = Will learn")
            )
        ),
        SeedLessonBundle(
            lesson = LessonEntity(
                levelNumber = 3,
                chapterOrder = 5,
                category = "Sentence Formation",
                titleHindi = "दैनिक वाक्य निर्माण",
                titleTranslit = "Dainik Vaakya Nirmaan",
                titleTamil = "அன்றாட வாக்கிய அமைப்பு",
                titleEnglish = "Everyday Sentence Formation",
                descriptionTamil = "அன்றாட வாழ்வில் உடனடியாகப் பயன்படுத்தக்கூடிய இயல்பான இந்தி வாக்கியங்களைச் சொல்-சொல்லாகக் கற்றுக்கொள்ளுங்கள்.",
                descriptionEnglish = "Combine vocabulary, pronouns, and verbs into natural daily Hindi sentences.",
                grammarNoteTamil = "'चाहिए' (வேண்டும்) மற்றும் 'पसंद है' (பிடிக்கும்) ஆகியவற்றோடு 'मुझे' (எனக்கு) சேர்க்க வேண்டும் — 'मैं' அல்ல! எ.கா: मुझे पानी चाहिए (எனக்குத் தண்ணீர் வேண்டும்).",
                grammarNoteEnglish = "Use 'मुझे' (to me) — never 'मैं' — with चाहिए (want/need) and पसंद है (like). This works just like Tamil 'எனக்கு வேண்டும்' / 'எனக்குப் பிடிக்கும்'!"
            ),
            vocab = listOf(
                v(3, "Sentences", "मुझे हिंदी सीखना पसंद है।", "Mujhe Hindi seekhna pasand hai.", "எனக்கு இந்தி கற்றுக்கொள்வது பிடிக்கும்.", "I love learning Hindi.", "मुझे हिंदी सीखना बहुत पसंद है।", "Mujhe Hindi seekhna bahut pasand hai.", "எனக்கு இந்தி கற்றுக்கொள்வது மிகவும் பிடிக்கும்.", "I like learning Hindi very much.", "मुझे = எனக்கு = To me | सीखना = கற்றுக்கொள்வது = Learning | पसंद है = பிடிக்கும் = Like"),
                v(3, "Sentences", "कृपया धीरे बोलिए।", "Kripaya dheere boliye.", "தயவுசெய்து மெதுவாகப் பேசுங்கள்.", "Please speak slowly.", "मुझे समझ नहीं आया, कृपया धीरे बोलिए।", "Mujhe samajh nahin aaya, kripaya dheere boliye.", "எனக்குப் புரியவில்லை, தயவுசெய்து மெதுவாகப் பேசுங்கள்.", "I did not understand, please speak slowly.", "समझ नहीं आया = புரியவில்லை = Did not understand | धीरे = மெதுவாக = Slowly | बोलिए = பேசுங்கள் = Speak"),
                v(3, "Sentences", "यह बहुत अच्छा है।", "Yah bahut achha hai.", "இது மிகவும் நன்றாக உள்ளது.", "This is very good.", "आपका विचार बहुत अच्छा है।", "Aapka vichaar bahut achha hai.", "உங்கள் யோசனை மிகவும் நன்றாக உள்ளது.", "Your idea is very good.", "विचार = யோசனை = Idea | बहुत अच्छा = மிகவும் நல்லது = Very good"),
                v(3, "Sentences", "समय क्या हुआ है?", "Samay kya hua hai?", "இப்போது மணி என்ன?", "What time is it?", "माफ़ कीजिए, अभी समय क्या हुआ है?", "Maaf keejiye, abhi samay kya hua hai?", "மன்னிக்கவும், இப்போது மணி என்ன ஆகிறது?", "Excuse me, what time is it right now?", "अभी = இப்போது = Now | समय = நேரம் = Time"),
                v(3, "Sentences", "फिर मिलेंगे!", "Phir milenge!", "மீண்டும் சந்திப்போம்!", "See you again!", "आज बात करके अच्छा लगा, फिर मिलेंगे!", "Aaj baat karke achha laga, phir milenge!", "இன்று பேசியது மகிழ்ச்சியாக இருந்தது, மீண்டும் சந்திப்போம்!", "It was nice talking today, see you again!", "बात करके = பேசியதில் = Talking | फिर मिलेंगे = மீண்டும் சந்திப்போம் = See you again")
            )
        )
    )

    internal fun v(
        level: Int,
        category: String,
        hindi: String,
        translit: String,
        tamil: String,
        english: String,
        exHindi: String,
        exTranslit: String,
        exTamil: String,
        exEnglish: String,
        breakdown: String = "",
        tipTamil: String = "",
        tipEnglish: String = ""
    ) = VocabItemEntity(
        lessonId = 0L,
        levelNumber = level,
        category = category,
        hindi = hindi,
        transliteration = translit,
        tamil = tamil,
        english = english,
        exampleHindi = exHindi,
        exampleTranslit = exTranslit,
        exampleTamil = exTamil,
        exampleEnglish = exEnglish,
        wordBreakdown = breakdown,
        grammarTipTamil = tipTamil,
        grammarTipEnglish = tipEnglish
    )
}
