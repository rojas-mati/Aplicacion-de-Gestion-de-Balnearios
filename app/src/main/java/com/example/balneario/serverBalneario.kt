package com.example.balneario

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface ServerBalneario {
    @GET("api/client/vehicles?id={ID}")
    suspend fun getInfoVehicleByID(
        @Path("ID") ID:String
    ):Response<ArticleCar>
    @GET("api/client/vehicles?id={ID}")
    suspend fun getInfoUserByID(
        @Path("ID") ID:String
    ):Response<ArticleUser>
}
fun makeServerBalnearioFactory(IP:String) : ServerBalneario{
    return Retrofit.Builder()
        .baseUrl("http://$IP/")
        .addConverterFactory(GsonConverterFactory.create())
        .build().create(ServerBalneario::class.java)
}