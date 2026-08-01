package com.example.ghrce.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "files")
data class FileEntity(

    @PrimaryKey
    val id: Int,

    val subject: String,
    val title: String,
    val name: String,
    val fileId: String,
    val downloadUrl: String,
    val viewUrl: String,
    val lastModified: String

)

@Entity(tableName = "practicals")
data class FileEntityPractical(

    @PrimaryKey
    val id: Int,

    val subject: String,
    val title: String,
    val name: String,
    val fileId: String,
    val downloadUrl: String,
    val viewUrl: String,
    val lastModified: String

)

@Entity(tableName = "pyq")
data class ModelEntityPyq(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val study_year: Int,
    val display_name: String,
    val paper_name: String,
    val url: String
)