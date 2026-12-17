package com.example.data.seed

import com.example.data.db.ConversationEntity
import com.example.data.db.StoryEntity
import com.example.data.model.DialogueLine
import com.example.data.model.StorySentence
import com.example.data.model.WordGloss
import org.json.JSONArray
import org.json.JSONObject

object JsonContentHelper {
    fun encodeDialogueLines(lines: List<DialogueLine>): String {
        val arr = JSONArray()
        lines.forEach { l ->
            arr.put(JSONObject().apply {
                put("speaker", l.speaker)
                put("isFirst", l.isFirstSpeaker)
                put("hindi", l.hindi)
                put("translit", l.transliteration)
                put("tamil", l.tamil)
                put("english", l.english)
            })
        }
        return arr.toString()
    }

    fun decodeDialogueLines(json: String): List<DialogueLine> {
        val result = mutableListOf<DialogueLine>()
        runCatching {
            val arr = JSONArray(json)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                result.add(
                    DialogueLine(
                        speaker = obj.optString("speaker"),
                        isFirstSpeaker = obj.optBoolean("isFirst", i % 2 == 0),
                        hindi = obj.optString("hindi"),
                        transliteration = obj.optString("translit"),
                        tamil = obj.optString("tamil"),
                        english = obj.optString("english")
                    )
                )
            }
        }
        return result
    }

    fun encodeStorySentences(items: List<StorySentence>): String {
        val arr = JSONArray()
        items.forEach { s ->
            arr.put(JSONObject().apply {
                put("hindi", s.hindi)
                put("translit", s.transliteration)
                put("tamil", s.tamil)
                put("english", s.english)
            })
        }
        return arr.toString()
    }

    fun decodeStorySentences(json: String): List<StorySentence> {
        val result = mutableListOf<StorySentence>()
        runCatching {
            val arr = JSONArray(json)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                result.add(
                    StorySentence(
                        hindi = obj.optString("hindi"),
                        transliteration = obj.optString("translit"),
                        tamil = obj.optString("tamil"),
                        english = obj.optString("english")
                    )
                )
            }
        }
        return result
    }

    fun encodeGlossary(items: List<WordGloss>): String {
        val arr = JSONArray()
        items.forEach { w ->
            arr.put(JSONObject().apply {
                put("hindi", w.hindi)
                put("translit", w.transliteration)
                put("tamil", w.tamil)
                put("english", w.english)
            })
        }
        return arr.toString()
    }

    fun decodeGlossary(json: String): List<WordGloss> {
        val result = mutableListOf<WordGloss>()
        runCatching {
            val arr = JSONArray(json)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                result.add(
                    WordGloss(
                        hindi = obj.optString("hindi"),
                        transliteration = obj.optString("translit"),
                        tamil = obj.optString("tamil"),
                        english = obj.optString("english")
                    )
                )
            }
        }
        return result
    }
}

object ConversationsAndStoriesSeed {

