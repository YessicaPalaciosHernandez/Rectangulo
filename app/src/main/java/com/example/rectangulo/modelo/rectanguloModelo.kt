package com.example.rectangulo.modelo

import com.example.rectangulo.contrato.RectanguloContrato


class rectanguloModelo: RectanguloContrato.RectanguloModelo {
    override fun CalcularArea(base:Float, altura:Float):Float{
        val area:Float=base*altura
        return area
    }

    override fun CalcularPerimetro(base: Float, altura: Float): Float {
        val perimetro:Float=2*(base+altura)
        return perimetro
    }

    override fun ValidarTipo(base: Float, altura: Float): Boolean {
        if(base==altura){
            return false
        }
        else{
            return true
        }
    }


}