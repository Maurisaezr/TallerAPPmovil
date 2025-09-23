package com.example.aplicacionkotlin.utils
import kotlin.math.*

fun calcularDespacho(totalCompra: Double, distanciaKm: Int): Double = when {
    distanciaKm > 20 -> -1.0
    totalCompra >= 50000 -> 0.0
    totalCompra >= 25000 -> 150.0 * distanciaKm
    else -> 300.0 * distanciaKm
}

fun convertirRadianes(grados: Double): Double = grados * (Math.PI / 180.0)

fun calcularDistanciaGrados(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
    val R = 6371.0
    val phi1 = Math.toRadians(lat1); val lam1 = Math.toRadians(lon1)
    val phi2 = Math.toRadians(lat2); val lam2 = Math.toRadians(lon2)
    val dPhi = phi2 - phi1
    val dLam = lam2 - lam1
    val a = sin(dPhi / 2).pow(2) + cos(phi1) * cos(phi2) * sin(dLam / 2).pow(2)
    val c = 2 * atan2(sqrt(a), sqrt(1 - a))
    return R * c
}
