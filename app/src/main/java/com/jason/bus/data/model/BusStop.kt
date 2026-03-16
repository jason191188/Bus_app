package com.jason.bus.data.model

import com.google.gson.annotations.SerializedName

data class BusStopResponse(
    @SerializedName("response") val response: BusStopResponseBody
)

data class BusStopResponseBody(
    @SerializedName("header") val header: BusHeader,
    @SerializedName("body") val body: BusStopBody
)

data class BusStopBody(
    @SerializedName("items") val items: BusStopItems?,
    @SerializedName("numOfRows") val numOfRows: Int,
    @SerializedName("pageNo") val pageNo: Int,
    @SerializedName("totalCount") val totalCount: Int
)

data class BusStopItems(
    @SerializedName("item") val item: List<BusStop>
)

data class BusStop(
    @SerializedName("nodeId") val nodeId: String = "",        // 정류소 ID
    @SerializedName("nodeNm") val nodeNm: String = "",        // 정류소명
    @SerializedName("nodeNo") val nodeNo: String = "",        // 정류소 번호
    @SerializedName("cityCode") val cityCode: Int = 0,        // 도시 코드
    @SerializedName("gpslati") val gpslati: Double = 0.0,    // 위도
    @SerializedName("gpslong") val gpslong: Double = 0.0     // 경도
)
