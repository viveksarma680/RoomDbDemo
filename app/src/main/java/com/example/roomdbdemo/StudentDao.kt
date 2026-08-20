package com.example.roomdbdemo

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.roomdbdemo.data.Student
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {

    @Insert
    suspend fun insert(student: Student)

    @Delete
    suspend fun delete(student: Student)

    @Query("SELECT * FROM students ORDER BY id DESC")
    fun getAllStudents(): Flow<List<Student>>
}


//This is the DAO — Data Access Object.
//
//Think of it as the person who talks to the database.
//
//We have three operations:
//
//Insert
//@Insert
//suspend fun insert(student: Student)
//
//Means:
//
//Put this student into the database.
//
//Delete
//@Delete
//suspend fun delete(student: Student)
//
//Means:
//
//Remove this student from the database.
//
//Get students
//@Query("SELECT * FROM students ORDER BY id DESC")
//fun getAllStudents(): Flow<List<Student>>
//
//Means:
//
//Give me all students.