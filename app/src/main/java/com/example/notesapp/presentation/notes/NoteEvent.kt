package com.example.notesapp.presentation.notes

import com.example.notesapp.domain.model.Note
import com.example.notesapp.domain.util.NoteOrder

sealed class NoteEvent
{
    data class Order(val noteOrder: NoteOrder): NoteEvent()
    data class DeleteNote(val note: Note): NoteEvent()
    object RestoreNote: NoteEvent()
    object ToggleOrderSection: NoteEvent()


}