package com.example.firstlaunch.domain

import java.text.Collator
import java.util.Locale

object BookSorter {

    fun sort(
        books: List<Book>,
        mode: SortMode,
        locale: Locale = Locale.forLanguageTag("ru"),
    ): List<Book> = when (mode) {
        SortMode.ALPHABETICAL -> {
            val collator = Collator.getInstance(locale)
            books.sortedWith(
                Comparator<Book> { first, second -> collator.compare(first.title, second.title) }
                    .thenBy { it.id },
            )
        }

        SortMode.ID -> books.sortedBy { it.id }
        SortMode.DATE_DESC -> books.sortedWith(
            compareByDescending<Book> { it.publishedOn }.thenBy { it.id },
        )
    }
}
