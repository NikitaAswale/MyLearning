package com.example.mylearning

class Learnerrepository {

    val apiService = APIService()

    suspend fun getData() : List<User> {
        return apiService.userServices.getData()
    }

}