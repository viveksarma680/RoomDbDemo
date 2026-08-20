package com.example.roomdbdemo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("vivek321", "MainActivity -> onCreate: Application starting")

        Log.d("vivek321", "MainActivity -> Requesting AppDatabase instance")
        val db = AppDatabase.getDatabase(this)
        
        Log.d("vivek321", "MainActivity -> Getting StudentDao from database")
        val dao = db.studentDao()

        setContent {
            Log.d("vivek321", "MainActivity -> setContent: Rendering StudentScreen")
            StudentScreen(dao = dao)
        }
    }
}


//If someone asks you “What is RoomDB in Android?”, you can give a simple interview-style answer:
//
//RoomDB is an Android persistence library that provides an abstraction layer over SQLite. It makes it easier to store, retrieve, update, and delete structured data locally on an Android device without writing a lot of raw SQLite code.
//
//Room mainly consists of Entity, DAO, and Database:
//
//Entity represents a database table.
//DAO contains database operations like insert, update, delete, and query.
//Database is the main access point to the Room database.
//
//Room also works well with Flow and Kotlin coroutines, so we can observe database changes and perform database operations without blocking the UI.
//
//If they want a very short answer
//
//RoomDB is a Jetpack library built on top of SQLite that makes local database operations easier and safer in Android applications.
//
//A good thing to remember is:
//
//Room = easier way to work with SQLite in Android.
//
//Yes — if you're talking about the other classes/names in your Room example, they are:
//
//Student → Entity class. Represents the table and its rows.
//StudentDao → DAO interface. Contains operations such as insert(), delete(), and getAllStudents().
//AppDatabase → Database class. Extends RoomDatabase and provides the StudentDao.
//getDatabase() → Function that creates/returns the Room database instance (Singleton pattern).
//Flow<List<Student>> → Used to continuously observe changes to the student data.
//Student(name = "Vivek") → An object/record of the Student entity.
//id → Primary key of the Student entity.
//SQLite → The actual database engine underneath Room.