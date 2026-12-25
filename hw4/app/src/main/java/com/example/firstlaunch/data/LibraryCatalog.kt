package com.example.firstlaunch.data

import android.content.Context
import androidx.annotation.StringRes
import com.example.firstlaunch.R
import com.example.firstlaunch.domain.Book
import java.time.LocalDate

object LibraryCatalog {

    fun load(context: Context): List<Book> = entries.map { entry ->
        Book(
            id = entry.id,
            title = context.getString(entry.titleRes),
            publishedOn = entry.publishedOn,
        )
    }

    private data class Entry(
        val id: Int,
        @StringRes val titleRes: Int,
        val publishedOn: LocalDate,
    )

    private val entries = listOf(
        Entry(1, R.string.book_1, LocalDate.of(1966, 11, 1)),
        Entry(2, R.string.book_2, LocalDate.of(1866, 1, 1)),
        Entry(3, R.string.book_3, LocalDate.of(1869, 1, 1)),
        Entry(4, R.string.book_4, LocalDate.of(1833, 3, 20)),
        Entry(5, R.string.book_5, LocalDate.of(1842, 5, 21)),
        Entry(6, R.string.book_6, LocalDate.of(1862, 3, 1)),
        Entry(7, R.string.book_7, LocalDate.of(1878, 1, 1)),
        Entry(8, R.string.book_8, LocalDate.of(1940, 1, 1)),
        Entry(9, R.string.book_9, LocalDate.of(1957, 11, 23)),
        Entry(10, R.string.book_10, LocalDate.of(1968, 1, 1)),
        Entry(11, R.string.book_11, LocalDate.of(1928, 1, 1)),
        Entry(12, R.string.book_12, LocalDate.of(1931, 1, 1)),
        Entry(13, R.string.book_13, LocalDate.of(1969, 6, 1)),
        Entry(14, R.string.book_14, LocalDate.of(1967, 5, 30)),
        Entry(15, R.string.book_15, LocalDate.of(1943, 4, 6)),
        Entry(16, R.string.book_16, LocalDate.of(1997, 6, 26)),
        Entry(17, R.string.book_17, LocalDate.of(1954, 7, 29)),
        Entry(18, R.string.book_18, LocalDate.of(1960, 7, 11)),
        Entry(19, R.string.book_19, LocalDate.of(1880, 1, 1)),
        Entry(20, R.string.book_20, LocalDate.of(1840, 1, 1)),
    )
}
