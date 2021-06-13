package com.milimarty.note

import android.os.Bundle
import android.view.Menu
import androidx.navigation.NavController
import androidx.navigation.findNavController
import com.milimarty.note.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity() {

    private var _mBinding: ActivityMainBinding? = null
    private val mBinding
        get() = _mBinding!!


    private fun initToolbar() {
        mBinding.baseToolbarLayout.baseToolbarLayout.apply {
            setSupportActionBar(this)
            setNavigationIcon(R.drawable.ic_back_arrow)
            supportActionBar?.let {
                it.setDisplayHomeAsUpEnabled(false)
                it.setHomeButtonEnabled(false)
            }
        }
    }


    fun onToolbarBackButtonClickListener(f: () -> Unit) {

        mBinding.baseToolbarLayout.baseToolbarLayout.apply {
            setNavigationIcon(R.drawable.ic_back_arrow)
            setNavigationOnClickListener {
                f()
            }
        }

    }

    fun hideToolbarBackButton() {
        mBinding.baseToolbarLayout.baseToolbarLayout.navigationIcon =null
    }

    private fun init() {
        initToolbar()
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _mBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
        init()


    }


    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater = menuInflater
        inflater.inflate(R.menu.menu_main_page, menu)
        super.onCreateOptionsMenu(menu)
        return true
    }


    override fun onDestroy() {
        _mBinding = null
        super.onDestroy()
    }


}