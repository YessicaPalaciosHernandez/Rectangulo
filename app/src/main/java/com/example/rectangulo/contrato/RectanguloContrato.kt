package com.example.rectangulo.contrato

interface RectanguloContrato {

    interface RectanguloVista{
        fun ShowArea(area:Float)
        fun ShowPerimetro(perimetro:Float)
        fun ShowError()
    }

    interface RectanguloModelo{
        fun CalcularArea(base:Float,altura:Float): Float
        fun CalcularPerimetro(base:Float, altura:Float): Float
        fun ValidarTipo(base:Float, altura:Float): Boolean

    }

    interface RectanguloPresentador{
        fun CalcularArea(base:Float,altura:Float)
        fun CalcularPerimetro(base:Float, altura:Float)
    }
}