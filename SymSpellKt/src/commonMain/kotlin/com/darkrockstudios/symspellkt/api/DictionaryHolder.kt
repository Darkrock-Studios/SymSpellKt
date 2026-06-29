package com.darkrockstudios.symspellkt.api

import com.darkrockstudios.symspellkt.common.DictionaryItem
import com.darkrockstudios.symspellkt.exception.SpellCheckException

/**
 * Interface to contain the dictionary
 */
interface DictionaryHolder {
	/**
	 * Add or update an entry, generating its deletes for spell-check lookups.
	 *
	 * @return True if the term was added as a new correctly spelled word, false if it was added as a
	 * below-threshold word or merely updated an existing entry.
	 */
	@Throws(SpellCheckException::class)
	fun addItem(dictionaryItem: DictionaryItem): Boolean

	/**
	 * Frequency of a unigram term, or null if it is not in the dictionary.
	 */
	@Throws(SpellCheckException::class)
	fun getItemFrequency(term: String): Double?

	/**
	 * Frequency of a bigram term, or null if it is not in the dictionary.
	 */
	@Throws(SpellCheckException::class)
	fun getItemFrequencyBiGram(term: String): Double?

	/**
	 * Terms whose deletes hash to [key], or null if there are none.
	 */
	@Throws(SpellCheckException::class)
	fun getDeletes(key: String): ArrayList<String>?

	/**
	 * Number of correctly spelled unigram words in the dictionary.
	 */
	val wordCount: Int

	/**
	 * Remove all dictionary entries.
	 */
	@Throws(SpellCheckException::class)
	fun clear(): Boolean

	/**
	 * Map [key] to a fixed correction, bypassing the spell-check lookup.
	 */
	fun addExclusionItem(key: String, value: String)

	/**
	 * Add multiple exclusion entries mapping keys to fixed corrections.
	 */
	fun addExclusionItems(values: Map<String, String>)

	/**
	 * Fixed correction for [key], or null if it is not excluded.
	 */
	fun getExclusionItem(key: String): String?
}
