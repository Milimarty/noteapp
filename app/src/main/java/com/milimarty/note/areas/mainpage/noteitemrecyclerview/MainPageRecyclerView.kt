package com.milimarty.note.areas.mainpage.noteitemrecyclerview

import android.content.Context
import androidx.lifecycle.Lifecycle
import androidx.paging.PagingData
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.milimarty.note.db.entities.NoteItemEntity

class MainPageRecyclerView(recyclerView: RecyclerView, context: Context ,private val viewLifeCycleOwner: Lifecycle) {
    private val adapter:MainPageAdapter
    init {
        adapter = MainPageAdapter {

        }
        recyclerView.apply {
            adapter =this@MainPageRecyclerView.adapter
            layoutManager = LinearLayoutManager(context)
        }
    }


    fun submitList(itemList: PagingData<NoteItemEntity>)
    {
        adapter.submitData(viewLifeCycleOwner,itemList)
    }
}