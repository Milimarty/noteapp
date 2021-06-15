package com.milimarty.note.areas.notepage

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.milimarty.note.MainActivity
import com.milimarty.note.R
import com.milimarty.note.areas.dialogs.DeleteItemDialog
import com.milimarty.note.areas.notepage.viewmodel.NotePageViewModel
import com.milimarty.note.customviews.dynamicmenu.DynamicMenu
import com.milimarty.note.customviews.dynamicmenu.model.DynamicMenuModel
import com.milimarty.note.databinding.FragmentNotePageBinding
import com.milimarty.note.db.entities.NoteItemAndTextNote
import com.milimarty.note.db.entities.NoteItemEntity
import com.milimarty.note.db.entities.TextNoteEntity
import com.milimarty.note.onBackButtonClickListener
import dagger.hilt.android.AndroidEntryPoint
import java.util.*


@AndroidEntryPoint
class NotePageFragment : Fragment(R.layout.fragment_note_page) {

    /**
     *  noteItem args
     */
    private val args by navArgs<NotePageFragmentArgs>()

    /**
     * Values
     */
    private val viewModel by viewModels<NotePageViewModel>()


    private var _mBinding: FragmentNotePageBinding? = null
    private val mBinding
        get() = _mBinding!!

    private lateinit var noteItem: NoteItemEntity

    private var textNote = TextNoteEntity(0, 0, "")
    private val noteItemAndTextNot by lazy {   NoteItemAndTextNote(
        noteItemEntity = noteItem,
        textNoteEntity = textNote
    ) }


    private val mainActivity by lazy {
        (activity as MainActivity)
    }

    private val toolbar: Toolbar by lazy {
        mainActivity.toolbar
    }


    private fun init() {


        /**
         * Set Toolbar properties
         */
        viewModel.getTextNoteByNoteItemId(0)
        toolbar.onBackButtonClickListener {
            save()
            findNavController().popBackStack()
        }
        args.noteItem?.let { item ->
            noteItem = item
            mBinding.apply {
                fragmentNoteTitleTextView.append(item.title)

//                fragmentNoteDateTextView.text =
            }
            viewModel.getTextNoteByNoteItemId(item.id).observe(viewLifecycleOwner) { note ->
                textNote = note
                mBinding.fragmentNoteNoteTextView.append(note.noteText)
            }
            // TODO CALL AND GET NOTE ITEM TEXT
            toolbar.title = ""


        } ?: run {
            noteItem = NoteItemEntity(0, "", 0, false, Date())
        }
        setHasOptionsMenu(true)



    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _mBinding = FragmentNotePageBinding.bind(view)
        init()


    }

    override fun onDestroy() {
        save()
        super.onDestroy()
    }

    private fun save() {
        if (noteItem.title != mBinding.fragmentNoteTitleTextView.text.toString()
            || textNote.noteText != mBinding.fragmentNoteNoteTextView.text.toString()
        ) {
            noteItem.title = mBinding.fragmentNoteTitleTextView.text.toString()
            textNote.noteText = mBinding.fragmentNoteNoteTextView.text.toString()
            viewModel.saveNoteItemAndTextNote(
                noteItemAndTextNot
            )
        }

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        DynamicMenu(
            listOf(
                DynamicMenuModel(
                    requireContext().getString(R.string.delete_item),
                    R.drawable.ic_delete
                )

            ),
            requireContext()
        ).also {
            it.setOnItemClickListener { itemId ->
                when (itemId) {
                    R.drawable.ic_delete -> {
                        DeleteItemDialog.create(requireContext()).apply {
                            show()
                            setOnDeleteButtonClickListener {
                                args.noteItem?.let {
                                    viewModel.deleteTextNote(noteItemAndTextNot)
                                }
                                findNavController().navigateUp()

                            }
                        }
                    }
                }

            }
        }.show(toolbar)
        return super.onOptionsItemSelected(item)
    }
}