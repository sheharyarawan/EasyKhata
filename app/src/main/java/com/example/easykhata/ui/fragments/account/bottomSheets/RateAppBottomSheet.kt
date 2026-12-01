package com.example.easykhata.ui.fragments.account.bottomSheets
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.easykhata.R
import com.example.easykhata.data.models.UiState
import com.example.easykhata.databinding.BottomSheetRateAppBinding
import com.example.easykhata.ui.viewModels.account.RatingViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class RateEasyKhataBottomSheet : BottomSheetDialogFragment() {
    private lateinit var binding: BottomSheetRateAppBinding
    private val ratingViewModel: RatingViewModel by viewModels()
    private var selectedRating = 0
    private lateinit var stars: List<ImageView>
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = BottomSheetRateAppBinding.inflate(
            inflater,
            container,
            false
        )
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        stars = listOf(
            binding.star1,
            binding.star2,
            binding.star3,
            binding.star4,
            binding.star5
        )
        setupStarRating()
        setupSubmitButton()
        observeSubmitRatingState()
    }
    private fun setupStarRating() {
        stars.forEachIndexed { index, star ->
            star.setOnClickListener {
                selectedRating = index + 1
                updateStars()
            }
        }
        updateStars()
    }
    private fun updateStars() {
        stars.forEachIndexed { index, star ->
            star.setImageResource(
                if (index < selectedRating) {
                    R.drawable.ic_star
                } else {
                    R.drawable.ic_star_outline
                }
            )
        }
    }
    private fun setupSubmitButton() {
        binding.reviewBhejeinButton.setOnClickListener {
            if (selectedRating == 0) {
                Toast.makeText(
                    requireContext(),
                    "Please select a star rating",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            val feedback = binding.rateDescription.text.toString().trim()
            ratingViewModel.submitRating(
                rating = selectedRating,
                feedback = feedback
            )
        }
    }
    private fun observeSubmitRatingState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                ratingViewModel.submitRatingState.collect { state ->
                    when (state) {
                        is UiState.Idle -> {
                            hideProgress()
                        }
                        is UiState.Loading -> {
                            showProgress()
                        }
                        is UiState.Success -> {
                            hideProgress()
                            Toast.makeText(
                                requireContext(),
                                "Thank you for your feedback!",
                                Toast.LENGTH_SHORT
                            ).show()
                            dismiss()
                            ratingViewModel.resetSubmitRatingState()
                        }
                        is UiState.Error -> {
                            hideProgress()
                            Toast.makeText(
                                requireContext(),
                                state.message,
                                Toast.LENGTH_SHORT
                            ).show()
                            ratingViewModel.resetSubmitRatingState()
                        }
                    }
                }
            }
        }
    }
    private fun showProgress() {
        binding.customerProgressOverlay.visibility = View.VISIBLE
    }
    private fun hideProgress() {
        binding.customerProgressOverlay.visibility = View.GONE
    }
}