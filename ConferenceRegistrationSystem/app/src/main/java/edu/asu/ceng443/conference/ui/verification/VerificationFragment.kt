package edu.asu.ceng443.conference.ui.verification

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import edu.asu.ceng443.conference.R
import edu.asu.ceng443.conference.databinding.FragmentVerificationBinding
import edu.asu.ceng443.conference.util.ImageUtils

class VerificationFragment : Fragment() {

    private var _binding: FragmentVerificationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: VerificationViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVerificationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnVerify.setOnClickListener {
            val idStr = binding.etVerifyId.text?.toString()?.trim().orEmpty()
            val id = idStr.toIntOrNull()
            if (id == null) {
                Toast.makeText(requireContext(), getString(R.string.error_invalid_id), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.verify(id)
        }

        viewModel.state.observe(viewLifecycleOwner) { state ->
            when (state) {
                is VerificationUiState.Idle -> setNeutral()
                is VerificationUiState.NotFound -> showNotFound()
                is VerificationUiState.Found -> showFound(state.participant)
                is VerificationUiState.Error -> {
                    setRed()
                    binding.tvStatus.visibility = View.VISIBLE
                    binding.tvStatus.text = "Error: ${state.message}"
                    hideDetails()
                }
            }
        }
    }

    private fun showNotFound() {
        setRed()
        binding.tvStatus.visibility = View.VISIBLE
        binding.tvStatus.text = getString(R.string.status_not_found)
        Toast.makeText(requireContext(), getString(R.string.status_not_found), Toast.LENGTH_SHORT).show()
        hideDetails()
    }

    private fun showFound(p: edu.asu.ceng443.conference.data.ParticipantEntity) {
        val type = p.registrationType
        when (type) {
            1 -> setGreen()
            2 -> setBlue()
            else -> setOrange()
        }

        binding.tvStatus.visibility = View.VISIBLE
        binding.tvStatus.text = getString(R.string.status_verified)

        binding.imgVerifiedPhoto.visibility = View.VISIBLE
        binding.tvVerifiedName.visibility = View.VISIBLE
        binding.tvVerifiedTitle.visibility = View.VISIBLE

        binding.tvVerifiedName.text = p.fullName
        binding.tvVerifiedTitle.text = p.title

        if (!p.photoPath.isNullOrBlank()) {
            val bmp = ImageUtils.decodeSampledBitmapFromFile(p.photoPath!!, 300, 300)
            if (bmp != null) binding.imgVerifiedPhoto.setImageBitmap(bmp)
        }
    }

    private fun hideDetails() {
        binding.imgVerifiedPhoto.visibility = View.GONE
        binding.tvVerifiedName.visibility = View.GONE
        binding.tvVerifiedTitle.visibility = View.GONE
    }

    private fun setNeutral() {
        binding.rootVerification.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.verify_neutral))
        binding.tvStatus.text = ""
        binding.tvStatus.visibility = View.GONE
        hideDetails()
    }

    private fun setRed() {
        binding.rootVerification.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.verify_red))
    }

    private fun setGreen() {
        binding.rootVerification.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.verify_green))
    }

    private fun setBlue() {
        binding.rootVerification.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.verify_blue))
    }

    private fun setOrange() {
        binding.rootVerification.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.verify_orange))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
