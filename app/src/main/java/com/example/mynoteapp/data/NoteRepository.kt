package com.example.mynoteapp.data

import kotlinx.coroutines.flow.Flow

class NoteRepository(private val dao: NoteDao){
    val allNotes: Flow<List<NoteEntity>> = dao.getAllNotes()

    suspend fun insertNote(noteEntity: NoteEntity){
        dao.insertNote(noteEntity)
    }


    suspend fun deleteNote(noteEntity: NoteEntity){
        dao.deleteNote(noteEntity)
    }
    suspend fun updateNote(noteEntity: NoteEntity){
        dao.updateNote(noteEntity)
    }

    suspend fun getNoteById(id:Int)=dao.getNoteById(id)

}