    fun buildConversations(): List<ConversationEntity> = listOf(
        conv(
            category = "Introduction",
            titleHindi = "अपना परिचय देना",
            titleTranslit = "Apna Parichay Dena",
            titleTamil = "தன்னை அறிமுகப்படுத்திக்கொள்ளுதல்",
            titleEnglish = "Introducing Yourself",
            a = "काव्या (Kavya)", b = "रोहित (Rohit)", level = 1,
            lines = listOf(
                line("काव्या", true, "नमस्ते! मेरा नाम काव्या है।", "Namaste! Mera naam Kaavya hai.", "வணக்கம்! என் பெயர் காவியா.", "Hello! My name is Kavya."),
                line("रोहित", false, "नमस्ते काव्या! मैं रोहित हूँ। आप कहाँ से हैं?", "Namaste Kaavya! Main Rohit hoon. Aap kahaan se hain?", "வணக்கம் காவியா! நான் ரோஹித். நீங்கள் எங்கிருந்து வருகிறீர்கள்?", "Hello Kavya! I am Rohit. Where are you from?"),
                line("काव्या", true, "मैं चेन्नई से हूँ। मैं हिंदी सीख रही हूँ।", "Main Chennai se hoon. Main Hindi seekh rahi hoon.", "நான் சென்னையிலிருந்து வருகிறேன். நான் இந்தி கற்றுக்கொண்டிருக்கிறேன்.", "I am from Chennai. I am learning Hindi."),
                line("रोहित", false, "वाह! आप बहुत अच्छी हिंदी बोलती हैं।", "Vaah! Aap bahut achhi Hindi bolti hain.", "அருமை! நீங்கள் மிகவும் நன்றாக இந்தி பேசுகிறீர்கள்.", "Wow! You speak very good Hindi."),
                line("काव्या", true, "धन्यवाद! आपसे मिलकर बहुत खुशी हुई।", "Dhanyavaad! Aapse milkar bahut khushi hui.", "நன்றி! உங்களைச் சந்தித்ததில் மிகுந்த மகிழ்ச்சி.", "Thank you! Very happy to meet you."),
                line("रोहित", false, "मुझे भी बहुत खुशी हुई। फिर मिलेंगे!", "Mujhe bhi bahut khushi hui. Phir milenge!", "எனக்கும் மிகுந்த மகிழ்ச்சி. மீண்டும் சந்திப்போம்!", "Happy to meet you too. See you again!")
            )
        ),
        conv(
            category = "Meeting Someone",
            titleHindi = "पुराने मित्र से मुलाकात",
            titleTranslit = "Puraane Mitra se Mulaakaat",
            titleTamil = "நண்பரைச் சந்தித்தல்",
            titleEnglish = "Meeting a Friend",
            a = "अर्जुन", b = "प्रिया", level = 2,
            lines = listOf(
                line("अर्जुन", true, "अरे प्रिया! नमस्ते, तुम कैसी हो?", "Are Priya! Namaste, tum kaisi ho?", "ஏய் பிரியா! வணக்கம், நீ எப்படி இருக்கிறாய்?", "Hey Priya! Hello, how are you?"),
                line("प्रिया", false, "मैं बिल्कुल ठीक हूँ, धन्यवाद! तुम कैसे हो?", "Main bilkul theek hoon, dhanyavaad! Tum kaise ho?", "நான் மிகவும் நலமாக இருக்கிறேன், நன்றி! நீ எப்படி இருக்கிறாய்?", "I am completely fine, thank you! How are you?"),
                line("अर्जुन", true, "मैं भी बढ़िया हूँ। आजकल तुम क्या कर रही हो?", "Main bhi badhiya hoon. Aajkal tum kya kar rahi ho?", "நானும் நன்றாக இருக்கிறேன். இப்போது என்ன செய்து கொண்டிருக்கிறாய்?", "I'm great too. What have you been doing lately?"),
                line("प्रिया", false, "मैं कॉलेज में विज्ञान पढ़ रही हूँ।", "Main college mein vigyaan padh rahi hoon.", "நான் கல்லூரியில் அறிவியல் படித்துக் கொண்டிருக்கிறேன்.", "I am studying science in college."),
                line("अर्जुन", true, "बहुत अच्छा! चलो, साथ में चाय पीते हैं।", "Bahut achha! Chalo, saath mein chaay peete hain.", "மிகவும் நல்லது! வா, ஒன்றாகத் தேநீர் அருந்துவோம்.", "Very nice! Come, let's have tea together.")
            )
        ),
        conv(
            category = "Family",
            titleHindi = "परिवार के साथ बातचीत",
            titleTranslit = "Parivaar ke Saath Baatcheet",
            titleTamil = "குடும்பத்துடன் உரையாடல்",
            titleEnglish = "Talking with Family",
            a = "माँ", b = "आदित्य", level = 2,
            lines = listOf(
                line("माँ", true, "आदित्य, बेटा, स्कूल कैसा रहा आज?", "Aaditya, beta, school kaisa raha aaj?", "ஆதித்யா கண்ணா, இன்று பள்ளி எப்படி இருந்தது?", "Aditya dear, how was school today?"),
                line("आदित्य", false, "माँ, आज बहुत मज़ा आया! मैंने नई हिंदी कविता सीखी।", "Maan, aaj bahut maza aaya! Maine nayi Hindi kavita seekhi.", "அம்மா, இன்று மிகவும் மகிழ்ச்சியாக இருந்தது! நான் ஒரு புதிய இந்திக் கவிதை கற்றுக்கொண்டேன்.", "Mom, today was great fun! I learned a new Hindi poem."),
                line("माँ", true, "शाबाश! पहले हाथ धो लो, फिर गरम खाना खाओ।", "Shaabaash! Pehle haath dho lo, phir garam khaana khaao.", "சபாஷ்! முதலில் கை கழுவிவிட்டு, பிறகு சூடான உணவு சாப்பிடு.", "Well done! Wash your hands first, then eat hot food."),
                line("आदित्य", false, "जी माँ! आज खाने में क्या बना है?", "Jee Maan! Aaj khaane mein kya bana hai?", "சரி அம்மா! இன்று என்ன சமைத்திருக்கிறீர்கள்?", "Yes Mom! What is made for dinner today?"),
                line("माँ", true, "तुम्हारी पसंदीदा दाल, चावल और भिंडी की सब्ज़ी!", "Tumhaari pasandeeda daal, chaawal aur bhindi ki sabzi!", "உனக்குப் பிடித்த பருப்பு, சாதம் மற்றும் வெண்டைக்காய் பொரியல்!", "Your favorite dal, rice, and okra curry!")
            )
        ),
        conv(
            category = "Shopping",
            titleHindi = "सब्ज़ी बाज़ार में खरीदारी",
            titleTranslit = "Sabzi Baazaar mein Khareedaari",
            titleTamil = "சந்தையில் பொருட்கள் வாங்குதல்",
            titleEnglish = "Shopping at the Market",
            a = "ग्राहक", b = "दुकानदार", level = 3,
            lines = listOf(
                line("ग्राहक", true, "भैया, ताज़े आम कैसे दिए?", "Bhaiya, taaze aam kaise diye?", "அண்ணா, புதிய மாம்பழம் என்ன விலை?", "Brother, how much are the fresh mangoes?"),
                line("दुकानदार", false, "नमस्ते जी! आम सौ रुपये किलो हैं। बहुत मीठे हैं।", "Namaste jee! Aam sau rupaye kilo hain. Bahut meethe hain.", "வணக்கம்! மாம்பழம் கிலோ நூறு ரூபாய். மிகவும் இனிப்பானவை.", "Hello! Mangoes are 100 rupees a kilo. They are very sweet."),
                line("ग्राहक", true, "ठीक है, एक किलो आम और आधा किलो टमाटर दीजिए।", "Theek hai, ek kilo aam aur aadha kilo tamaatar deejiye.", "சரி, ஒரு கிலோ மாம்பழமும் அரை கிலோ தக்காளியும் கொடுங்கள்.", "Okay, please give me one kilo of mangoes and half a kilo of tomatoes."),
                line("दुकानदार", false, "लीजिए जी। कुल मिलाकर एक सौ बीस रुपये हुए।", "Leejiye jee. Kul milaakar ek sau bees rupaye huye.", "இந்தாருங்கள். மொத்தம் நூற்று இருபது ரூபாய் ஆகிறது.", "Here you go. Altogether it comes to 120 rupees."),
                line("ग्राहक", true, "यह लीजिए पैसे। धन्यवाद भैया!", "Yah leejiye paise. Dhanyavaad bhaiya!", "இந்தாருங்கள் பணம். நன்றி அண்ணா!", "Here is the money. Thank you, brother!")
            )
        ),
        conv(
            category = "Travel",
            titleHindi = "ट्रेन से यात्रा",
            titleTranslit = "Train se Yaatra",
            titleTamil = "ரயில் பயணம்",
            titleEnglish = "Travelling by Train",
            a = "यात्री", b = "टिकट बाबू", level = 3,
            lines = listOf(
                line("यात्री", true, "नमस्ते, दिल्ली की ट्रेन किस प्लेटफ़ॉर्म पर आएगी?", "Namaste, Delhi ki train kis platform par aayegi?", "வணக்கம், டெல்லி ரயில் எந்த நடைமேடைக்கு வரும்?", "Hello, which platform will the Delhi train arrive on?"),
                line("टिकट बाबू", false, "प्लेटफ़ॉर्म नंबर तीन पर आएगी।", "Platform number teen par aayegi.", "நடைமேடை எண் மூன்றில் வரும்.", "It will arrive on platform number three."),
                line("यात्री", true, "क्या ट्रेन समय पर है?", "Kya train samay par hai?", "ரயில் சரியான நேரத்தில் வருகிறதா?", "Is the train on time?"),
                line("टिकट बाबू", false, "जी हाँ, दस मिनट में यहाँ पहुँच जाएगी।", "Jee haan, das minute mein yahaan pahunch jaayegi.", "ஆம், பத்து நிமிடங்களில் இங்கே வந்து சேரும்.", "Yes, it will reach here in ten minutes."),
                line("यात्री", true, "जानकारी के लिए बहुत-बहुत धन्यवाद!", "Jaankaari ke liye bahut-bahut dhanyavaad!", "தகவலுக்கு மிக்க நன்றி!", "Thank you very much for the information!")
            )
        ),
        conv(
            category = "Directions",
            titleHindi = "रास्ता पूछना",
            titleTranslit = "Raasta Poochhna",
            titleTamil = "வழி கேட்டல்",
            titleEnglish = "Asking for Directions",
            a = "मीरा", b = "राहगीर", level = 3,
            lines = listOf(
                line("मीरा", true, "माफ़ कीजिए, क्या आप बता सकते हैं कि पुस्तकालय कहाँ है?", "Maaf keejiye, kya aap bata sakte hain ki pustakaalay kahaan hai?", "மன்னிக்கவும், நூலகம் எங்கே உள்ளது என்று சொல்ல முடியுமா?", "Excuse me, could you tell me where the library is?"),
                line("राहगीर", false, "जी ज़रूर! यहाँ से सीधे जाइए और फिर बाएँ मुड़ जाइए।", "Jee zaroor! Yahaan se seedhe jaaiye aur phir baayein mud jaaiye.", "நிச்சயமாக! இங்கிருந்து நேராகச் சென்று பிறகு இடதுபுறம் திரும்புங்கள்.", "Certainly! Go straight from here and then turn left."),
                line("मीरा", true, "क्या यह यहाँ से बहुत दूर है?", "Kya yah yahaan se bahut door hai?", "அது இங்கிருந்து மிகவும் தூரமா?", "Is it very far from here?"),
                line("राहगीर", false, "नहीं, पैदल केवल पाँच मिनट लगेंगे।", "Nahin, paidal kewal paanch minute lagenge.", "இல்லை, நடந்து சென்றால் ஐந்து நிமிடங்கள்தான் ஆகும்.", "No, it will take only five minutes on foot."),
                line("मीरा", true, "बहुत धन्यवाद जी!", "Bahut dhanyavaad jee!", "மிக்க நன்றி!", "Thank you very much!")
            )
        ),
        conv(
            category = "Restaurant",
            titleHindi = "रेस्तराँ में भोजन",
            titleTranslit = "Restaraan mein Bhojan",
            titleTamil = "உணவகத்தில் உணவு ஆர்டர் செய்தல்",
            titleEnglish = "At a Restaurant",
            a = "वेटर", b = "मेहमान", level = 3,
            lines = listOf(
                line("वेटर", true, "नमस्ते! स्वागत है। आप क्या खाना पसंद करेंगे?", "Namaste! Swaagat hai. Aap kya khaana pasand karenge?", "வணக்கம்! நல்வரவு. நீங்கள் என்ன சாப்பிட விரும்புகிறீர்கள்?", "Hello! Welcome. What would you like to eat?"),
                line("मेहमान", false, "कृपया एक मसाला डोसा और एक थाली ले आइए।", "Kripaya ek masaala dosa aur ek thaali le aaiye.", "தயவுசெய்து ஒரு மசாலா தோசையும் ஒரு சாப்பாடும் கொண்டு வாருங்கள்.", "Please bring one masala dosa and one thali meal."),
                line("वेटर", true, "क्या आपको कम मिर्च वाला खाना चाहिए?", "Kya aapko kam mirch waala khaana chaahiye?", "உங்களுக்குக் காரம் குறைவான உணவு வேண்டுமா?", "Would you like less spicy food?"),
                line("मेहमान", false, "जी हाँ, कम मिर्च रखिए और दो गिलास पानी भी दीजिए।", "Jee haan, kam mirch rakhiye aur do gilaas paani bhi deejiye.", "ஆம், காரம் குறைவாக இருக்கட்டும், இரண்டு குவளை தண்ணீரும் கொடுங்கள்.", "Yes please, keep it mild and also bring two glasses of water."),
                line("वेटर", true, "अभी लाता हूँ जी!", "Abhi laata hoon jee!", "இதோ கொண்டு வருகிறேன்!", "Bringing it right away!")
            )
        ),
        conv(
            category = "School",
            titleHindi = "कक्षा में बातचीत",
            titleTranslit = "Kaksha mein Baatcheet",
            titleTamil = "பள்ளி வகுப்பறையில் உரையாடல்",
            titleEnglish = "At School",
            a = "अध्यापिका", b = "छात्र", level = 2,
            lines = listOf(
                line("अध्यापिका", true, "सुप्रभात बच्चों! क्या सबने गृहकार्य पूरा किया?", "Suprabhaat bachchon! Kya sabne grihakaarya poora kiya?", "காலை வணக்கம் குழந்தைகளே! எல்லோரும் வீட்டுப்பாடம் முடித்துவிட்டீர்களா?", "Good morning children! Has everyone completed the homework?"),
                line("छात्र", false, "सुप्रभात अध्यापिका जी! जी हाँ, हमने पूरा कर लिया है।", "Suprabhaat adhyaapika jee! Jee haan, humne poora kar liya hai.", "காலை வணக்கம் ஆசிரியை! ஆம், நாங்கள் முடித்துவிட்டோம்.", "Good morning Teacher! Yes, we have completed it."),
                line("अध्यापिका", true, "बहुत बढ़िया! आज हम एक नई कहानी पढ़ेंगे।", "Bahut badhiya! Aaj hum ek nayi kahaani padhenge.", "மிக நன்று! இன்று நாம் ஒரு புதிய கதை படிப்போம்.", "Excellent! Today we will read a new story."),
                line("छात्र", false, "मैम, क्या मैं पहला अनुच्छेद पढ़ सकता हूँ?", "Ma'am, kya main pehla anuchhed padh sakta hoon?", "மேம், முதல் பத்தியை நான் படிக்கலாமா?", "Ma'am, may I read the first paragraph?")
            )
        ),
        conv(
            category = "Hospital",
            titleHindi = "अस्पताल में डॉक्टर से बात",
            titleTranslit = "Aspataal mein Doctor se Baat",
            titleTamil = "மருத்துவமனையில் மருத்துவரிடம் பேசுதல்",
            titleEnglish = "At the Hospital",
            a = "डॉक्टर", b = "मरीज़", level = 4,
            lines = listOf(
                line("डॉक्टर", true, "आइए, बैठिए। बताइए आपको क्या तकलीफ़ है?", "Aaiye, baithiye. Bataaiye aapko kya takleef hai?", "வாருங்கள், அமருங்கள். உங்களுக்கு என்ன உடல்நலக் குறைவு?", "Come in, please sit. Tell me what is troubling you?"),
                line("मरीज़", false, "डॉक्टर साहब, कल रात से मुझे हल्का बुखार और खाँसी है।", "Doctor saahab, kal raat se mujhe halka bukhaar aur khaansi hai.", "மருத்துவரே, நேற்று இரவிலிருந்து எனக்கு லேசான காய்ச்சலும் இருமலும் உள்ளது.", "Doctor, since last night I have had a mild fever and cough."),
                line("डॉक्टर", true, "घबराइए मत। मैं दवाई लिख रहा हूँ, तीन दिन आराम कीजिए।", "Ghabraaiye mat. Main dawaai likh raha hoon, teen din aaraam keejiye.", "கவலைப்பட வேண்டாம். நான் மருந்து எழுதுகிறேன், மூன்று நாட்கள் ஓய்வெடுங்கள்.", "Don't worry. I am prescribing medicine; take rest for three days."),
                line("मरीज़", false, "क्या मुझे गरम पानी पीना चाहिए?", "Kya mujhe garam paani peena chaahiye?", "நான் வெதுவெதுப்பான தண்ணீர் குடிக்க வேண்டுமா?", "Should I drink warm water?"),
                line("डॉक्टर", false, "जी हाँ, गुनगुना पानी पीजिए और समय पर दवाई लीजिए।", "Jee haan, gunguna paani peejiye aur samay par dawaai leejiye.", "ஆம், வெதுவெதுப்பான நீர் அருந்துங்கள், சரியான நேரத்தில் மருந்து சாப்பிடுங்கள்.", "Yes, drink warm water and take the medicine on time.")
            )
        ),
        conv(
            category = "Workplace",
            titleHindi = "कार्यालय में चर्चा",
            titleTranslit = "Kaaryaalay mein Charcha",
            titleTamil = "அலுவலக உரையாடல்",
            titleEnglish = "At the Workplace",
            a = "प्रबंधक", b = "सहकर्मी", level = 5,
            lines = listOf(
                line("प्रबंधक", true, "नमस्ते सुरेश जी, नई परियोजना की प्रगति कैसी है?", "Namaste Suresh jee, nayi pariyojana ki pragati kaisi hai?", "வணக்கம் சுரேஷ் அவர்களே, புதிய திட்டத்தின் முன்னேற்றம் எப்படி உள்ளது?", "Hello Suresh, how is the progress on the new project?"),
                line("सहकर्मी", false, "नमस्ते सर! लगभग अस्सी प्रतिशत कार्य पूरा हो चुका है।", "Namaste sir! Lagbhag assi pratishat kaarya poora ho chuka hai.", "வணக்கம் ஐயா! கிட்டத்தட்ட எண்பது சதவீதப் பணி முடிந்துவிட்டது.", "Hello Sir! Nearly eighty percent of the work is complete."),
                line("प्रबंधक", true, "यह सुनकर बहुत अच्छा लगा। क्या शुक्रवार तक रिपोर्ट तैयार हो जाएगी?", "Yah sunkar bahut achha laga. Kya Shukravaar tak report taiyaar ho jaayegi?", "இதைக் கேட்க மகிழ்ச்சியாக உள்ளது. வெள்ளிக்கிழமைக்குள் அறிக்கை தயாராகிவிடுமா?", "Great to hear that. Will the report be ready by Friday?"),
                line("सहकर्मी", false, "जी बिल्कुल, मैं गुरुवार शाम तक भेज दूँगा।", "Jee bilkul, main Guruvaar shaam tak bhej doonga.", "நிச்சயமாக, வியாழக்கிழமை மாலைக்குள் அனுப்பிவிடுவேன்.", "Yes definitely, I will send it by Thursday evening.")
            )
        ),
        conv(
            category = "Everyday",
            titleHindi = "पड़ोसी से बातचीत",
            titleTranslit = "Padosi se Baatcheet",
            titleTamil = "அண்டை வீட்டாருடன் இயல்பான பேச்சு",
            titleEnglish = "Everyday Neighborhood Chat",
            a = "लक्ष्मी", b = "सुनीता", level = 2,
            lines = listOf(
                line("लक्ष्मी", true, "नमस्ते दीदी! आज मौसम बहुत सुहावना है न?", "Namaste deedi! Aaj mausam bahut suhaavana hai na?", "வணக்கம் அக்கா! இன்று வானிலை மிகவும் இதமாக இருக்கிறது இல்லையா?", "Hello sister! Today's weather is very pleasant, isn't it?"),
                line("सुनीता", false, "हाँ लक्ष्मी, ठंडी हवा चल रही है। शाम को पार्क चलोगी?", "Haan Lakshmi, thandi hawa chal rahi hai. Shaam ko park chalogi?", "ஆமாம் லட்சுமி, குளிர்ந்த காற்று வீசுகிறது. மாலையில் பூங்காவுக்கு வருவாயா?", "Yes Lakshmi, a cool breeze is blowing. Will you come to the park in the evening?"),
                line("लक्ष्मी", true, "हाँ ज़रूर! पाँच बजे मिलते हैं।", "Haan zaroor! Paanch baje milte hain.", "கண்டிப்பாக! ஐந்து மணிக்குச் சந்திப்போம்.", "Yes surely! Let's meet at five o'clock.")
            )
        )
    )

