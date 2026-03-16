package com.jason.bus.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.jason.bus.data.model.BusStop
import com.jason.bus.databinding.ItemBusStopBinding

class BusStopAdapter(
    private val onStopClick: (BusStop) -> Unit
) : ListAdapter<BusStop, BusStopAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemBusStopBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: BusStop) {
            binding.tvStopName.text = item.nodeNm
            binding.tvStopNo.text = "정류소 번호: ${item.nodeNo}"
            binding.root.setOnClickListener { onStopClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBusStopBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<BusStop>() {
        override fun areItemsTheSame(oldItem: BusStop, newItem: BusStop) =
            oldItem.nodeId == newItem.nodeId

        override fun areContentsTheSame(oldItem: BusStop, newItem: BusStop) =
            oldItem == newItem
    }
}
