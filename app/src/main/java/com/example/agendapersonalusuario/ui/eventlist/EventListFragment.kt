package com.example.agendapersonalusuario.ui.eventlist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.agendapersonalusuario.R
import com.example.agendapersonalusuario.databinding.FragmentEventListBinding
import androidx.fragment.app.activityViewModels
import com.example.agendapersonalusuario.ui.EventViewModel

class EventListFragment : Fragment() {

    private var _binding: FragmentEventListBinding? = null
    private val binding get() = _binding!!

    private val vm: EventViewModel by activityViewModels()
    private lateinit var adapter: EventAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentEventListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Inicializa el adapter (vacío por ahora)
        adapter = EventAdapter(emptyList()) { event ->
            // TODO: navegar a la vista de detalle cuando se haga clic en un evento
        }

        // 2. Configura el RecyclerView
        binding.rvEvents.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEvents.adapter = adapter

        // 3. Observa la lista compartida del ViewModel
        vm.events.observe(viewLifecycleOwner) { list ->
            adapter.submit(list)
        }

        // 4. Configura el botón para añadir un nuevo evento
        binding.btnAdd.setOnClickListener {
            findNavController().navigate(R.id.action_list_to_form)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}