package com.example.lib

class Article(
    val author: String,
    val title: String) {
    override fun toString(): String {
        return "Article: Author ${author}, Title ${title}"
    }
}

