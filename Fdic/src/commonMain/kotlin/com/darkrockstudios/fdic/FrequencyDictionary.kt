package com.darkrockstudios.fdic

import com.darkrockstudios.fdic.FrequencyDictionaryFileFormat.FORMAT_VERSION

/**
 * An in-memory frequency dictionary as decoded from a `.fdic` file.
 *
 * @property formatVersion The `.fdic` format version the data conforms to.
 * @property ngrams The ngram size of the terms: 1 for unigrams, 2 for bigrams.
 * @property locale The locale the dictionary applies to.
 * @property termCount The number of terms the dictionary is expected to contain.
 * @property terms The terms mapped to their frequencies.
 */
data class FrequencyDictionary(
	val formatVersion: Int = FORMAT_VERSION.toInt(),
	val ngrams: Int,
	val locale: String,
	val termCount: Int,
	val terms: MutableMap<String, Long> = mutableMapOf<String, Long>()
) {
	/** Returns the human-readable name of the ngram size: "Unigram" or "Bigram". */
	fun getNgramName(): String {
		return when (ngrams) {
			1 -> "Unigram"
			2 -> "Bigram"
			else -> error("Illegal ngram count: $ngrams")
		}
	}

	/**
	 * Validates the header fields.
	 *
	 * @throws FdicValidationException if the ngram size, locale, or term count is out of range.
	 */
	fun validate() {
		when {
			(ngrams != 1 && ngrams != 2) -> throw FdicValidationException("Invalid ngram size: $ngrams")
			(locale.isBlank() || locale.length > 32) -> throw FdicValidationException("Invalid locale length: $locale")
			termCount < 1 -> throw FdicValidationException("Invalid term count: $termCount")
		}
	}
}
