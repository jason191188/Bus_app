package com.jason.bus.data.model

import com.google.gson.annotations.SerializedName

data class SeoulStopResponse(
    @SerializedName("StationByName") val stationByName: SeoulStopResult?
)

data class SeoulStopResult(
    @SerializedName("list_total_count") val totalCount: Int = 0,
    @SerializedName("RESULT") val result: SeoulResult,
    @SerializedName("row") val row: List<SeoulBusStop>?
)

data class SeoulArrivalResponse(
    @SerializedName("StationByUid") val stationByUid: SeoulArrivalResult?
)

data class SeoulArrivalResult(
    @SerializedName("list_total_count") val totalCount: Int = 0,
    @SerializedName("RESULT") val result: SeoulResult,
    @SerializedName("row") val row: List<SeoulBusArrival>?
)

data class SeoulResult(
    @SerializedName("CODE") val code: String = "",
    @SerializedName("MESSAGE") val message: String = ""
)

data class SeoulBusStop(
    @SerializedName("stationId") val stationId: String = "",
    @SerializedName("stationNm") val stationNm: String = "",
    @SerializedName("arsId") val arsId: String = "",
    @SerializedName("gpsX") val gpsX: String = "",
    @SerializedName("gpsY") val gpsY: String = ""
)

data class SeoulBusArrival(
    @SerializedName("busRouteId") val busRouteId: String = "",
    @SerializedName("busRouteNm") val busRouteNm: String = "",
    @SerializedName("arrmsg1") val arrmsg1: String = "",
    @SerializedName("arrmsg2") val arrmsg2: String = "",
    @SerializedName("plainNo1") val plainNo1: String = "",
    @SerializedName("low1") val low1: String = "0"
)
