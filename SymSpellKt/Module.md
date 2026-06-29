# Module SymSpellKt

A Kotlin Multiplatform port of the [SymSpell](https://github.com/wolfgarbe/symspell) symmetric-delete
spelling-correction algorithm — fast fuzzy lookup, compound (multi-word) correction, and word-break
segmentation, with an optional bigram dictionary for context-aware suggestions.

## Try it live

A Compose-web demo runs in the browser at
[**darkrock-studios.github.io/SymSpellKt**](https://darkrock-studios.github.io/SymSpellKt/).

## Build a spell checker

Wire a `SpellChecker` from its three pieces — settings, a string-distance metric, and a dictionary:

```kotlin
val settings = SpellCheckSettings()                                   // sensible defaults
val dictionary = InMemoryDictionaryHolder(settings, Murmur3HashFunction())
val symSpell = SymSpell(settings, DamerauLevenshteinDistance(), dictionary)
```

## Load a frequency dictionary

The dictionary drives suggestions. Load a standard plain-text unigram file (and, optionally, a bigram
file to enable context-aware compound correction). These are `suspend` functions:

```kotlin
dictionary.loadUnigramTxtFile(unigramText)   // "word frequency" per line
dictionary.loadBigramTxtFile(bigramText)     // optional: "word1 word2 frequency"
```

For a smaller, faster-loading binary dictionary, use the `.fdic` format via the **SymSpellKtFdic**
add-on module instead of plain text.

## Look up corrections

```kotlin
// Single word — Verbosity controls how many results come back.
val suggestions = symSpell.lookup("mispell", Verbosity.Closest)
println(suggestions.firstOrNull()?.term)

// Was it already correct? (a single suggestion equal to the input)
val ok = suggestions.spellingIsCorrect("mispell")

// Whole phrase: split/merge words to the most likely correction.
val phrase = symSpell.lookupCompound("the quick brwn fox").firstOrNull()?.term

// Segment a run-together string into words.
val segmented = symSpell.wordBreakSegmentation("thequickbrownfox").segmentedString
```

`Verbosity` is `Top` (best match only), `Closest` (all best-distance matches), or `All`.

# Package com.darkrockstudios.symspellkt.api

The core contracts: the `SpellChecker` base class, the `DictionaryHolder` interface and its plain-text
loading extensions, and the `StringDistance` / `HashFunction` strategy interfaces.

# Package com.darkrockstudios.symspellkt.impl

Ready-to-use implementations: `SymSpell` (the spell checker) and `InMemoryDictionaryHolder` (the
default dictionary).

# Package com.darkrockstudios.symspellkt.common

Shared types and helpers: `SuggestionItem`, `Composition`, `SpellCheckSettings`, `Verbosity`,
`DictionaryItem`, `DamerauLevenshteinDistance`, `Murmur3HashFunction`, and the `spellingIsCorrect`
helpers.

# Package com.darkrockstudios.symspellkt.exception

`SpellCheckException` and its `SpellCheckExceptionCode`s.
