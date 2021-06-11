package com.milimarty.note.db.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.*


@Entity(
//    foreignKeys = [ForeignKey(
//        entity = NoteItemEntity::class,
//        parentColumns = arrayOf("id"),
//        childColumns = arrayOf("parentId"),
//        onDelete = ForeignKey.CASCADE
//    )],
    tableName = "note_item"
)
data class NoteItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val title: String?,
    val count: Int,
    val isFolder: Boolean,
    val modify_date: Date = Date(),
    val parentId: Int?=null
)