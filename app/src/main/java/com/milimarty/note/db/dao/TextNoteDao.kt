package com.milimarty.note.db.dao

import androidx.room.*
import com.milimarty.note.db.entities.TextNoteEntity

@Dao
interface TextNoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertTextNote(textNote:TextNoteEntity):Long

    @Delete
    fun deleteTextNote(textNote:TextNoteEntity)

    @Update
    fun updateTextNote(textNote:TextNoteEntity):Int




}