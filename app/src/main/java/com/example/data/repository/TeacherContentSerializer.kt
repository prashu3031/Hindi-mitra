package com.example.data.repository

import com.example.data.db.LessonEntity
import com.example.data.db.QuizQuestionEntity
import com.example.data.db.VocabItemEntity
import org.json.JSONArray
import org.json.JSONObject

data class ImportedTeacherBundle(
    val lessons: List<LessonEntity>,
    val vocab: List<VocabItemEntity>,
    val quizzes: List<QuizQuestionEntity>
)

object TeacherContentSerializer {

    fun exportToJson(
        lessons: List<LessonEntity>,
        vocab: List<VocabItemEntity>,
        quizzes: List<QuizQuestionEntity>
    ): String {
        val root = JSONObject()
        root.put("app", "Hindi Mitra")
        root.put("version", 1)

        val lessonArr = JSONArray()
        lessons.forEach { l ->
            lessonArr.put(JSONObject().apply {
                put("id", l.id)
                put("levelNumber", l.levelNumber)
                put("chapterOrder", l.chapterOrder)
                put("category", l.category)
                put("titleHindi", l.titleHindi)
                put("titleTranslit", l.titleTranslit)
                put("titleTamil", l.titleTamil)
                put("titleEnglish", l.titleEnglish)
                put("descriptionTamil", l.descriptionTamil)
                put("descriptionEnglish", l.descriptionEnglish)
                put("grammarNoteTamil", l.grammarNoteTamil)
                put("grammarNoteEnglish", l.grammarNoteEnglish)
                put("isPublished", l.isPublished)
                put("audioUri", l.audioUri)
            })
        }
        root.put("lessons", lessonArr)

        val vocabArr = JSONArray()
        vocab.forEach { v ->
            vocabArr.put(JSONObject().apply {
                put("lessonId", v.lessonId)
                put("levelNumber", v.levelNumber)
                put("category", v.category)
                put("hindi", v.hindi)
                put("transliteration", v.transliteration)
                put("tamil", v.tamil)
                put("english", v.english)
                put("exampleHindi", v.exampleHindi)
                put("exampleTranslit", v.exampleTranslit)
                put("exampleTamil", v.exampleTamil)
                put("exampleEnglish", v.exampleEnglish)
                put("wordBreakdown", v.wordBreakdown)
                put("grammarTipTamil", v.grammarTipTamil)
                put("grammarTipEnglish", v.grammarTipEnglish)
                put("audioUri", v.audioUri)
            })
        }
        root.put("vocabulary", vocabArr)

        val quizArr = JSONArray()
        quizzes.forEach { q ->
            quizArr.put(JSONObject().apply {
                put("lessonId", q.lessonId)
                put("levelNumber", q.levelNumber)
                put("questionType", q.questionType)
                put("promptHindi", q.promptHindi)
                put("promptTranslit", q.promptTranslit)
                put("promptTamil", q.promptTamil)
                put("promptEnglish", q.promptEnglish)
                put("optionsPipe", q.optionsPipe)
                put("correctAnswer", q.correctAnswer)
                put("explanationTamil", q.explanationTamil)
                put("explanationEnglish", q.explanationEnglish)
            })
        }
        root.put("quizzes", quizArr)
        return root.toString(2)
    }

