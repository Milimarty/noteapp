package com.milimarty.note.areas.notepage.repo

import androidx.lifecycle.LiveData
import com.milimarty.note.db.dao.NoteItemDao
import com.milimarty.note.db.dao.TextNoteDao
import com.milimarty.note.db.entities.NoteItemAndParent
import com.milimarty.note.db.entities.NoteItemAndTextNote
import com.milimarty.note.db.entities.NoteItemEntity
import com.milimarty.note.db.entities.TextNoteEntity
import kotlinx.coroutines.*
import java.util.*
import javax.inject.Inject

class NotePageRepository @Inject constructor(
    private val textNoteDao: TextNoteDao,
    private val noteItemDao: NoteItemDao
) {


    //    private var job: CompletableJob? = null
    fun getTextNoteByNoteItemId(noteItemId: Int): LiveData<TextNoteEntity> {
        return textNoteDao.getTextNoteByNoteItemId(noteItemId)
//        return object : LiveData<TextNoteEntity>() {
//            override fun onActive() {
//                super.onActive()
//                CoroutineScope(IO).launch {
//                    textNoteDao.getTextNoteById(textNoteId)
//
//                }
//            }
//        }
    }

//    fun updateTextNote(textNoteEntity: TextNoteEntity) {
//        job = Job()
//        job?.let {
//            CoroutineScope(Dispatchers.Default + it).launch {
//                while (it.isActive){
//                    delay(1000)
//                    textNoteDao.updateTextNote(textNoteEntity)
//                }
//            }
//        }
//    }

//    fun closeAllJob() {
//        job?.complete()
//    }

    fun deleteTextNote(noteItemAndTextNote: NoteItemAndTextNote) {
        val noteItem = noteItemAndTextNote.noteItemEntity
        val textNote = noteItemAndTextNote.textNoteEntity
        CoroutineScope(Dispatchers.IO).launch {
            textNoteDao.deleteTextNote(textNote)
            noteItemDao.deleteNoteItem(noteItem)
            noteItem.parentId?.let {
                var parent = updateParent(noteItem,false)
                while (parent.parentId != null) {
                    parent = updateParent(parent)
                }
            }
        }


    }

    fun saveNoteItemAndTextNote(noteItemAndTextNote: NoteItemAndTextNote) {
        val noteItem = noteItemAndTextNote.noteItemEntity
        val textNote = noteItemAndTextNote.textNoteEntity
        CoroutineScope(Dispatchers.IO).launch {
            noteItem.apply {
                modify_date = Date()
                count++
                id = noteItemDao.insertNoteItem(this).toInt()
                textNote.noteItem = id
            }
            textNoteDao.insertTextNote(textNote)
            noteItem.parentId?.let {
                var parent = updateParent(noteItem)
                while (parent.parentId != null) {
                    parent = updateParent(parent)
                }
            }
        }

    }

    private fun updateParent(parent: NoteItemEntity,countUp:Boolean =true): NoteItemEntity {

        return  noteItemDao.getNoteItemByParentId(parent.parentId!!).apply {
            modify_date = Date()
            count = if(countUp){
                count++
            }else{
                count--
            }
            noteItemDao.updateNoteItem(this)
        }
    }
}