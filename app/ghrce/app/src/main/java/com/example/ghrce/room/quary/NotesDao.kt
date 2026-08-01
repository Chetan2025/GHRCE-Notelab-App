package com.example.ghrce.room.quary

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ghrce.room.FileEntity

@Dao
interface NotesDao {

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertFiles(files: List<FileEntity>)

    @Query("SELECT subject FROM files ")
    suspend fun getAllFiles(): List<String>

    @Query("SELECT * FROM files WHERE subject = :subject")
    suspend fun getFilesBySubject(subject: String): List<FileEntity>


    @Query("DELETE FROM files")
    suspend fun deleteAllFiles()
}