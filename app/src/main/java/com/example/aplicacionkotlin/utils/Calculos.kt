package com.example.aplicacionkotlin.utils
// importo funciones matematicas
import kotlin.math.*
import kotlin.math.PI


// Reglas de negocio de despacho
fun calcularDespacho(totalCompra: Double, distanciaKm: Int): Double {
    return when {
        distanciaKm > 20 -> -1.0                 // fuera de cobertura
        totalCompra >= 50000 -> 0.0              // gratis
        totalCompra >= 25000 -> 150.0 * distanciaKm
        else -> 300.0 * distanciaKm
    }
}

// Conversión a radianes (para el punto b) del enunciado)
fun convertirRadianes(grados: Double): Double = grados * (PI / 180.0)


// creamos una simpatica funcion donde recibe los parametros de LAtitud y longitud
fun calcularDistanciaGrados(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
    val R = 6371.0
    val phi1 = Math.toRadians(lat1)
    val lam1 = Math.toRadians(lon1)
    val phi2 = Math.toRadians(lat2)
    val lam2 = Math.toRadians(lon2)

    val dPhi = phi2 - phi1
    val dLam = lam2 - lam1

    val a = sin(dPhi / 2).pow(2) +
            cos(phi1) * cos(phi2) * sin(dLam / 2).pow(2)
    val c = 2 * atan2(sqrt(a), sqrt(1 - a))
    return R * c
}