package com.darkrockstudios.symspellkt.exception

/**
 * Error codes for [SpellCheckException], each carrying a default message.
 */
enum class SpellCheckExceptionCode(val message: String) {
	/** Failure during a spelling lookup. */
	LOOKUP_ERROR("Exception occured while looking up the term"),

	/** Failure while indexing a term into the dictionary. */
	INDEX_ERROR("Exception occured while indexing  the term"),

	/** Failure while deleting a term. */
	DELETE_ERROR("Exception occured while deleting up the term"),

	/** Failure while dumping the dictionary. */
	DUMP_ERROR("Exception occured while dumping up the term")
}
