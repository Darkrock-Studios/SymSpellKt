package com.darkrockstudios.fdic

/** Reads and writes [FrequencyDictionary] data in the `.fdic` file format. */
expect object FrequencyDictionaryIO {
	/** Encodes [dictionary] and writes it to the file at [path], overwriting any existing file. */
	suspend fun writeFdic(dictionary: FrequencyDictionary, path: String)

	/**
	 * Reads and decodes the `.fdic` file at [path].
	 *
	 * @return the decoded dictionary.
	 * @throws FdicFormatException if the file is malformed or its format is unsupported.
	 * @throws FdicValidationException if the decoded data fails validation.
	 */
	suspend fun readFdic(path: String): FrequencyDictionary

	/**
	 * Decodes `.fdic` data from [bytes].
	 *
	 * @return the decoded dictionary.
	 * @throws FdicFormatException if the data is malformed or its format is unsupported.
	 * @throws FdicValidationException if the decoded data fails validation.
	 */
	suspend fun readFdic(bytes: ByteArray): FrequencyDictionary
}