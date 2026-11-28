package com.gncrtv.player

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class UserInfo(val username: String, val password: String, val status: String, val exp_date: String)
data class AuthResponse(val user_info: UserInfo, val server_info: Map<String, Any>)
data class Channel(val num: Int, val name: String, val stream_type: String, val stream_id: Int, val stream_icon: String, val category_id: String)
data class Category(val category_id: String, val category_name: String)

interface XtreamService {
    @GET("player_api.php")
    suspend fun login(@Query("username") username: String, @Query("password") password: String): AuthResponse
    @GET("player_api.php")
    suspend fun getLiveStreams(@Query("username") username: String, @Query("password") password: String, @Query("action") action: String = "get_live_streams"): List<Channel>
    @GET("player_api.php")
    suspend fun getCategories(@Query("username") username: String, @Query("password") password: String, @Query("action") action: String = "get_live_categories"): List<Category>
}

object XtreamApi {
    fun create(baseUrl: String): XtreamService {
        return Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create()).build().create(XtreamService::class.java)
    }
}
