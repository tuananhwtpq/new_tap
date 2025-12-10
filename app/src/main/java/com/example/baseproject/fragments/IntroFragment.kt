package com.example.baseproject.fragments

import com.bumptech.glide.Glide
import com.example.baseproject.R
import com.example.baseproject.activities.IntroActivity
import com.example.baseproject.bases.BaseFragment
import com.example.baseproject.databinding.FragmentIntroBinding

class IntroFragment : BaseFragment<FragmentIntroBinding>(FragmentIntroBinding::inflate) {

    private val ARG_OBJECT = "position"

    override fun initData() {}

    override fun initView() {
        if (arguments != null) {
            fragmentPosition(requireArguments().getInt(ARG_OBJECT))
        }
    }

    override fun initActionView() {

        binding.btnNext2.setOnClickListener {
            (activity as? IntroActivity)?.nextPage()
        }

        binding.btnNext1.setOnClickListener {
            (activity as? IntroActivity)?.nextPage()
        }

    }

    private fun fragmentPosition(position: Int) {
        when (position) {
            0 -> {
                Glide.with(this).load(R.drawable.bg_intro_1).into(binding.ivIntro)
                binding.tvBig.text = getString(R.string.pick_a_letter)
                binding.btnNext2.text = getString(R.string.next)
                binding.btnNext1.text = getString(R.string.next)
                binding.dotIndicator1.setImageResource(R.drawable.dot_1)
                binding.dotIndicator2.setImageResource(R.drawable.dot_1)
            }

            1 -> {
                Glide.with(this).load(R.drawable.bg_intro_2).into(binding.ivIntro)
                binding.tvBig.text = getString(R.string.timer_starts)
                binding.btnNext2.text = getString(R.string.next)
                binding.btnNext1.text = getString(R.string.next)
                binding.dotIndicator1.setImageResource(R.drawable.dot_2)
                binding.dotIndicator2.setImageResource(R.drawable.dot_2)
            }

            else -> {
                Glide.with(this).load(R.drawable.bg_intro_3).into(binding.ivIntro)
                binding.tvBig.text = getString(R.string.say_a_word)
                binding.btnNext2.text = getString(R.string.start)
                binding.btnNext1.text = getString(R.string.start)
                binding.dotIndicator1.setImageResource(R.drawable.dot_3)
                binding.dotIndicator2.setImageResource(R.drawable.dot_3)
            }
        }
    }

}