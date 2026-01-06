package com.example.corrutinas4

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun obtenerTemperatura(): Int {
    delay(1000)
    return 22
}

suspend fun obtenerHumedad(): Int {
    delay(1200)
    return 60
}

suspend fun obtenerViento(): Int {
    delay(800)
    return 15
}

fun main() = runBlocking {
    val tiempo = measureTimeMillis {
        val temp = async { obtenerTemperatura() }
        val hum = async { obtenerHumedad() }
        val viento = async { obtenerViento() }

        println("Temp: ${temp.await()}°C")
        println("Humedad: ${hum.await()}%")
        println("Viento: ${viento.await()} km/h")
    }

    println("Tiempo total: $tiempo ms")
}