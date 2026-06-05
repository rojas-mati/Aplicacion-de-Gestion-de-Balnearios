package com.example.balneario

import com.google.gson.annotations.SerializedName

data class ArticleCar (
    @SerializedName("user_id") val userId:String,
    @SerializedName("plate")val licensePlate:String,
                            val position:String?
)
data class ArticleUser (
    @SerializedName("id")val ID:String,
//    @SerializedName("")val photo:String,
    @SerializedName("name")val name:String,
    @SerializedName("cuil")val CUIL:String,
    @SerializedName("login")val entryTimestamp:String,
    @SerializedName("timeToExpire")val endOfStay:String,
    @SerializedName("beach_tent")val tentNumber:Int
)