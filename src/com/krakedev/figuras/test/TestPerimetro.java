package com.krakedev.figuras.test;

import com.krakedev.figuras.*;

public class TestPerimetro {
	public static void main(String[] args) {

		Cuadrado c = new Cuadrado("C1", "Rojo", 5);
		Rectangulo r = new Rectangulo("R1", "Azul", 4, 6);

		System.out.println("Perímetro cuadrado: " + c.calcularPerimetro());
		System.out.println("Perímetro rectángulo: " + r.calcularPerimetro());
	}
}