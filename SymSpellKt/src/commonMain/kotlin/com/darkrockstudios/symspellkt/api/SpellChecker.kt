package com.darkrockstudios.symspellkt.api

import com.darkrockstudios.symspellkt.common.Composition
import com.darkrockstudios.symspellkt.common.SpellCheckSettings
import com.darkrockstudios.symspellkt.common.SuggestionItem
import com.darkrockstudios.symspellkt.common.Verbosity
import com.darkrockstudios.symspellkt.exception.SpellCheckException

/**
 * Abstract class for the Spell Correction
 */
abstract class SpellChecker(
	val dictionary: DictionaryHolder,
	protected val stringDistance: StringDistance,
	protected val spellCheckSettings: SpellCheckSettings,
) {
	/**
	 * Suggest corrections for a single word.
	 *
	 * @param word the word being checked.
	 * @param verbosity how many suggestions to return: closest, all within edit distance, or top.
	 * @param editDistance maximum edit distance between input and a suggestion.
	 * @return suggestions ordered by edit distance then frequency.
	 */
	@Throws(SpellCheckException::class)
	abstract fun lookup(
		word: String,
		verbosity: Verbosity = spellCheckSettings.verbosity,
		editDistance: Double = spellCheckSettings.maxEditDistance,
	): List<SuggestionItem>

	/**
	 * Suggest corrections for a multi-word string, splitting and merging words as needed.
	 *
	 * @param word the string being checked.
	 * @param editDistance maximum edit distance between input and a suggestion.
	 * @param tokenizeOnWhiteSpace whether to split the input on whitespace before correcting.
	 * @return the corrected phrase as a single suggestion.
	 */
	@Throws(SpellCheckException::class)
	abstract fun lookupCompound(
		word: String,
		editDistance: Double = spellCheckSettings.maxEditDistance,
		tokenizeOnWhiteSpace: Boolean = true,
	): List<SuggestionItem>

	/**
	 * Insert spaces into a string with no word boundaries, choosing the most probable segmentation.
	 *
	 * @param phrase the input string to segment.
	 * @param maxSegmentationWordLength maximum length of a segment considered.
	 * @param maxEditDistance maximum edit distance for correcting each segment.
	 * @return the chosen segmentation with its corrected form and probability.
	 */
	@Throws(SpellCheckException::class)
	abstract fun wordBreakSegmentation(
		phrase: String,
		maxSegmentationWordLength: Int = spellCheckSettings.prefixLength,
		maxEditDistance: Double = spellCheckSettings.maxEditDistance,
	): Composition

	/**
	 * Add or update a dictionary entry with an integer frequency.
	 *
	 * @return True if added as a new correctly spelled word, false otherwise.
	 */
	abstract fun createDictionaryEntry(word: String, frequency: Int): Boolean

	/**
	 * Add or update a dictionary entry with a fractional frequency.
	 *
	 * @return True if added as a new correctly spelled word, false otherwise.
	 */
	abstract fun createDictionaryEntry(word: String, frequency: Double): Boolean
}
