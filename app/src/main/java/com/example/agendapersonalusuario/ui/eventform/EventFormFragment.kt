package com.example.agendapersonalusuario.ui.eventform

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.agendapersonalusuario.databinding.FragmentEventFormBinding
import java.time.LocalDate


import androidx.fragment.app.activityViewModels
import com.example.agendapersonalusuario.ui.EventViewModel


class EventFormFragment : Fragment() {

    private var _binding: FragmentEventFormBinding? = null
    private val binding get() = _binding!!
    private val vm: EventViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentEventFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text?.toString()?.trim().orEmpty()
            val dateText = binding.etDate.text?.toString()?.trim()
            val description = binding.etDescription.text?.toString()

            if (title.isBlank()) {
                Toast.makeText(requireContext(), "El título es obligatorio", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val date: LocalDate? = dateText
                ?.takeIf { it.isNotBlank() }    // Null Safety para fecha opcional
                ?.let { LocalDate.parse(it) }   // let: sólo si no es nulo/blank

            vm.add(title, date, description)
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}