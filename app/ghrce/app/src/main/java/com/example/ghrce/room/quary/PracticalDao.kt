package com.example.ghrce.room.quary

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ghrce.room.FileEntity
import com.example.ghrce.room.FileEntityPractical

@Dao
interface PracticalDao {

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertPractical(files: List<FileEntityPractical>)
    @Query("SELECT subject FROM practicals ")
    suspend fun getAllPractical(): List<String>

    @Query("SELECT * FROM practicals WHERE subject = :subject")
    suspend fun getFilesByPractical(subject: String): List<FileEntityPractical>


}
