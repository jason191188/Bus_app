package com.jason.bus.data.api

import com.jason.bus.data.model.SeoulArrivalResponse
import com.jason.bus.data.model.SeoulStopResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SeoulBusApiService {

    @GET("stationinfo/getStationByName")
    suspend fun searchBusStop(
        @Query("ServiceKey") serviceKey: String,
        @Query("stSrch") stSrch: String,
        @Query("resultType") resultType: String = "json"
    ): SeoulStopResponse

    @GET("stationinfo/getStationByUid")
    suspend fun getBusArrival(
        @Query("ServiceKey") serviceKey: String,
        @Query("arsId") arsId: String,
        @Query("resultType") resultType: String = "json"
    ): SeoulArrivalResponse
}
