package com.krakedev.figuras.test;

import com.krakedev.figuras.*;

public class TestFiguras {
	public static void main(String[] args) {

		Figura cuadrado = new Cuadrado("Cuadrado", "Rojo", 5);
		Figura triangulo = new Triangulo("Triángulo", "Azul");
		Figura rectangulo = new Rectangulo("Rectángulo", "Verde", 4, 6);

		System.out.println(cuadrado);
		System.out.println(triangulo);
		System.out.println(rectangulo);
	}
}