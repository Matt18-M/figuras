package com.krakedev.figuras.test;

import com.krakedev.figuras.*;

public class TestGraficar {

	public static void main(String[] args) {

		Graficador graficador = new Graficador();

		Figura cuadrado = new Cuadrado("Cuadrado", "Rojo", 5);
		Figura rectangulo = new Rectangulo("Rectángulo", "Azul", 4, 8);
		Figura hexagono = new Hexagono("Hexágono", "Amarillo", 6);

		graficador.graficar(cuadrado);
		graficador.graficar(rectangulo);
		graficador.graficar(hexagono);
	}
}