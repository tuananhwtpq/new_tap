package com.example.baseproject.activities

import androidx.activity.OnBackPressedCallback
import com.example.baseproject.bases.BaseActivity
import com.example.baseproject.databinding.ActivityGuildeBinding

class GuildeActivity : BaseActivity<ActivityGuildeBinding>(ActivityGuildeBinding::inflate) {

    private var onBackPressCallBack = object : OnBackPressedCallback(true) {
        override fun handleOnBackPressed() {
            finish()
        }
    }

    override fun initData() {
        onBackPressedDispatcher.addCallback(onBackPressCallBack)
    }

    override fun initView() {

    }

    override fun initActionView() {
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

}