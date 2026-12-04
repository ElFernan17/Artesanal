package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestRecargar {

	public static void main(String[] args) {
		
		boolean resultado;
		
		
		Maquina rubia = new Maquina("Pilsener", "Cerveza Rubia", 0.2, 10000, 0, "c5432");
		
		System.out.println(".....Estado Inicial.....");
		rubia.imprimir();
		
		resultado = rubia.recargarCerveza(3000);
		
		System.out.println(".....Recarga 1.....");
		
		rubia.imprimir();
		
		System.out.println(".....se Recargo correctamente?? : " + resultado );
		
		
		
		Maquina rubia2 = new Maquina("Corona", "Cerveza Rubia", 0.2, 10000, 5000, "c5432");
		
		System.out.println(".....Estado Inicial.....");
		rubia2.imprimir();
		
		resultado = rubia2.recargarCerveza(5000);
		
		System.out.println(".....Recarga 2.....");
		
		rubia2.imprimir();
		
		System.out.println(".....se Recargo correctamente?? : " + resultado );

	}

}
