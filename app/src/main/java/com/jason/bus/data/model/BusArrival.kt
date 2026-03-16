package com.jason.bus.data.model

import com.google.gson.annotations.SerializedName

data class BusArrivalResponse(
    @SerializedName("response") val response: BusResponse
)

data class BusResponse(
    @SerializedName("header") val header: BusHeader,
    @SerializedName("body") val body: BusBody
)

data class BusHeader(
    @SerializedName("resultCode") val resultCode: String,
    @SerializedName("resultMsg") val resultMsg: String
)

data class BusBody(
    @SerializedName("items") val items: BusItems?,
    @SerializedName("numOfRows") val numOfRows: Int,
    @SerializedName("pageNo") val pageNo: Int,
    @SerializedName("totalCount") val totalCount: Int
)

data class BusItems(
    @SerializedName("item") val item: List<BusArrival>
)

data class BusArrival(
    @SerializedName("routeId") val routeId: String = "",
    @SerializedName("routeNo") val routeNo: String = "",
    @SerializedName("routeType") val routeType: String = "",
    @SerializedName("arrTime") val arrTime: Int = 0,
    @SerializedName("arrPrevStationCnt") val arrPrevStationCnt: Int = 0,
    @SerializedName("carNo") val carNo: String = "",
    @SerializedName("lowPlate") val lowPlate: Int = 0,
    val arrMsg1: String = "",  // 포맷된 도착 메시지 (서울 API)
    val arrMsg2: String = ""   // 두 번째 버스 도착 메시지 (서울 API)
)
