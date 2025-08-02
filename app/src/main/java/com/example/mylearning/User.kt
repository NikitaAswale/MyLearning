package com.example.mylearning

data class User(
    val userId : Int,
    val id : Int,
    val title : String,
    val body : String
)

data class Learner(
    val users : List<User>
)