    fun importFromJson(jsonText: String): ImportedTeacherBundle {
        val root = JSONObject(jsonText)
        val lessons = mutableListOf<LessonEntity>()
        val vocab = mutableListOf<VocabItemEntity>()
        val quizzes = mutableListOf<QuizQuestionEntity>()

        root.optJSONArray("lessons")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                lessons.add(
                    LessonEntity(
                        levelNumber = o.optInt("levelNumber", 1).coerceIn(1, 6),
                        chapterOrder = o.optInt("chapterOrder", 99),
                        category = o.optString("category", "Teacher Lesson"),
                        titleHindi = o.optString("titleHindi", "नया पाठ"),
                        titleTranslit = o.optString("titleTranslit", "Naya Paath"),
                        titleTamil = o.optString("titleTamil", "புதிய பாடம்"),
                        titleEnglish = o.optString("titleEnglish", "New Lesson"),
                        descriptionTamil = o.optString("descriptionTamil", ""),
                        descriptionEnglish = o.optString("descriptionEnglish", ""),
                        grammarNoteTamil = o.optString("grammarNoteTamil", ""),
                        grammarNoteEnglish = o.optString("grammarNoteEnglish", ""),
                        isTeacherCreated = true,
                        isPublished = o.optBoolean("isPublished", true),
                        audioUri = o.optString("audioUri", "")
                    )
                )
            }
        }

        root.optJSONArray("vocabulary")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val hindi = o.optString("hindi").trim()
                if (hindi.isNotEmpty()) {
                    vocab.add(
                        VocabItemEntity(
                            lessonId = o.optLong("lessonId", 1L),
                            levelNumber = o.optInt("levelNumber", 1).coerceIn(1, 6),
                            category = o.optString("category", "Teacher Vocabulary"),
                            hindi = hindi,
                            transliteration = o.optString("transliteration", ""),
                            tamil = o.optString("tamil", ""),
                            english = o.optString("english", ""),
                            exampleHindi = o.optString("exampleHindi", ""),
                            exampleTranslit = o.optString("exampleTranslit", ""),
                            exampleTamil = o.optString("exampleTamil", ""),
                            exampleEnglish = o.optString("exampleEnglish", ""),
                            wordBreakdown = o.optString("wordBreakdown", ""),
                            grammarTipTamil = o.optString("grammarTipTamil", ""),
                            grammarTipEnglish = o.optString("grammarTipEnglish", ""),
                            isTeacherCreated = true,
                            audioUri = o.optString("audioUri", "")
                        )
                    )
                }
            }
        }

        root.optJSONArray("quizzes")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val answer = o.optString("correctAnswer").trim()
                if (answer.isNotEmpty()) {
                    quizzes.add(
                        QuizQuestionEntity(
                            lessonId = o.optLong("lessonId", 1L),
                            levelNumber = o.optInt("levelNumber", 1).coerceIn(1, 6),
                            questionType = o.optString("questionType", "MCQ"),
                            promptHindi = o.optString("promptHindi", ""),
                            promptTranslit = o.optString("promptTranslit", ""),
                            promptTamil = o.optString("promptTamil", ""),
                            promptEnglish = o.optString("promptEnglish", ""),
                            optionsPipe = o.optString("optionsPipe", answer),
                            correctAnswer = answer,
                            explanationTamil = o.optString("explanationTamil", ""),
                            explanationEnglish = o.optString("explanationEnglish", ""),
                            isTeacherCreated = true
                        )
                    )
                }
            }
        }
        return ImportedTeacherBundle(lessons, vocab, quizzes)
    }

    fun exportVocabToCsv(vocab: List<VocabItemEntity>): String {
        val sb = StringBuilder()
        sb.appendLine("level,category,hindi,transliteration,tamil,english,exampleHindi,exampleTamil,exampleEnglish")
        vocab.forEach { v ->
            sb.appendLine(
                listOf(
                    v.levelNumber.toString(),
                    v.category,
                    v.hindi,
                    v.transliteration,
                    v.tamil,
                    v.english,
                    v.exampleHindi,
                    v.exampleTamil,
                    v.exampleEnglish
                ).joinToString(",") { escapeCsv(it) }
            )
        }
        return sb.toString()
    }

    fun importVocabFromCsv(csvText: String, defaultLessonId: Long): List<VocabItemEntity> {
        val lines = csvText.lines().filter { it.isNotBlank() }
        if (lines.isEmpty()) return emptyList()
        val startIndex = if (lines.first().lowercase().contains("hindi")) 1 else 0
        val result = mutableListOf<VocabItemEntity>()
        for (i in startIndex until lines.size) {
            val cols = parseCsvRow(lines[i])
            if (cols.size >= 6 && cols[2].isNotBlank()) {
                result.add(
                    VocabItemEntity(
                        lessonId = defaultLessonId,
                        levelNumber = cols[0].trim().toIntOrNull()?.coerceIn(1, 6) ?: 1,
                        category = cols[1].trim().ifEmpty { "Imported" },
                        hindi = cols[2].trim(),
                        transliteration = cols[3].trim(),
                        tamil = cols[4].trim(),
                        english = cols[5].trim(),
                        exampleHindi = cols.getOrElse(6) { "" }.trim(),
                        exampleTranslit = "",
                        exampleTamil = cols.getOrElse(7) { "" }.trim(),
                        exampleEnglish = cols.getOrElse(8) { "" }.trim(),
                        isTeacherCreated = true
                    )
                )
            }
        }
        return result
    }

    private fun escapeCsv(field: String): String {
        val clean = field.replace("\n", " ").replace("\r", " ")
        return if (clean.contains(",") || clean.contains("\"")) {
            "\"${clean.replace("\"", "\"\"")}\""
        } else clean
    }

    private fun parseCsvRow(line: String): List<String> {
        val cols = mutableListOf<String>()
        val cur = StringBuilder()
        var inQuotes = false
        var i = 0
        while (i < line.length) {
            val c = line[i]
            when {
                c == '"' && inQuotes && i + 1 < line.length && line[i + 1] == '"' -> {
                    cur.append('"')
                    i++
                }
                c == '"' -> inQuotes = !inQuotes
                c == ',' && !inQuotes -> {
                    cols.add(cur.toString())
                    cur.clear()
                }
                else -> cur.append(c)
            }
            i++
        }
        cols.add(cur.toString())
        return cols
    }
}
