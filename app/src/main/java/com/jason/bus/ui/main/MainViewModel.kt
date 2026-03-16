package com.jason.bus.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jason.bus.data.model.BusArrival
import com.jason.bus.data.model.BusStop
import com.jason.bus.data.model.Region
import com.jason.bus.data.repository.BusRepository
import com.jason.bus.util.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val repository = BusRepository()

    val selectedRegion = MutableStateFlow(Region.SEOUL)

    private val _busStops = MutableStateFlow<UiState<List<BusStop>>>(UiState.Idle)
    val busStops: StateFlow<UiState<List<BusStop>>> = _busStops

    private val _busArrivals = MutableStateFlow<UiState<List<BusArrival>>>(UiState.Idle)
    val busArrivals: StateFlow<UiState<List<BusArrival>>> = _busArrivals

    fun searchBusStop(apiKey: String, stopName: String) {
        viewModelScope.launch {
            _busStops.value = UiState.Loading
            _busStops.value = repository.searchBusStop(apiKey, selectedRegion.value, stopName)
        }
    }

    fun getBusArrival(apiKey: String, nodeId: String) {
        viewModelScope.launch {
            _busArrivals.value = UiState.Loading
            _busArrivals.value = repository.getBusArrival(apiKey, selectedRegion.value, nodeId)
        }
    }

    fun clearArrivals() {
        _busArrivals.value = UiState.Idle
    }
}
