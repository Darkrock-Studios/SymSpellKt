package com.darkrockstudios.fdic

/** Base type for all errors raised while reading or writing `.fdic` files. */
sealed class FdicException(msg: String) : Exception(msg)

/** Thrown when a `.fdic` file is malformed or has an unsupported format. */
class FdicFormatException(msg: String) : FdicException(msg)

/** Thrown when a dictionary's header fields fail validation. */
class FdicValidationException(msg: String) : FdicException(msg)