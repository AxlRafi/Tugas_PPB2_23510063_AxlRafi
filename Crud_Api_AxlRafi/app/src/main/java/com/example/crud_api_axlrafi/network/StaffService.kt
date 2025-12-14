package com.example.crud_api_axlrafi.network

import com.example.crud_api_axlrafi.model.ResultStaff
import com.example.crud_api_axlrafi.model.ResultStatus
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface StaffService {
    // Fungsi Get Data
    @GET("get-staff")
    fun getData(): Call<ResultStaff>

    // Fungsi Create Data
    @FormUrlEncoded
    @POST("add-staff")
    fun addStaff(
        @Field("name") name: String,
        @Field("hp") hp: String,
        @Field("alamat") alamat: String
    ): Call<ResultStatus>

    // Fungsi Delete Data
    @FormUrlEncoded
    @POST("delete-staff")
    fun deleteStaff(@Field("id") id: String?): Call<ResultStatus>

    // Fungsi Update Data
    @FormUrlEncoded
    @POST("update-staff")
    fun updateStaff(
        @Field("id") id: String,
        @Field("name") name: String,
        @Field("hp") hp: String,
        @Field("alamat") alamat: String
    ): Call<ResultStatus>
}