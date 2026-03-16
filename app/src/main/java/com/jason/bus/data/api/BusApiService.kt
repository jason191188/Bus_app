package com.jason.bus.data.api

import com.jason.bus.data.model.BusArrivalResponse
import com.jason.bus.data.model.BusStopResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface BusApiService {

    /**
     * 정류소명으로 정류소 목록 조회
     * 국토교통부 버스정류소정보조회 API
     */
    @GET("BusSttnInfoInqireService/getSttnNoList")
    suspend fun searchBusStop(
        @Query("serviceKey") serviceKey: String,
        @Query("pageNo") pageNo: Int = 1,
        @Query("numOfRows") numOfRows: Int = 20,
        @Query("_type") type: String = "json",
        @Query("cityCode") cityCode: Int,
        @Query("nodeNm") nodeNm: String
    ): BusStopResponse

    /**
     * 정류소별 도착예정정보 조회
     * 국토교통부 버스도착정보조회 API
     */
    @GET("ArvlInfoInqireService/getSttnAcctoArvlPrearngeInfoList")
    suspend fun getBusArrival(
        @Query("serviceKey") serviceKey: String,
        @Query("pageNo") pageNo: Int = 1,
        @Query("numOfRows") numOfRows: Int = 20,
        @Query("_type") type: String = "json",
        @Query("cityCode") cityCode: Int,
        @Query("nodeId") nodeId: String
    ): BusArrivalResponse
}
