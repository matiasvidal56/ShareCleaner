package com.mat.dev.sharecleaner

/**
 * Finds URLs inside shared text and cleans each one while preserving the
 * surrounding message. The cleaning function is injected so this logic can be
 * unit-tested without Android or UrlCleanerEngine initialization.
 */
object SharedTextCleaner {

    private val urlRegex = Regex("""https?://[^\s<>"']+""", RegexOption.IGNORE_CASE)
    private val trailingPunctuation = setOf('.', ',', ';', ':', '!', '?')

    fun clean(text: String, cleanUrl: (String) -> String): String {
        return urlRegex.replace(text) { match ->
            val raw = match.value
            val suffix = trailingSuffix(raw)
            val url = raw.dropLast(suffix.length)
            cleanUrl(url) + suffix
        }
    }

    private fun trailingSuffix(rawUrl: String): String {
        var end = rawUrl.length
        while (end > 0) {
            val char = rawUrl[end - 1]
            when {
                char in trailingPunctuation -> end--
                char == ')' && rawUrl.count { it == '(' } < rawUrl.count { it == ')' } -> end--
                char == ']' && rawUrl.count { it == '[' } < rawUrl.count { it == ']' } -> end--
                char == '}' && rawUrl.count { it == '{' } < rawUrl.count { it == '}' } -> end--
                else -> break
            }
        }
        return rawUrl.substring(end)
    }
}
