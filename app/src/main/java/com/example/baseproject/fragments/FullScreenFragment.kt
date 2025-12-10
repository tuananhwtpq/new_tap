package com.example.baseproject.fragments

import com.example.baseproject.activities.IntroActivity
import com.example.baseproject.bases.BaseFragment
import com.example.baseproject.databinding.FragmentFullScreenBinding

class FullScreenFragment :
    BaseFragment<FragmentFullScreenBinding>(FragmentFullScreenBinding::inflate) {
    override fun initData() {

    }

    override fun initView() {
    }

    override fun initActionView() {
        binding.ivClose.setOnClickListener {
            (activity as? IntroActivity)?.nextPage()
        }
    }

    override fun onResume() {
        super.onResume()
        //(activity as? IntroActivity)?.showNativeFullScreen(binding.frNative)
    }
}