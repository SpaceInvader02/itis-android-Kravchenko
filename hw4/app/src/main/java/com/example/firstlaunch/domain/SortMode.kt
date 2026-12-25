package com.example.firstlaunch.domain

enum class SortMode {
    ALPHABETICAL,
    ID,
    DATE_DESC,

    ;

    companion object {
        val DEFAULT: SortMode = ALPHABETICAL

        fun fromName(name: String?): SortMode = entries.firstOrNull { it.name == name } ?: DEFAULT
    }
}
