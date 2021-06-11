package com.milimarty.note.areas.mainpage

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.milimarty.note.R
import com.milimarty.note.areas.mainpage.noteitemrecyclerview.MainPageAdapter
import com.milimarty.note.areas.mainpage.viewmodel.MainPageViewModel
import com.milimarty.note.databinding.FragmentMainPageBinding
import com.milimarty.note.db.entities.NoteItemEntity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.*

private const val TAG = "MAIN_PAGE_FRAGMENT"

@AndroidEntryPoint
class MainPageFragment : Fragment(R.layout.fragment_main_page) {


    /**
     *  noteItem args
     */
    private val args by navArgs<MainPageFragmentArgs>()

    /**
     * Values
     */
    private val viewModel by viewModels<MainPageViewModel>()

    private var _mBinding: FragmentMainPageBinding? = null
    private val mBinding
        get() = _mBinding!!

    private lateinit var mainPageAdapter: MainPageAdapter

    private fun init() {
        /**
         * init Gallery Adapter
         */
        mainPageAdapter = MainPageAdapter {
            val action = MainPageFragmentDirections.actionMainPageFragmentSelf(it)
            findNavController().navigate(action)
        }

        viewModel.noteItemList.observe(viewLifecycleOwner) {

            Log.d(TAG, it.toString())

            mainPageAdapter.submitData(viewLifecycleOwner.lifecycle, it)
        }

        setupRecyclerView()


//        /**
//         * Loading View
//         */
//        initLoadState()

    }

    private fun setupRecyclerView() {
        mBinding.mainPageNoteItemRecyclerView.apply {
            adapter = mainPageAdapter
//                .withLoadStateHeaderAndFooter(
//                header = NewsLoadingAdapter { newsAdapter.retry() },
//                footer = NewsLoadingAdapter { newsAdapter.retry() }
//            )
            layoutManager = LinearLayoutManager(context)

        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _mBinding = FragmentMainPageBinding.bind(view)
        init()
        /**
         * Get ItemList from ViewModel
         */
//        CoroutineScope(IO).launch {
//            repeat(
//                4
//            ) {
////                delay(2000)
//                viewModel.insertNoteItem(
//                    NoteItemEntity(
//                        title = it.toString(),
//                        count = it,
//                        modify_date = Date(),
//                        isFolder = it % 2 == 0
//                    )
//                )
//            }
//        }
        viewModel.getNoteItemListByFolderId(args.NoteItem?.id)


    }
}