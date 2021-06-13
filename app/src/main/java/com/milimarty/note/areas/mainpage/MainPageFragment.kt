package com.milimarty.note.areas.mainpage

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuInflater
import android.view.View
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.appcompat.widget.ListPopupWindow
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.milimarty.note.MainActivity
import com.milimarty.note.R
import com.milimarty.note.areas.mainpage.noteitemrecyclerview.MainPageAdapter
import com.milimarty.note.areas.mainpage.viewmodel.MainPageViewModel
import com.milimarty.note.databinding.FragmentMainPageBinding
import com.milimarty.note.db.entities.NoteItemEntity
import com.milimarty.note.utils.Utils
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.*
import kotlin.collections.ArrayList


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

    private fun argsIsNull(): Boolean {
        args.NoteItem ?.let {
            return false
        }
        return true
    }


    val TITLE = "title"
    val ICON = "icon"
    private val data: ArrayList<HashMap<String, Any>> = ArrayList()

    private fun addItem(title: String, iconResourceId: Int) {
        val map = HashMap<String, Any>()
        map[TITLE] = title
        map[ICON] = iconResourceId
        data.add(map)
    }

    private fun showListMenu(anchor: View) {
        val popupWindow = ListPopupWindow(requireContext())
        val adapter = SimpleAdapter(
            requireContext(),
            data,
            R.layout.popup_menu_custom_layout,
            arrayOf(TITLE, ICON),
            intArrayOf(R.id.popup_menu_text_view, R.id.popup_menu_icon)
        ) // The view ids to map the data to
        popupWindow.anchorView = anchor
        popupWindow.setAdapter(adapter)
        popupWindow.width = Utils.dpToPx(144f, requireContext()).toInt()
//        popupWindow.height = Utils.dpToPx(56f,requireContext()).toInt()
        popupWindow.setBackgroundDrawable(
            ContextCompat.getDrawable(
                requireContext(),
                R.drawable.custom_popup_background
            )
        )
        popupWindow.setOnItemClickListener { parent, view, position, id ->
            Log.d(TAG, "$parent $view $position $id")
            Toast.makeText(requireContext(), id.toString(), Toast.LENGTH_SHORT).show()
        } // the callback for when a list item is selected
        popupWindow.show()

        popupWindow.listView!!.setSelector(android.R.color.transparent)
//        popupWindow.listView!!.setPadding(0, 0, 0, 0)
        popupWindow.listView!!.dividerHeight = 1000
        val sage = ColorDrawable(ContextCompat.getColor(requireContext(), R.color.black))
        popupWindow.listView!!.divider = sage

//        popupWindow.listView!!.divider = ContextCompat.getDrawable(
//            requireContext(),
//            R.drawable.list_divider
//        )
//        popupWindow.listView!!.divider = ContextCompat(requireContext(),android.R.drawable.list)

    }


    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        args.NoteItem?:kotlin.run {
            for (i in 0 until menu.size()) menu.getItem(i).isVisible = false
        }


        super.onCreateOptionsMenu(menu, inflater)
    }

    private fun init() {
        /**
         * init MainPage  Adapter
         */
        mainPageAdapter = MainPageAdapter(requireContext()) {
            val action = MainPageFragmentDirections.actionMainPageFragmentSelf(it)
            findNavController().navigate(action)
        }

        viewModel.noteItemList.observe(viewLifecycleOwner) {
            Log.d(TAG, it.toString())
            mainPageAdapter.submitData(viewLifecycleOwner.lifecycle, it)
        }

        (activity as MainActivity).apply {
            args.NoteItem?.let {
                onToolbarBackButtonClickListener{
                    findNavController().popBackStack()
                }
            }?: kotlin.run { hideToolbarBackButton() }

        }


        setupRecyclerView()
        setHasOptionsMenu(true)


//        /**
//         * Loading View
//         */
//        initLoadState()

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _mBinding = FragmentMainPageBinding.bind(view)
        init()
        /**
         * Get ItemList from ViewModel
         */
        CoroutineScope(IO).launch {
            repeat(
                4
            ) {
                delay(2000)
                viewModel.insertNoteItem(
                    NoteItemEntity(
                        title = (100..200).random().toString(),
                        count = it,
                        modify_date = Date(),
                        isFolder = it % 2 == 0
                    )
                )
            }
        }
        viewModel.getNoteItemListByFolderId(args.NoteItem?.id)
    }


    override fun onDestroy() {
        _mBinding = null
        super.onDestroy()
    }


}