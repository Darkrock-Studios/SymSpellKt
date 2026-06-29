package com.darkrockstudios.fdic

/** On-disk constants and header helpers for the `.fdic` file format. */
object FrequencyDictionaryFileFormat {
	/** Magic word identifying a `.fdic` file, written as the first bytes of the header. */
	const val MAGIC_WORD = 0x0F0D010C

	/** Current `.fdic` format version. */
	const val FORMAT_VERSION: Byte = 0x01

	/** Size in bytes of the magic word field. */
	const val MAGIC_WORD_SIZE = 4L

	/** Size in bytes of the format version field. */
	const val FORMAT_VERSION_SIZE = 1L

	/** Total size in bytes of the uncompressed header preceding the compressed payload. */
	const val UNCOMPRESSED_HEADER_SIZE: Long = MAGIC_WORD_SIZE + FORMAT_VERSION_SIZE

	/** Returns the magic word encoded as bytes for the file header. */
	fun magicWordBytes(): ByteArray = MAGIC_WORD.toByteArray()

	/** Returns the current format version encoded as bytes for the file header. */
	fun formatVersion(): ByteArray {
		val array = ByteArray(1)
		array[0] = FORMAT_VERSION
		return array
	}
}