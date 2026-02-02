package com.example.mynoteapp.data

import android.content.Context

import androidx.room.Database

import androidx.room.Room

import androidx.room.RoomDatabase



@Database(

    entities = [NoteEntity::class],

    version = 1,

    exportSchema = false

)



abstract class NoteDb: RoomDatabase() {

    abstract fun noteDao() : NoteDao
    companion object {

        //singleton instance

        @Volatile  // make variable visible across threads

        private var INSTANCE: NoteDb? = null


//Returns a single instance of NoteDb (Singleton)
//If instance already exists, it is reused
        //If not, a new database is created in a thread-safe way using synchronized

        fun getDataBase(context: Context): NoteDb {
            return (INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDb::class.java,
                    "note_db"
                ).build()
                INSTANCE = instance
                instance
            })

        }

    }

}