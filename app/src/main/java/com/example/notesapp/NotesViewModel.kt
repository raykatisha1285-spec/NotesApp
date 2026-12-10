
package com.example.notesapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(application: Application) :
    AndroidViewModel(application) {

    private val noteDao = NotesDatabase
        .getDatabase(application)
        .noteDao()

    val notes = noteDao.getAllNotes().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addNote(title: String, body: String) {
        viewModelScope.launch {
            noteDao.insertNote(
                Note(title = title, body = body)
            )
        }
    }

    fun deleteNote(noteId: Long) {
        viewModelScope.launch {
            noteDao.deleteNote(noteId)
        }
    }
}
