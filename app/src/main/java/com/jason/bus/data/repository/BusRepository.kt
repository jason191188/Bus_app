package com.jason.bus.data.repository

import com.jason.bus.data.api.RetrofitClient
import com.jason.bus.data.model.BusArrival
import com.jason.bus.data.model.BusStop
import com.jason.bus.data.model.Region
import com.jason.bus.util.UiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class BusRepository {

    private val nationalApi = RetrofitClient.busApiService
    private val seoulApi = RetrofitClient.seoulBusApiService

    suspend fun searchBusStop(
        apiKey: String,
        region: Region,
        stopName: String
    ): UiState<List<BusStop>> = withContext(Dispatchers.IO) {
        try {
            if (region.isSeoul) {
                val response = seoulApi.searchBusStop(serviceKey = apiKey, stSrch = stopName)
                val rows = response.stationByName?.row ?: emptyList()
                val stops = rows.map { stop ->
                    BusStop(nodeId = stop.arsId, nodeNm = stop.stationNm, nodeNo = stop.arsId)
                }
                UiState.Success(stops)
            } else {
                val response = nationalApi.searchBusStop(
                    serviceKey = apiKey,
                    cityCode = region.cityCode,
                    nodeNm = stopName
                )
                val items = response.response.body.items?.item ?: emptyList()
                UiState.Success(items)
            }
        } catch (e: Exception) {
            UiState.Error(e.message ?: "정류소 검색 중 오류가 발생했습니다.")
        }
    }

    suspend fun getBusArrival(
        apiKey: String,
        region: Region,
        nodeId: String
    ): UiState<List<BusArrival>> = withContext(Dispatchers.IO) {
        try {
            if (region.isSeoul) {
                val response = seoulApi.getBusArrival(serviceKey = apiKey, arsId = nodeId)
                val rows = response.stationByUid?.row ?: emptyList()
                val arrivals = rows.map { arrival ->
                    BusArrival(
                        routeId = arrival.busRouteId,
                        routeNo = arrival.busRouteNm,
                        carNo = arrival.plainNo1,
                        lowPlate = if (arrival.low1 == "1") 1 else 0,
                        arrMsg1 = arrival.arrmsg1,
                        arrMsg2 = arrival.arrmsg2
                    )
                }
                UiState.Success(arrivals)
            } else {
                val response = nationalApi.getBusArrival(
                    serviceKey = apiKey,
                    cityCode = region.cityCode,
                    nodeId = nodeId
                )
                val items = response.response.body.items?.item ?: emptyList()
                UiState.Success(items)
            }
        } catch (e: Exception) {
            UiState.Error(e.message ?: "버스 도착 정보를 불러오는 중 오류가 발생했습니다.")
        }
    }
}
