package com.example.roomdbdemo

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.roomdbdemo.data.Student

@Database(


    entities = [Student::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun studentDao(): StudentDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            Log.d("vivek321", "AppDatabase -> getDatabase() called")

            val tempInstance = INSTANCE
            if (tempInstance != null) {
                Log.d("vivek321", "AppDatabase -> Returning existing INSTANCE")
                return tempInstance
            }

            Log.d("vivek321", "AppDatabase -> No instance found, entering synchronized block")
            return synchronized(this) {
                Log.d("vivek321", "AppDatabase -> Double-checking instance inside synchronized")
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_database"
                ).build()
                
                Log.d("vivek321", "AppDatabase -> Room database built successfully")
                INSTANCE = instance
                instance
            }
        }
    }
}