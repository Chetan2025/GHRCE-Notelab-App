package com.example.ghrce.utils.api

import com.example.ghrce.model.PyqResponse
import com.example.ghrce.model.StudyMaterialResponse
import com.example.ghrce.model.Version
import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Streaming
import retrofit2.http.Url

interface ApiService {
    @GET("ghrce/notes/")
    suspend fun getNotes(): StudyMaterialResponse

    @GET("ghrce/practical/")
    suspend fun getPractical(): StudyMaterialResponse

    @GET("ghrce/pyq/")
    suspend fun getPyq(): PyqResponse

//    version_check
    @GET("ghrce/check/")
    suspend fun getVersion(): Version

    @Streaming
    @GET
    suspend fun downloadPdf(@Url fileUrl: String): ResponseBody

}