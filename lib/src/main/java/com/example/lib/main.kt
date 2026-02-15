package com.example.lib

fun main() {

    val post1 = RedditPost("StormXD47","My take")
    val post2 = RedditPost("MogensXLund420", "Min dårlige oplevelse")

    post1.upvote()
    post1.upvote()
    post1.downvote()
    post2.downvote()
    post2.downvote()
    post2.downvote()
    post2.downvote()

    println("Post by ${post1.getAuthor()} Date: ${post1.getDate()} Title: ${post1.getTitle()} Karma points: ${post1.getBalance()}")
    println("Post by ${post2.getAuthor()} Date: ${post2.getDate()} Title: ${post2.getTitle()} Karma points: ${post2.getBalance()}")

}