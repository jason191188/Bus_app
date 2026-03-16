package com.jason.bus.util

import com.google.gson.*
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type

/**
 * data.go.kr API는 결과가 1건이면 item을 객체로, 2건 이상이면 배열로 반환합니다.
 * 이 Deserializer는 두 경우 모두 List로 변환합니다.
 */
class SingleOrListDeserializer<T>(private val clazz: Class<T>) : JsonDeserializer<List<T>> {

    override fun deserialize(json: JsonElement, typeOfT: Type, context: JsonDeserializationContext): List<T> {
        return when {
            json.isJsonArray -> json.asJsonArray.map { context.deserialize(it, clazz) }
            json.isJsonObject -> listOf(context.deserialize(json, clazz))
            else -> emptyList()
        }
    }

    companion object {
        inline fun <reified T> listType(): Type {
            return object : ParameterizedType {
                override fun getActualTypeArguments() = arrayOf(T::class.java)
                override fun getRawType() = List::class.java
                override fun getOwnerType() = null
            }
        }
    }
}
