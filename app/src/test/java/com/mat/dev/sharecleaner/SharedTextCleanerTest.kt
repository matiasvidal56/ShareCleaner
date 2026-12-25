package com.mat.dev.sharecleaner

import org.junit.Assert.assertEquals
import org.junit.Test

class SharedTextCleanerTest {

    @Test
    fun cleansUrlInsideMessageAndPreservesText() {
        val input = "Look at this https://www.instagram.com/reel/ABC/?igsh=xyz please"
        val output = SharedTextCleaner.clean(input) { "https://www.instagram.com/reel/ABC/" }
        assertEquals("Look at this https://www.instagram.com/reel/ABC/ please", output)
    }

    @Test
    fun cleansMultipleUrls() {
        val input = "https://example.com/?utm_source=x and https://example.org/?fbclid=y"
        val output = SharedTextCleaner.clean(input) { url -> url.substringBefore('?') }
        assertEquals("https://example.com/ and https://example.org/", output)
    }

    @Test
    fun preservesTrailingSentencePunctuation() {
        val input = "Check this (https://example.com/?utm_source=x)."
        val output = SharedTextCleaner.clean(input) { "https://example.com/" }
        assertEquals("Check this (https://example.com/).", output)
    }

    @Test
    fun textWithoutUrlIsUnchanged() {
        val input = "No link here"
        assertEquals(input, SharedTextCleaner.clean(input) { "changed" })
    }
}
