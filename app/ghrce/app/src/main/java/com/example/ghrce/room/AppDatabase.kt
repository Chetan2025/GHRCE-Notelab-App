package com.example.ghrce.room


import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ghrce.room.quary.NotesDao
import com.example.ghrce.room.quary.PracticalDao
import com.example.ghrce.room.quary.PyqDao

@Database(
    entities = [
        FileEntity::class,
        FileEntityPractical::class,
        ModelEntityPyq::class
    ],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun fileDao(): NotesDao

    abstract fun practicalDao(): PracticalDao

    abstract fun pyqDao(): PyqDao

}