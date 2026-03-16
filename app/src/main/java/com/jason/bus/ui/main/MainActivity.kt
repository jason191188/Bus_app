package com.jason.bus.ui.main

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jason.bus.BuildConfig
import com.jason.bus.data.model.BusStop
import com.jason.bus.data.model.Region
import com.jason.bus.databinding.ActivityMainBinding
import com.jason.bus.ui.adapter.BusArrivalAdapter
import com.jason.bus.ui.adapter.BusStopAdapter
import com.jason.bus.util.UiState
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    private val busStopAdapter = BusStopAdapter { stop -> onStopSelected(stop) }
    private val busArrivalAdapter = BusArrivalAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRegionSpinner()
        setupViews()
        observeViewModel()
    }

    private fun setupRegionSpinner() {
        val regions = Region.entries
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, regions.map { it.label })
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerRegion.adapter = adapter

        binding.spinnerRegion.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                viewModel.selectedRegion.value = regions[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun setupViews() {
        binding.rvBusStops.adapter = busStopAdapter
        binding.rvBusArrivals.adapter = busArrivalAdapter

        binding.etSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                searchBusStop()
                true
            } else false
        }

        binding.btnSearch.setOnClickListener { searchBusStop() }

        binding.btnBack.setOnClickListener {
            showStopList()
            viewModel.clearArrivals()
        }
    }

    private fun searchBusStop() {
        val query = binding.etSearch.text.toString().trim()
        if (query.isEmpty()) {
            Toast.makeText(this, "정류소명을 입력해주세요.", Toast.LENGTH_SHORT).show()
            return
        }
        val apiKey = if (viewModel.selectedRegion.value.isSeoul) BuildConfig.SEOUL_BUS_API_KEY
                     else BuildConfig.BUS_API_KEY
        viewModel.searchBusStop(apiKey, query)
    }

    private fun onStopSelected(stop: BusStop) {
        showArrivalList(stop.nodeNm)
        val apiKey = if (viewModel.selectedRegion.value.isSeoul) BuildConfig.SEOUL_BUS_API_KEY
                     else BuildConfig.BUS_API_KEY
        viewModel.getBusArrival(apiKey, stop.nodeId)
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.busStops.collect { state ->
                when (state) {
                    is UiState.Idle -> {}
                    is UiState.Loading -> showLoading(true)
                    is UiState.Success -> {
                        showLoading(false)
                        busStopAdapter.submitList(state.data)
                        if (state.data.isEmpty()) {
                            Toast.makeText(this@MainActivity, "검색 결과가 없습니다.", Toast.LENGTH_SHORT).show()
                        }
                    }
                    is UiState.Error -> {
                        showLoading(false)
                        Toast.makeText(this@MainActivity, state.message, Toast.LENGTH_LONG).show()
                    }
                }
            }
        }

        lifecycleScope.launch {
            viewModel.busArrivals.collect { state ->
                when (state) {
                    is UiState.Idle -> {}
                    is UiState.Loading -> showLoading(true)
                    is UiState.Success -> {
                        showLoading(false)
                        busArrivalAdapter.submitList(state.data)
                        if (state.data.isEmpty()) {
                            Toast.makeText(this@MainActivity, "도착 예정 버스가 없습니다.", Toast.LENGTH_SHORT).show()
                        }
                    }
                    is UiState.Error -> {
                        showLoading(false)
                        Toast.makeText(this@MainActivity, state.message, Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    private fun showStopList() {
        binding.rvBusStops.visibility = View.VISIBLE
        binding.rvBusArrivals.visibility = View.GONE
        binding.btnBack.visibility = View.GONE
        binding.tvSelectedStop.visibility = View.GONE
    }

    private fun showArrivalList(stopName: String) {
        binding.rvBusStops.visibility = View.GONE
        binding.rvBusArrivals.visibility = View.VISIBLE
        binding.btnBack.visibility = View.VISIBLE
        binding.tvSelectedStop.text = stopName
        binding.tvSelectedStop.visibility = View.VISIBLE
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
