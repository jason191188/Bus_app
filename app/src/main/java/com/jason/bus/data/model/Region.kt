package com.jason.bus.data.model

enum class Region(val label: String, val cityCode: Int) {
    SEOUL("서울", 0),
    BUSAN("부산", 21),
    DAEGU("대구", 22),
    INCHEON("인천", 23),
    GWANGJU("광주", 24),
    CHANGWON("창원", 25),
    DAEJEON("대전", 26),
    ULSAN("울산", 27);

    val isSeoul get() = this == SEOUL
}
