package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestServir {

	public static void main(String[] args) {

		Maquina rubia = new Maquina("Pilsener", "Cerveza Rubia", 0.02, 10000, 0, "c5432");
		
		System.out.println(".....Estado Inicial.....");

		rubia.imprimir();
		
		System.out.println(".....Llenando Maquina.....");
		
		rubia.recargarCerveza(7000);
		
		rubia.imprimir();
		
		System.out.println(".....Servir 1000ml.....");
		
		double valor = rubia.servirCerveza(1000);
		
		System.out.println(".....Valor a Pagar.....");
		
		System.out.println( valor);
		
		rubia.imprimir();
		
		valor = rubia.servirCerveza(2000);
		
		System.out.println(".....Valor a Pagar.....");
		
		System.out.println( valor);
		
		rubia.imprimir();
		
		valor = rubia.servirCerveza(6000);
		
		System.out.println(".....Valor a Pagar.....");
		
		System.out.println( valor);
		
		rubia.imprimir();
	}

}
