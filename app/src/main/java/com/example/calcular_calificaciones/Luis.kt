package com.example.calcular_calificaciones

fun main()
{
    val cal = VerificarCalf()
    println("Ingrese las calificaciones: ")
    for(i in 1..7)
    {
        var entrada: String?
        var calificacion: Float
        do{
            println("Ingresa la calificación: $i")
            entrada = readLine()
        }while(entrada.isNullOrBlank())
        calificacion = entrada.toFloat()
        cal.aggCalificacion(calificacion)
    }
    cal.imprimirCalf()
}