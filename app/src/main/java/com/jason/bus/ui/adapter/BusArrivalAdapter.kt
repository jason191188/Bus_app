package com.jason.bus.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.jason.bus.data.model.BusArrival
import com.jason.bus.databinding.ItemBusArrivalBinding

class BusArrivalAdapter : ListAdapter<BusArrival, BusArrivalAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemBusArrivalBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: BusArrival) {
            binding.tvRouteNo.text = item.routeNo
            binding.tvLowFloor.visibility =
                if (item.lowPlate == 1) android.view.View.VISIBLE else android.view.View.GONE

            if (item.arrMsg1.isNotEmpty()) {
                // 서울 API: 이미 포맷된 문자열
                binding.tvArrTime.text = item.arrMsg1
                binding.tvRemainStops.text = if (item.arrMsg2.isNotEmpty()) "다음: ${item.arrMsg2}" else ""
            } else {
                // 국토교통부 API: 초 단위 변환
                binding.tvArrTime.text = formatArrTime(item.arrTime)
                binding.tvRemainStops.text = "${item.arrPrevStationCnt}정류장 전"
            }
        }

        private fun formatArrTime(seconds: Int): String {
            return when {
                seconds < 60 -> "곧 도착"
                seconds < 3600 -> "${seconds / 60}분 후"
                else -> "${seconds / 3600}시간 ${(seconds % 3600) / 60}분 후"
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBusArrivalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<BusArrival>() {
        override fun areItemsTheSame(oldItem: BusArrival, newItem: BusArrival) =
            oldItem.routeId == newItem.routeId && oldItem.carNo == newItem.carNo

        override fun areContentsTheSame(oldItem: BusArrival, newItem: BusArrival) =
            oldItem == newItem
    }
}
