package com.sebastian.proyectocasas.data

import com.sebastian.proyectocasas.R

data class Casa(val id:Int, val nombre:String, val imagenId:Int, val descripcion:String)

object RepositorioCasas{

    val listaCasas = listOf(
        Casa(1, "Casa Mediterranea", R.drawable.casa1, "Casa luminosa frente al mar"),
        Casa(2, "Casa Rustica", R.drawable.casa2, "Ambiente cálido en la montaña"),
        Casa(3, "Casa Moderna", R.drawable.casa3, "Diseño minimalista y elegante")
    )

    fun getCasaPorId(id: Int): Casa?= listaCasas.find{it.id == id}



   /* fun getCasaPorId(id:Int):Casa?{
        for (casa in listaCasas){
            if(casa.id==id){
                return casa
            }
        }
        return null
    }*/


}

