package com.luigi.quizapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.luigi.quizapp.databinding.FragmentResultBinding

class ResultFragment : Fragment() {
    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    private var score: Int = 0
    private var total: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            score = it.getInt("score", 0)
            total = it.getInt("total", 0)
        }

        binding.scoreTextView.text = getString(R.string.score, score, total)

        val percentage = (score.toFloat() / total) * 100
        when {
            percentage >= 80 -> binding.resultTitleTextView.text = "Excellent! 🎉"
            percentage >= 60 -> binding.resultTitleTextView.text = "Good Job! 👍"
            else -> binding.resultTitleTextView.text = "Keep Practicing! 📚"
        }

        binding.restartButton.setOnClickListener {
            findNavController().navigate(R.id.action_resultFragment_to_startFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}