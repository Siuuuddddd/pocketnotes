package com.example.notesapp.presentation.util

sealed class Screen(val route: String)
{
//    Home Screen where all notes are displayed
    object NoteScreen: Screen("notes_screen")

//    Add Edit Note Screen
    object AddEditNoteScreen: Screen("add_edit_note_screen")

}