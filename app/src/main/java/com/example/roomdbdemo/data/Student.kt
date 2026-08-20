package com.example.roomdbdemo.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

)

//This is extremely important.
//
//@Entity tells Room:
//
//"Create a database table using this class."

//data class Student(
//    val id: Int,
//    val name: String,
//    val age: Int,
//    val classNumber: Int
//)

//students
//-------------------------------------
//id | name | age | classNumber
//-------------------------------------
//1  | Rahul| 10  | 5
//2  | Priya| 11  | 6