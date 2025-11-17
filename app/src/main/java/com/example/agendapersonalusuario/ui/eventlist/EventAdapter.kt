package com.example.agendapersonalusuario.ui.eventlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.agendapersonalusuario.common.formatOrDash
import com.example.agendapersonalusuario.databinding.ItemEventBinding
import com.example.agendapersonalusuario.domain.model.Event

class EventAdapter(
    private var items: List<Event>,
    private val onClick: (Event) -> Unit  // lambda listener (arrow)
) : RecyclerView.Adapter<EventAdapter.VH>() {

    inner class VH(val binding: ItemEventBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding.apply {
            // apply: configurar el binding recién inflado si hiciera falta
        })
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val e = items[position]
        with(holder.binding) {  // with: evita repetir "holder.binding"
            tvTitle.text = e.title
            tvDate.text = e.date.formatOrDash()
            tvDescription.text = e.description ?: ""
            root.setOnClickListener { onClick(e) } // lambda listener
        }
    }

    override fun getItemCount(): Int = items.size

    fun submit(newItems: List<Event>) {
        // also: side effect (podrías loguear tamaños, etc.)
        items = newItems.also { /* Log.d(...) */ }
        notifyDataSetChanged()
    }
}