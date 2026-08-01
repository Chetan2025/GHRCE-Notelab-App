package com.example.ghrce.room.quary

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ghrce.room.FileEntityPractical
import com.example.ghrce.room.ModelEntityPyq

@Dao
interface PyqDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPyq(list: List<ModelEntityPyq>)

    // Semester list (2025 - Winter, 2024 - Summer...)
    @Query("""
        SELECT DISTINCT display_name
        FROM pyq
        WHERE study_year = :year
        ORDER BY display_name DESC
    """)
    suspend fun getSemesters(year: Int): List<String>

    // Papers of selected semester
    @Query("""
            SELECT *
            FROM pyq
            WHERE study_year = :year
            AND display_name = :displayName
            ORDER BY paper_name
        """)
    suspend fun getFiles(year: Int, displayName: String): List<ModelEntityPyq>


    @Query("DELETE FROM pyq")
    suspend fun deleteAllPyq()
}