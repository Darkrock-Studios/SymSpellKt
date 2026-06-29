package com.darkrockstudios.symspellkt.api

import com.darkrockstudios.symspellkt.impl.loadBiGramLine
import com.darkrockstudios.symspellkt.impl.loadUniGramLine

/**
 * Load unigram entries from text, one `term frequency` pair per line.
 */
suspend fun DictionaryHolder.loadUnigramTxtFile(dictionaryContents: String) {
	dictionaryContents
		.lineSequence()
		.forEachAsync { line ->
			loadUniGramLine(line)
		}
}

/**
 * Load unigram entries from UTF-8 encoded text bytes.
 */
suspend fun DictionaryHolder.loadUnigramTxtFile(byteArray: ByteArray) {
	loadUnigramTxtFile(byteArray.decodeToString())
}

/**
 * Load bigram entries from text, one `word1 word2 frequency` line at a time.
 */
suspend fun DictionaryHolder.loadBigramTxtFile(dictionaryContents: String) {
	dictionaryContents
		.lineSequence()
		.forEachAsync { line ->
			loadBiGramLine(line)
		}
}

/**
 * Load bigram entries from UTF-8 encoded text bytes.
 */
suspend fun DictionaryHolder.loadBigramTxtFile(byteArray: ByteArray) {
	loadBigramTxtFile(byteArray.decodeToString())
}

/**
 * This is here so we can yield, without this
 * WASM builds were deadlocking the UI thread.
 */
suspend fun <T> Sequence<T>.forEachAsync(
	action: suspend (T) -> Unit
) {
	for (item in this) {
		action(item)
	}
}
