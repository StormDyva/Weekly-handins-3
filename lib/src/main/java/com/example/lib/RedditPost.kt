package com.example.lib

import java.time.LocalDate

class RedditPost(
                 private var author: String,
                 private var title: String) {
    private val date: LocalDate = LocalDate.now()
    private var balance: Int = 1

    fun getDate(): LocalDate = date
    fun getAuthor(): String = author
    fun getTitle(): String = title
    fun getBalance(): Int = balance

    fun setAuthor(newAuthor: String) {author = newAuthor}
    fun setTitle(newTitle: String) {title = newTitle}

    fun upvote(){balance += 1}
    fun downvote(){balance -= 1}

    fun sortByVotes() {

    }
}