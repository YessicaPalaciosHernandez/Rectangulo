package com.example.rectangulo.presentador

import com.example.rectangulo.contrato.RectanguloContrato
import com.example.rectangulo.modelo.rectanguloModelo

class rectanguloPresentador(private val vista: RectanguloContrato.RectanguloVista):
    RectanguloContrato.RectanguloPresentador {

    private val modelo: RectanguloContrato.RectanguloModelo= rectanguloModelo()

    override fun CalcularArea(base:Float,altura:Float){
        if(modelo.ValidarTipo(base,altura)){
            val area=modelo.CalcularArea(base,altura)
            vista.ShowArea(area)
        }
        else{
            vista.ShowError()
        }
    }

    override fun CalcularPerimetro(base:Float,altura:Float){
        if(modelo.ValidarTipo(base,altura)){
           val perimetro=modelo.CalcularPerimetro(base, altura)
           vista.ShowPerimetro(perimetro)
        }
        else{
            vista.ShowError()
        }
    }


}