    fun buildStories(): List<StoryEntity> = listOf(
        story(
            category = "Children's Story",
            titleHindi = "चतुर कौआ",
            titleTranslit = "Chatur Kauaa",
            titleTamil = "புத்திசாலி காகம்",
            titleEnglish = "The Clever Crow",
            level = 1,
            sentences = listOf(
                StorySentence("एक दिन एक कौआ बहुत प्यासा था।", "Ek din ek kauaa bahut pyaasa tha.", "ஒரு நாள் ஒரு காகம் மிகவும் தாகமாக இருந்தது.", "One day, a crow was very thirsty."),
                StorySentence("उसने बगीचे में एक घड़ा देखा।", "Usne bageeche mein ek ghada dekha.", "அது தோட்டத்தில் ஒரு குடத்தைப் பார்த்தது.", "It saw a pot in the garden."),
                StorySentence("घड़े में पानी बहुत नीचे था।", "Ghade mein paani bahut neeche tha.", "குடத்தில் தண்ணீர் மிகவும் அடியில் இருந்தது.", "The water in the pot was very low."),
                StorySentence("कौए ने छोटे-छोटे कंकड़ घड़े में डाले।", "Kaue ne chhote-chhote kankad ghade mein daale.", "காகம் சிறிய கற்களைக் குடத்தில் போட்டது.", "The crow dropped little pebbles into the pot."),
                StorySentence("पानी ऊपर आ गया और कौए ने खुशी से पानी पिया।", "Paani oopar aa gaya aur kaue ne khushi se paani piya.", "தண்ணீர் மேலே வந்தது, காகம் மகிழ்ச்சியுடன் நீர் அருந்தியது.", "The water rose up and the crow drank happily.")
            ),
            glossary = listOf(
                WordGloss("चतुर", "Chatur", "புத்திசாலி", "Clever"),
                WordGloss("कौआ", "Kauaa", "காகம்", "Crow"),
                WordGloss("प्यासा", "Pyaasa", "தாகமுள்ள", "Thirsty"),
                WordGloss("बगीचे", "Bageeche", "தோட்டத்தில்", "Garden"),
                WordGloss("घड़ा", "Ghada", "குடம்", "Pot"),
                WordGloss("पानी", "Paani", "தண்ணீர்", "Water"),
                WordGloss("नीचे", "Neeche", "கீழே / அடியில்", "Down / Low"),
                WordGloss("कंकड़", "Kankad", "சிறு கற்கள்", "Pebbles"),
                WordGloss("ऊपर", "Oopar", "மேலே", "Up"),
                WordGloss("खुशी", "Khushi", "மகிழ்ச்சி", "Happiness")
            ),
            moralTamil = "புத்திசாலித்தனமும் விடாமுயற்சியும் எந்தச் சிக்கலையும் தீர்க்கும்.",
            moralEnglish = "Where there is a will and clever thinking, there is always a way."
        ),
        story(
            category = "Beginner Passage",
            titleHindi = "मेरा सुंदर विद्यालय",
            titleTranslit = "Mera Sundar Vidyaalay",
            titleTamil = "என் அழகிய பள்ளி",
            titleEnglish = "My Beautiful School",
            level = 2,
            sentences = listOf(
                StorySentence("मेरा विद्यालय घर के पास है।", "Mera vidyaalay ghar ke paas hai.", "என் பள்ளி வீட்டின் அருகில் உள்ளது.", "My school is near my home."),
                StorySentence("यहाँ एक बड़ा खेल का मैदान और हरा बगीचा है।", "Yahaan ek bada khel ka maidaan aur hara bageecha hai.", "இங்கே பெரிய விளையாட்டு மைதானமும் பசுமையான தோட்டமும் உள்ளன.", "There is a big playground and a green garden here."),
                StorySentence("हमारे शिक्षक हमें प्यार से हिंदी, तमिल और गणित पढ़ाते हैं।", "Hamaare shikshak humein pyaar se Hindi, Tamil aur ganit padhaate hain.", "எங்கள் ஆசிரியர்கள் எங்களுக்கு அன்புடன் இந்தி, தமிழ் மற்றும் கணிதம் கற்பிக்கிறார்கள்.", "Our teachers lovingly teach us Hindi, Tamil, and mathematics."),
                StorySentence("मुझे अपने विद्यालय पर गर्व है।", "Mujhe apne vidyaalay par garv hai.", "என் பள்ளியைப் பற்றி எனக்குப் பெருமையாக உள்ளது.", "I am proud of my school.")
            ),
            glossary = listOf(
                WordGloss("विद्यालय", "Vidyaalay", "பள்ளி", "School"),
                WordGloss("पास", "Paas", "அருகில்", "Near"),
                WordGloss("मैदान", "Maidaan", "மைதானம்", "Playground/Field"),
                WordGloss("शिक्षक", "Shikshak", "ஆசிரியர்", "Teacher"),
                WordGloss("गणित", "Ganit", "கணிதம்", "Mathematics"),
                WordGloss("गर्व", "Garv", "பெருமை", "Pride")
            ),
            moralTamil = "பள்ளி என்பது அறிவையும் நற்பண்புகளையும் வளர்க்கும் கோயில்.",
            moralEnglish = "School is a place that nurtures knowledge, friendship, and good values."
        ),
        story(
            category = "Moral Story",
            titleHindi = "ईमानदार लकड़हारा",
            titleTranslit = "Eemaandaar Lakadhaara",
            titleTamil = "நேர்மையான விறகுவெட்டி",
            titleEnglish = "The Honest Woodcutter",
            level = 3,
            sentences = listOf(
                StorySentence("एक गाँव में एक ईमानदार लकड़हारा रहता था।", "Ek gaanv mein ek eemaandaar lakadhaara rehta tha.", "ஒரு கிராமத்தில் நேர்மையான விறகுவெட்டி ஒருவன் வசித்தான்.", "An honest woodcutter lived in a village."),
                StorySentence("एक दिन उसकी लोहे की कुल्हाड़ी नदी में गिर गई।", "Ek din uski lohe ki kulhaadi nadi mein gir gayi.", "ஒரு நாள் அவனுடைய இரும்புக் கோடாரி ஆற்றில் விழுந்துவிட்டது.", "One day, his iron axe fell into the river."),
                StorySentence("जल देवता ने पहले सोने की कुल्हाड़ी दिखाई, पर उसने मना कर दिया।", "Jal devta ne pehle sone ki kulhaadi dikhaayi, par usne mana kar diya.", "நீர் தேவதை முதலில் தங்கக் கோடாரியைக் காட்டியது, ஆனால் அவன் மறுத்துவிட்டான்.", "The water spirit first showed a golden axe, but he refused it."),
                StorySentence("जब उसकी असली लोहे की कुल्हाड़ी आई, तो वह खुश हो गया।", "Jab uski asli lohe ki kulhaadi aayi, to vah khush ho gaya.", "அவனுடைய உண்மையான இரும்புக் கோடாரி வந்தபோது அவன் மகிழ்ந்தான்.", "When his real iron axe appeared, he became joyful."),
                StorySentence("उसकी ईमानदारी से प्रसन्न होकर देवता ने उसे तीनों कुल्हाड़ियाँ दे दीं।", "Uski eemaandaari se prasanna hokar devta ne use teenon kulhaadiyaan de deen.", "அவனது நேர்மையைக் கண்டு மகிழ்ந்த தேவதை மூன்று கோடாரிகளையும் அவனுக்குப் பரிசளித்தது.", "Pleased by his honesty, the spirit gifted him all three axes.")
            ),
            glossary = listOf(
                WordGloss("ईमानदार", "Eemaandaar", "நேர்மையான", "Honest"),
                WordGloss("लकड़हारा", "Lakadhaara", "விறகுவெட்டி", "Woodcutter"),
                WordGloss("कुल्हाड़ी", "Kulhaadi", "கோடாரி", "Axe"),
                WordGloss("नदी", "Nadi", "ஆறு", "River"),
                WordGloss("सोने", "Sone", "தங்கம்", "Gold"),
                WordGloss("लोहे", "Lohe", "இரும்பு", "Iron"),
                WordGloss("असली", "Asli", "உண்மையான", "Real"),
                WordGloss("प्रसन्न", "Prasanna", "மகிழ்ச்சியடைந்த", "Pleased")
            ),
            moralTamil = "நேர்மையே எப்போதும் உயர்ந்த செல்வம்.",
            moralEnglish = "Honesty is always the best policy and brings lasting reward."
        ),
        story(
            category = "Short Poem",
            titleHindi = "तितली रानी",
            titleTranslit = "Titli Raani",
            titleTamil = "வண்ணத்துப்பூச்சி ராணி (கவிதை)",
            titleEnglish = "Queen Butterfly (Poem)",
            level = 1,
            sentences = listOf(
                StorySentence("तितली उड़ी बस पर चढ़ी,", "Titli udi bus par chadhi,", "வண்ணத்துப்பூச்சி பறந்து பேருந்தில் ஏறியது,", "The butterfly flew and hopped on a bus,"),
                StorySentence("सीट न मिली तो रोने लगी।", "Seat na mili to rone lagi.", "இருக்கை கிடைக்காததால் அழத் தொடங்கியது.", "When she found no seat, she began to cry."),
                StorySentence("ड्राइवर ने बोला आजा मेरे पास,", "Driver ne bola aajaa mere paas,", "ஓட்டுநர் 'என் அருகே வா' என்று அழைத்தார்,", "The driver called out, 'Come sit by me,'"),
                StorySentence("तितली बोली — हट बदमाश, मेरा घर है पास!", "Titli boli — hat badmaash, mera ghar hai paas!", "வண்ணத்துப்பூச்சி சிரித்து, 'என் வீடு இங்கே அருகில்தான்!' என்றது.", "The butterfly laughed, 'My home is right nearby!'")
            ),
            glossary = listOf(
                WordGloss("तितली", "Titli", "வண்ணத்துப்பூச்சி", "Butterfly"),
                WordGloss("उड़ी", "Udi", "பறந்தது", "Flew"),
                WordGloss("चढ़ी", "Chadhi", "ஏறியது", "Boarded/Climbed"),
                WordGloss("रोने", "Rone", "அழுதல்", "Crying"),
                WordGloss("पास", "Paas", "அருகில்", "Near"),
                WordGloss("घर", "Ghar", "வீடு", "Home")
            ),
            moralTamil = "குழந்தைகளுக்கான சந்தம் நிறைந்த மகிழ்ச்சியான இந்திப் பாடல்!",
            moralEnglish = "A beloved, rhythmic Hindi children's rhyme that builds effortless pronunciation!"
        ),
        story(
            category = "Everyday Reading",
            titleHindi = "बाज़ार की सैर",
            titleTranslit = "Baazaar ki Sair",
            titleTamil = "சந்தைக்கு ஒரு பயணம்",
            titleEnglish = "A Trip to the Market",
            level = 3,
            sentences = listOf(
                StorySentence("रविवार की सुबह मैं अपनी दादीजी के साथ बाज़ार गया।", "Ravivaar ki subah main apni daadeejee ke saath baazaar gaya.", "ஞாயிறு காலை நான் என் பாட்டியுடன் சந்தைக்குச் சென்றேன்.", "On Sunday morning, I went to the market with my grandmother."),
                StorySentence("बाज़ार में रंग-बिरंगे फल, फूल और खिलौने सजे थे।", "Baazaar mein rang-birange phal, phool aur khilaune saje the.", "சந்தையில் வண்ணமயமான பழங்கள், பூக்கள் மற்றும் பொம்மைகள் அழகாக அடுக்கப்பட்டிருந்தன.", "Colorful fruits, flowers, and toys were arranged in the market."),
                StorySentence("दादीजी ने ताज़ी सब्ज़ियाँ और मेरे लिए एक हिंदी कहानी की किताब खरीदी।", "Daadeejee ne taazi sabziyaan aur mere liye ek Hindi kahaani ki kitaab khareedi.", "பாட்டி புதிய காய்கறிகளையும் எனக்காக ஒரு இந்திக் கதைப் புத்தகத்தையும் வாங்கினார்.", "Grandmother bought fresh vegetables and a Hindi storybook for me."),
                StorySentence("हमने गरम समोसे खाए और हँसते-हँसते घर लौट आए।", "Humne garam samose khaaye aur hanste-hanste ghar laut aaye.", "நாங்கள் சூடான சமோசா சாப்பிட்டு சிரித்துக்கொண்டே வீடு திரும்பினோம்.", "We ate hot samosas and returned home laughing happily.")
            ),
            glossary = listOf(
                WordGloss("रविवार", "Ravivaar", "ஞாயிறு", "Sunday"),
                WordGloss("सैर", "Sair", "உலா / பயணம்", "Stroll / Trip"),
                WordGloss("रंग-बिरंगे", "Rang-birange", "வண்ணமயமான", "Colorful"),
                WordGloss("खिलौने", "Khilaune", "பொம்மைகள்", "Toys"),
                WordGloss("खरीदी", "Khareedi", "வாங்கினார்", "Bought"),
                WordGloss("लौट", "Laut", "திரும்புதல்", "Return")
            ),
            moralTamil = "பெரியவர்களுடன் நேரத்தைச் செலவிடுவது அழகிய நினைவுகளைத் தரும்.",
            moralEnglish = "Spending time with grandparents turns simple errands into cherished memories."
        ),
        story(
            category = "Advanced Passage",
            titleHindi = "भारत की विविधता में एकता",
            titleTranslit = "Bhaarat ki Vividhata mein Ekta",
            titleTamil = "இந்தியாவின் வேற்றுமையில் ஒற்றுமை",
            titleEnglish = "India's Unity in Diversity",
            level = 6,
            sentences = listOf(
                StorySentence("भारत एक विशाल और सांस्कृतिक रूप से समृद्ध देश है।", "Bhaarat ek vishaal aur saanskritik roop se samriddh desh hai.", "இந்தியா ஒரு பரந்த மற்றும் பண்பாட்டு வளம் நிறைந்த நாடு.", "India is a vast and culturally rich nation."),
                StorySentence("यहाँ तमिल, हिंदी, तेलुगु, मलयालम और बंगाली जैसी अनेक मधुर भाषाएँ बोली जाती हैं।", "Yahaan Tamil, Hindi, Telugu, Malayalam aur Bangaali jaisi anek madhur bhaashaayein boli jaati hain.", "இங்கே தமிழ், இந்தி, தெலுங்கு, மலையாளம் மற்றும் வங்காளம் போன்ற பல இனிய மொழிகள் பேசப்படுகின்றன.", "Many melodious languages like Tamil, Hindi, Telugu, Malayalam, and Bengali are spoken here."),
                StorySentence("नई भाषा सीखना हमारे दृष्टिकोण को व्यापक बनाता है और नए मित्र जोड़ता है।", "Nayi bhaasha seekhna hamaare drishtikon ko vyaapak banaata hai aur naye mitra jodta hai.", "புதிய மொழியைக் கற்பது நம் பார்வையை விரிவுபடுத்தி புதிய நண்பர்களை இணைக்கிறது.", "Learning a new language broadens our perspective and connects us with new friends."),
                StorySentence("भाषाएँ दीवारें नहीं, बल्कि दिलों को जोड़ने वाले सेतु हैं।", "Bhaashaayein deewaarein nahin, balki dilon ko jodne waale setu hain.", "மொழிகள் சுவர்கள் அல்ல; அவை இதயங்களை இணைக்கும் பாலங்கள்.", "Languages are not walls, but bridges that unite hearts.")
            ),
            glossary = listOf(
                WordGloss("विशाल", "Vishaal", "பரந்த", "Vast"),
                WordGloss("समृद्ध", "Samriddh", "வளமான", "Rich / Prosperous"),
                WordGloss("मधुर", "Madhur", "இனிமையான", "Sweet / Melodious"),
                WordGloss("दृष्टिकोण", "Drishtikon", "பார்வை / கண்ணோட்டம்", "Perspective"),
                WordGloss("व्यापक", "Vyaapak", "விரிவான", "Broad / Wide"),
                WordGloss("सेतु", "Setu", "பாலம்", "Bridge")
            ),
            moralTamil = "மொழிகள் மனிதர்களை இணைக்கும் அழகிய பாலங்கள்.",
            moralEnglish = "Every language we learn builds a bridge of empathy and friendship."
        )
    )

