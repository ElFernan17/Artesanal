package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestLlenar {

	public static void main(String[] args) {

		Maquina rubia = new Maquina("Pilsener", "Cerveza Rubia", 0.2, 10000, 7500, "c5432");
		
		rubia.imprimir();
		
		rubia.llenarMaquina();
		
		rubia.imprimir();
		
	}

}
