package com.luigi.quizapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AlphaAnimation
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.luigi.quizapp.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {
    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!

    private val questions = QuizRepository.getQuestions()
    private var currentQuestionIndex = 0
    private val userAnswers = mutableListOf<Int>()
    private var selectedAnswerIndex = -1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadQuestion(currentQuestionIndex)

        binding.answersRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            selectedAnswerIndex = when (checkedId) {
                R.id.option1RadioButton -> 0
                R.id.option2RadioButton -> 1
                R.id.option3RadioButton -> 2
                R.id.option4RadioButton -> 3
                else -> -1
            }
            binding.nextButton.isEnabled = true
            binding.submitButton.isEnabled = true
        }

        binding.nextButton.setOnClickListener {
            if (selectedAnswerIndex != -1) {
                userAnswers.add(selectedAnswerIndex)
                showFeedback()

                if (currentQuestionIndex < questions.size - 1) {
                    binding.nextButton.postDelayed({
                        currentQuestionIndex++
                        loadQuestion(currentQuestionIndex)
                        resetRadioGroup()
                    }, 1500)
                } else {
                    binding.nextButton.visibility = View.GONE
                    binding.submitButton.visibility = View.VISIBLE
                }
            }
        }

        binding.submitButton.setOnClickListener {
            if (selectedAnswerIndex != -1) {
                userAnswers.add(selectedAnswerIndex)
                val (score, total) = QuizRepository.calculateScore(questions, userAnswers)
                navigateToResult(score, total)
            }
        }
    }

    private fun loadQuestion(index: Int) {
        if (index < questions.size) {
            val question = questions[index]
            binding.progressTextView.text = "Question ${index + 1}/${questions.size}"
            binding.questionTextView.text = question.questionText
            binding.option1RadioButton.text = question.options[0]
            binding.option2RadioButton.text = question.options[1]
            binding.option3RadioButton.text = question.options[2]
            binding.option4RadioButton.text = question.options[3]
            binding.nextButton.isEnabled = false
            binding.submitButton.isEnabled = false

            val fadeIn = AlphaAnimation(0.0f, 1.0f)
            fadeIn.duration = 500
            binding.questionTextView.startAnimation(fadeIn)
        }
    }

    private fun showFeedback() {
        val question = questions[currentQuestionIndex]
        val isCorrect = selectedAnswerIndex == question.correctAnswerIndex

        binding.feedbackTextView.visibility = View.VISIBLE

        if (isCorrect) {
            binding.feedbackTextView.text = getString(R.string.correct_answer)
            binding.feedbackTextView.setTextColor(ContextCompat.getColor(requireContext(), R.color.green))
        } else {
            binding.feedbackTextView.text = getString(R.string.wrong_answer)
            binding.feedbackTextView.setTextColor(ContextCompat.getColor(requireContext(), R.color.red))
            val correctAnswer = question.options[question.correctAnswerIndex]
            binding.feedbackTextView.append("\nCorrect answer: $correctAnswer")
        }

        val fadeIn = AlphaAnimation(0.0f, 1.0f)
        fadeIn.duration = 500
        binding.feedbackTextView.startAnimation(fadeIn)
    }

    private fun resetRadioGroup() {
        binding.answersRadioGroup.clearCheck()
        selectedAnswerIndex = -1
        binding.feedbackTextView.visibility = View.GONE
        binding.nextButton.isEnabled = false
    }

    private fun navigateToResult(score: Int, total: Int) {
        val bundle = Bundle().apply {
            putInt("score", score)
            putInt("total", total)
        }
        findNavController().navigate(R.id.action_quizFragment_to_resultFragment, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}