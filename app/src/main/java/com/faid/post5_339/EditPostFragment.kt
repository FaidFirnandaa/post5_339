package com.faid.post5_339

import android.app.Dialog
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.faid.post5_339.databinding.DialogEditFeedBinding

interface EditPostFragmentListener {
    fun onPostEdited(position: Int, updatedUsername: String, updatedCaption: String, updatedImageResId: Int?)
}

class EditPostFragment : DialogFragment() {
    private var _binding: DialogEditFeedBinding? = null
    private val binding get() = _binding!!

    private var originalPosition: Int = -1
    private var originalProfileImageResId: Int = 0
    private var originalUsername: String = ""
    private var originalCaption: String = ""
    private var originalImageResId: Int? = null
    private var originalImageUri: String? = null
    private var selectedImageResId: Int? = null

    companion object {
        const val TAG = "EditPostFragment"

        fun newInstance(
            position: Int,
            profileImageResId: Int,
            username: String,
            caption: String,
            imageResId: Int? = null,
            imageUri: String? = null
        ): EditPostFragment {
            val fragment = EditPostFragment()
            val args = Bundle().apply {
                putInt("position", position)
                putInt("profileImageResId", profileImageResId)
                putString("username", username)
                putString("caption", caption)
                imageResId?.let { putInt("imageResId", it) }
                imageUri?.let { putString("imageUri", it) }
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        return dialog
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = DialogEditFeedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            originalPosition = it.getInt("position")
            originalProfileImageResId = it.getInt("profileImageResId")
            originalUsername = it.getString("username", "")
            originalCaption = it.getString("caption", "")
            originalImageResId = if (it.containsKey("imageResId")) it.getInt("imageResId") else null
            originalImageUri = it.getString("imageUri")

            binding.editUsername.setText(originalUsername)
            binding.editCaption.setText(originalCaption)

            when {
                originalImageUri != null -> binding.previewImage.setImageURI(Uri.parse(originalImageUri))
                originalImageResId != null -> binding.previewImage.setImageResource(originalImageResId!!)
            }

            binding.previewImage.visibility = View.VISIBLE
            selectedImageResId = originalImageResId
        }

        binding.btnTambahGambar.setOnClickListener {
            selectedImageResId = R.drawable.profile3
            binding.previewImage.setImageResource(selectedImageResId!!)
            binding.previewImage.visibility = View.VISIBLE
            Toast.makeText(requireContext(), "Gambar diganti!", Toast.LENGTH_SHORT).show()
        }

        binding.btnSimpan.setOnClickListener {
            val updatedUsername = binding.editUsername.text.toString()
            val updatedCaption = binding.editCaption.text.toString()

            if (updatedUsername.isBlank() || updatedCaption.isBlank()) {
                Toast.makeText(requireContext(), "Username dan Caption tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            (activity as? EditPostFragmentListener)?.onPostEdited(
                originalPosition,
                updatedUsername,
                updatedCaption,
                selectedImageResId
            )
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
