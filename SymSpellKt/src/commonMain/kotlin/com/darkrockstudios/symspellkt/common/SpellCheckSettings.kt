package com.darkrockstudios.symspellkt.common

/**
 * SpellCheckSetting contains all the setting used by [com.darkrockstudios.symspellkt.api.SpellChecker]
 *
 * @property verbosity how many suggestions a lookup returns (default [Verbosity.Closest]).
 * @property topK limit on the number of suggestions returned.
 * @property lowerCaseTerms whether terms are lowercased before indexing and lookup.
 * @property maxEditDistance maximum edit distance used for lookups.
 * @property prefixLength length of word prefixes used when generating deletes.
 * @property countThreshold minimum frequency for a word to be considered a correct spelling.
 * @property maxLength longest term length seen; grown automatically as words are added.
 * @property bigramCountMin smallest bigram frequency seen; tracked automatically.
 * @property ignoreUnknown keep the original word in the result set when no suggestions are found.
 * @property editFactor factor used to derive a word's max possible edit distance from its length.
 * @property doKeySplit whether multi-word keys are split and stored as bigrams.
 * @property keySplitRegex regex used to split keys into words.
 */
data class SpellCheckSettings(
	val verbosity: Verbosity = Verbosity.Closest,

	val topK: Int = 10,

	val lowerCaseTerms: Boolean = true,

	val maxEditDistance: Double = 2.0,

	val prefixLength: Int = 7,

	val countThreshold: Long = 1,

	var maxLength: Int = Int.MAX_VALUE,

	var bigramCountMin: Double = Double.MAX_VALUE,

	val ignoreUnknown: Boolean = true,

	val editFactor: Double = 0.3,

	val doKeySplit: Boolean = true,

	val keySplitRegex: Regex = "\\s+".toRegex(),
)
