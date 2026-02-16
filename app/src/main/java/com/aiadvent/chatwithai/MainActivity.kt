package com.aiadvent.chatwithai

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import com.aiadvent.chatwithai.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ChatViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.sendButton.setOnClickListener {
            val question = binding.questionInput.text.toString()
            viewModel.sendQuestion(question)
        }

        viewModel.response.observe(this) {
            binding.responseText.text = it
        }

        viewModel.loading.observe(this) {
            binding.progressBar.visibility =
                if (it) View.VISIBLE else View.GONE
        }
    }
}