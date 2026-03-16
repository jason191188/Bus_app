package com.jason.bus.data.api

import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import com.jason.bus.data.model.BusArrival
import com.jason.bus.data.model.BusItems
import com.jason.bus.data.model.BusStop
import com.jason.bus.data.model.BusStopItems
import com.jason.bus.util.SingleOrListDeserializer
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    private const val BASE_URL = "http://apis.data.go.kr/1613000/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // 서울 API가 Content-Encoding: UTF-8을 잘못 반환해서 OkHttp가 파싱 못하는 문제 해결
    private val seoulEncodingFixInterceptor = okhttp3.Interceptor { chain ->
        val response = chain.proceed(chain.request())
        response.newBuilder()
            .removeHeader("Content-Encoding")
            .build()
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val seoulOkHttpClient = OkHttpClient.Builder()
        .addNetworkInterceptor(seoulEncodingFixInterceptor)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val gson = GsonBuilder()
        .registerTypeAdapter(
            SingleOrListDeserializer.listType<BusStop>(),
            SingleOrListDeserializer(BusStop::class.java)
        )
        .registerTypeAdapter(
            SingleOrListDeserializer.listType<BusArrival>(),
            SingleOrListDeserializer(BusArrival::class.java)
        )
        .registerTypeAdapter(BusStopItems::class.java, JsonDeserializer { json, _, context ->
            if (!json.isJsonObject) null
            else BusStopItems(context.deserialize(json.asJsonObject.get("item"), SingleOrListDeserializer.listType<BusStop>()) ?: emptyList())
        })
        .registerTypeAdapter(BusItems::class.java, JsonDeserializer { json, _, context ->
            if (!json.isJsonObject) null
            else BusItems(context.deserialize(json.asJsonObject.get("item"), SingleOrListDeserializer.listType<BusArrival>()) ?: emptyList())
        })
        .create()

    val busApiService: BusApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(BusApiService::class.java)
    }

    val seoulBusApiService: SeoulBusApiService by lazy {
        Retrofit.Builder()
            .baseUrl("http://ws.bus.go.kr/api/rest/")
            .client(seoulOkHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SeoulBusApiService::class.java)
    }
}