    private fun conv(
        category: String,
        titleHindi: String,
        titleTranslit: String,
        titleTamil: String,
        titleEnglish: String,
        a: String,
        b: String,
        level: Int,
        lines: List<DialogueLine>
    ) = ConversationEntity(
        category = category,
        titleHindi = titleHindi,
        titleTranslit = titleTranslit,
        titleTamil = titleTamil,
        titleEnglish = titleEnglish,
        speakerA = a,
        speakerB = b,
        levelNumber = level,
        linesJson = JsonContentHelper.encodeDialogueLines(lines)
    )

    private fun line(
        speaker: String,
        isFirst: Boolean,
        hindi: String,
        translit: String,
        tamil: String,
        english: String
    ) = DialogueLine(speaker, isFirst, hindi, translit, tamil, english)

    private fun story(
        category: String,
        titleHindi: String,
        titleTranslit: String,
        titleTamil: String,
        titleEnglish: String,
        level: Int,
        sentences: List<StorySentence>,
        glossary: List<WordGloss>,
        moralTamil: String,
        moralEnglish: String
    ) = StoryEntity(
        category = category,
        titleHindi = titleHindi,
        titleTranslit = titleTranslit,
        titleTamil = titleTamil,
        titleEnglish = titleEnglish,
        levelNumber = level,
        sentencesJson = JsonContentHelper.encodeStorySentences(sentences),
        glossaryJson = JsonContentHelper.encodeGlossary(glossary),
        moralTamil = moralTamil,
        moralEnglish = moralEnglish
    )
}
