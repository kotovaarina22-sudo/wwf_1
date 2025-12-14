import java.io.File
import java.io.FileNotFoundException
import java.io.IOException

class TextAnalyzer(private val filePath: String) {
    private val words: List<String>

    init {
        val file = File(filePath)
        if (!file.exists()) {
            throw FileNotFoundException("Файл не найден: $filePath")
        }
        if (!file.isFile) {
            throw IllegalArgumentException("Указанный путь '$filePath' не является файлом.")
        }

        try {
            words = file.readText()
                .split("\\s+".toRegex())
                .map { it.trim() }
                .filter { it.isNotEmpty() }
                .map { it.lowercase() }
        } catch (e: IOException) {
            throw RuntimeException("Не удалось прочитать файл '$filePath'", e)
        }
    }

    fun getTotalWordCount(): Int = words.size

    fun getUniqueWordCount(): Int = words.distinct().size

    fun getMostFrequentWord(): String? {
        if (words.isEmpty()) return null

        val counts = words.groupingBy { it }.eachCount()
        val maxCount = counts.values.maxOrNull() ?: 0

        return counts
            .filter { it.value == maxCount }
            .keys
            .minOrNull()
    }

    fun getAverageWordLength(): Double {
        return if (words.isEmpty()) {
            0.0
        } else {
            words.sumOf { it.length }.toDouble() / words.size
        }
    }
}
fun main() {
    val filePath = "input.txt"

    try {
        val analyzer = TextAnalyzer(filePath)

        println("Анализ текстового файла: $filePath")
        println("Всего слов: ${analyzer.getTotalWordCount()}")
        println("Уникальных слов: ${analyzer.getUniqueWordCount()}")
        println("Самое частое слово: ${analyzer.getMostFrequentWord() ?: "—"}")
        println("Средняя длина слова: %.2f".format(analyzer.getAverageWordLength()))
    } catch (e: Exception) {
        System.err.println("Ошибка: ${e.message}")
        e.printStackTrace()
    }
}