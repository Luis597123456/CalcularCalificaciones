package com.example.calcular_calificaciones

class VerificarCalf {
    var calificaciones = mutableListOf<Float>()
    fun aggCalificacion(calificacion:Float){
        calificaciones.add(calificacion)
    }
    fun imprimirCalf(){
        println("Las calificaciones son: ")
        for(i in 1 .. calificaciones.size)
            println("La calificación ${i} es: ${calificaciones[i-1]}")
    }

}