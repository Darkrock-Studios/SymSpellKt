package com.darkrockstudios.symspellkt.api

/**
 * Hashes bytes or strings to a long, used to key dictionary deletes.
 */
interface HashFunction {
	/**
	 * Return the hash of the bytes as long.
	 *
	 * @param bytes the bytes to be hashed
	 * @return the generated hash value
	 */
	fun hash(bytes: ByteArray?): Long?


	/**
	 * Return the hash of the bytes as long.
	 *
	 * @param data the String to be hashed
	 * @return the generated  hash value
	 */
	fun hash(data: String?): Long?
}
