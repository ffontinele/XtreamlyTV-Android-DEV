package com.xtreamlytv.androidtv.ui

import com.xtreamlytv.androidtv.model.CatalogItem
import java.text.Normalizer
import java.util.concurrent.ConcurrentHashMap

private val MARKS = Regex("\\p{M}+")
private val searchCache = ConcurrentHashMap<CatalogItem, String>()

fun foldText(value: String?): String {
    val s = value ?: return ""
    return MARKS.replace(Normalizer.normalize(s, Normalizer.Form.NFD), "").lowercase()
}

fun CatalogItem.searchText(): String = searchCache.getOrPut(this) {
    foldText(listOfNotNull(name, plot, genre, cast, director).joinToString(" "))
}
