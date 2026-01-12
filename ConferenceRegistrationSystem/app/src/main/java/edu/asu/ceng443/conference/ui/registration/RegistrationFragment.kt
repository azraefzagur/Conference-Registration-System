package edu.asu.ceng443.conference.ui.registration

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import edu.asu.ceng443.conference.R
import edu.asu.ceng443.conference.databinding.FragmentRegistrationBinding
import edu.asu.ceng443.conference.util.ImageUtils
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RegistrationFragment : Fragment() {

    private var _binding: FragmentRegistrationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RegistrationViewModel by viewModels()

    private var currentPhotoPath: String? = null
    private var currentPhotoUri: Uri? = null

    private val requestCameraPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                launchCamera()
            } else {
                Toast.makeText(requireContext(), getString(R.string.error_camera_denied), Toast.LENGTH_LONG).show()
            }
        }

    private val takePictureLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                viewModel.setPhotoPath(currentPhotoPath)
                showPhotoPreview(currentPhotoPath)
            } else {
                Toast.makeText(requireContext(), getString(R.string.error_camera_failed), Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegistrationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Spinner setup (Prof., Dr., Student)
        val titles = listOf("Prof.", "Dr.", "Student")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, titles).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerTitle.adapter = adapter

        binding.btnConferenceWebsite.setOnClickListener {
            val url = getString(R.string.conference_url)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        binding.imgProfile.setOnClickListener {
            openCameraWithPermissionCheck()
        }

        viewModel.photoPath.observe(viewLifecycleOwner) { path ->
            showPhotoPreview(path)
        }

        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            if (state.message.isBlank()) return@observe

            val msg = when (state.message) {
                "DUPLICATE_ID" -> getString(R.string.error_duplicate_id)
                "PHOTO_REQUIRED" -> getString(R.string.error_photo_required)
                else -> state.message
            }

            binding.tvRegisterStatus.visibility = View.VISIBLE
            binding.tvRegisterStatus.text = msg
            if (state.isError) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                // Clear form inputs after a successful registration
                if (!state.isError && state.message == "Registered successfully.") {
                    clearForm()
                }
            }
        }

        binding.btnRegister.setOnClickListener {
            handleRegister()
        }
    }

    private fun openCameraWithPermissionCheck() {
        val granted = ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) ==
            PackageManager.PERMISSION_GRANTED
        if (granted) {
            launchCamera()
        } else {
            requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun launchCamera() {
        try {
            val photoFile = createImageFile()
            currentPhotoPath = photoFile.absolutePath
            currentPhotoUri = FileProvider.getUriForFile(
                requireContext(),
                "${requireContext().packageName}.fileprovider",
                photoFile
            )
            takePictureLauncher.launch(currentPhotoUri)
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "Camera error: ${e.message ?: "Unknown"}", Toast.LENGTH_LONG).show()
        }
    }

    private fun createImageFile(): File {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val storageDir: File = requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES)
            ?: requireContext().filesDir
        return File.createTempFile(
            "PROFILE_${timeStamp}_",
            ".jpg",
            storageDir
        )
    }

    private fun showPhotoPreview(path: String?) {
        if (path.isNullOrBlank()) return
        val bmp = ImageUtils.decodeSampledBitmapFromFile(path, 300, 300)
        if (bmp != null) {
            binding.imgProfile.setImageBitmap(bmp)
        }
    }

    private fun handleRegister() {
        val userIdStr = binding.etUserId.text?.toString()?.trim().orEmpty()
        val fullName = binding.etFullName.text?.toString()?.trim().orEmpty()
        val title = binding.spinnerTitle.selectedItem?.toString() ?: "Student"

        val userId = userIdStr.toIntOrNull()
        if (userId == null) {
            binding.tvRegisterStatus.visibility = View.VISIBLE
            binding.tvRegisterStatus.text = getString(R.string.error_invalid_id)
            Toast.makeText(requireContext(), getString(R.string.error_invalid_id), Toast.LENGTH_SHORT).show()
            return
        }
        if (fullName.isBlank()) {
            binding.tvRegisterStatus.visibility = View.VISIBLE
            binding.tvRegisterStatus.text = getString(R.string.error_empty_name)
            Toast.makeText(requireContext(), getString(R.string.error_empty_name), Toast.LENGTH_SHORT).show()
            return
        }

        val checkedId = binding.rgType.checkedRadioButtonId
        if (checkedId == View.NO_ID) {
            binding.tvRegisterStatus.visibility = View.VISIBLE
            binding.tvRegisterStatus.text = getString(R.string.error_select_type)
            Toast.makeText(requireContext(), getString(R.string.error_select_type), Toast.LENGTH_SHORT).show()
            return
        }

        val rb = binding.root.findViewById<RadioButton>(checkedId)
        val registrationType = (rb.tag?.toString()?.toIntOrNull() ?: 3).coerceIn(1, 3)

        val photoPath = viewModel.photoPath.value
        if (photoPath.isNullOrBlank()) {
            val msg = getString(R.string.error_photo_required)
            binding.tvRegisterStatus.visibility = View.VISIBLE
            binding.tvRegisterStatus.text = msg
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.register(
            userId = userId,
            fullName = fullName,
            title = title,
            registrationType = registrationType
        )
    }

    private fun clearForm() {
        // Clear text fields
        binding.etUserId.text?.clear()
        binding.etFullName.text?.clear()

        // Reset spinner to first item
        binding.spinnerTitle.setSelection(0)

        // Clear selected registration type
        binding.rgType.clearCheck()

        // Clear photo
        currentPhotoPath = null
        currentPhotoUri = null
        viewModel.setPhotoPath(null)
        binding.imgProfile.setImageResource(android.R.drawable.ic_menu_camera)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
