package com.example.rectangulo.vista

import com.example.rectangulo.contrato.RectanguloContrato

class rectanguloVista: RectanguloContrato.RectanguloVista {

    private lateinit var presenter: RectanguloContrato.RectanguloPresentador

    fun setPresentador(presentador: RectanguloContrato.RectanguloPresentador){
        presenter=presentador
    }

    fun inicio(){
        println("Calculadora de rectángulo")
        println("Captura la base: ")
        val b=readln().toFloat()
        println("Captura la altura: ")
        val a=readln().toFloat()

        println("... Menu de opciones ...")
        println("[1] Calcular Area...")
        println("[2] Calcular Perimetro...")
        println("[3] Salir")
        val op: String =readln().toString()

        when(op){
            "1"->presenter.CalcularArea(b,a)
            "2"->presenter.CalcularPerimetro(b,a)
            "3"->return
        }
    }

    override fun ShowArea(area: Float) {
        println("El Area del Rectangulo es : ${area} m2")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El perimetro del Rectangulo es : ${perimetro}")
    }

    override fun ShowError() {
        println("Los lados capturados no forman un triangulo...")
    }

}