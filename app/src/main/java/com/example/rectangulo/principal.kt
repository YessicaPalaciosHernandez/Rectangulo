package com.example.rectangulo

import com.example.rectangulo.contrato.RectanguloContrato
import com.example.rectangulo.presentador.rectanguloPresentador
import com.example.rectangulo.vista.rectanguloVista

fun main(){
    var objeto= rectanguloVista()
    var presentador= rectanguloPresentador(objeto)
    objeto.setPresentador(presentador)
    println("Punto de entrada...")
    objeto.inicio()

}