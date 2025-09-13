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
    fun reprobados()
    {
        var rep: Int= 0
        for (i in calificaciones)
        {
            if(i<7.0f)
            {
                rep++
            }
        }
        println(rep)
    }
    fun aprobados()
    {
        var apr: Int= 0
        for (i in calificaciones)
        {
            if(i<7.0f)
            {
                apr++
            }
        }
        println(apr)
    }
    fun calcularProm()
    {
        var cal = calificaciones.average()
        var calf = String.format("%.2f",cal)
        println("El promedio total de las calificaciones es: ${calf}")
    }
    fun obtCalificacioMax()
    {
        var max = calificaciones.maxOrNull()
        println("La calificación máxima es: ${max}")
    }
    fun obtCalificacioMin()
    {
        var min = calificaciones.minOrNull()
        println("La calificación mínima es: ${min}")
    }
}