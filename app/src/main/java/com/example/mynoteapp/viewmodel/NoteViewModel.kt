import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynoteapp.data.NoteDb
import com.example.mynoteapp.data.NoteEntity
import com.example.mynoteapp.data.NoteRepository

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(application: Application): AndroidViewModel(application){

    private val dao = NoteDb.getDataBase(application).noteDao()
    private val repository = NoteRepository(dao)
    val allNotes = repository.allNotes.stateIn(
        scope=viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList())


    fun addNote(title:String,description:String){
        viewModelScope.launch{
            repository.insertNote(NoteEntity(title=title,description = description))
        }

    }
    fun deleteNote(noteEntity: NoteEntity){
        viewModelScope.launch {
            repository.deleteNote(noteEntity)
        }
    }

    suspend fun getNote(id:Int): NoteEntity{
        return repository.getNoteById(id)
    }
    fun updateNote(id:Int,title:String,description:String){
        viewModelScope.launch {
            repository.updateNote(NoteEntity(id = id, title = title, description = description))
        }
    }
}
