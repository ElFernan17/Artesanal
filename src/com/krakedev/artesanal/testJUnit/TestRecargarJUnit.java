package com.krakedev.artesanal.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Maquina;

public class TestRecargarJUnit {

	@Test
	public void testRecargaExitosa() {
		
		Maquina rubia = new Maquina("pilsene", "cerveza", 0.02, 8000, 0, "c5432" );	
		
		boolean resultado = rubia.recargarCerveza(3000);
		
		assertTrue(resultado);
		assertEquals(3000, rubia.getCantidadActual(), 0.00001);
	}
	
	@Test
	public void testRecargaFallidaPorDesborde() {
		
		Maquina negra = new Maquina("pilsene", "cerveza", 0.02, 8000, 0, "c5432" );	
		
		negra.recargarCerveza(7000);
		
		boolean resultado = negra.recargarCerveza(1000);
		
		assertTrue(resultado);
		assertEquals(3000, negra.getCantidadActual(), 0.00001);
	}
	
}
