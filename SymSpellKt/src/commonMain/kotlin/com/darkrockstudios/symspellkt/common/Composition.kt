package com.darkrockstudios.symspellkt.common

/**
 * Result of word-break segmentation.
 *
 * @property segmentedString the input split into space-separated words.
 * @property correctedString the segmented words after spelling correction.
 * @property distanceSum total edit distance across all corrected segments.
 * @property logProbSum sum of log probabilities of the chosen segmentation.
 */
data class Composition(
	var segmentedString: String? = null,
	var correctedString: String? = null,
	var distanceSum: Double = 0.0,
	var logProbSum: Double = 0.0,
)
