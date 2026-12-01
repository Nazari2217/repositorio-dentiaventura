package com.example.dentiaventura.util

import java.util.Locale
import java.util.TimeZone

fun formatarTempo(segundos: Int): String {
    val minutos = segundos / 60
    val restantes = segundos % 60
    return String.format(Locale.getDefault(), "%02d:%02d", minutos, restantes)
}

/** Número do dia (dias desde 1970) no fuso local. Evita java.time, que exige API 26. */
fun diaLocal(
    millis: Long = System.currentTimeMillis(),
    fuso: TimeZone = TimeZone.getDefault()
): Long = (millis + fuso.getOffset(millis)) / 86_400_000L
