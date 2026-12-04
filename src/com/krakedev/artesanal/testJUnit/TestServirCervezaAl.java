package com.krakedev.artesanal.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Maquina;

public class TestServirCervezaAl {

	// Tolerancia para comparar valores double
	private static final double DELTA = 0.0001;

	private Maquina maquina;

	// Máquina base: 1000 ml disponibles, $0.05 por ml, capacidad máxima 5000 ml
	@BeforeEach
	public void preparar() {
		maquina = new Maquina("Pilsener", "Cerveza artesanal rubia", 0.05, 5000, 1000, "MQ-001");
	}

	// Caso 1: hay suficiente cerveza, se sirve y se retorna el valor a pagar
	@Test
	public void servirCantidadMenorALaDisponible_retornaValorAPagar() {
		double valor = maquina.servirCerveza(300);

		// 300 ml * 0.05 = 15.0
		assertEquals(15.0, valor, DELTA);
	}

	// Caso 2: al servir correctamente, se resta la cantidad de la cantidad actual
	@Test
	public void servirCantidadMenorALaDisponible_restaDeCantidadActual() {
		maquina.servirCerveza(300);

		// 1000 - 300 = 700
		assertEquals(700.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 3: se pide exactamente lo que hay disponible, debe servirse todo
	@Test
	public void servirExactamenteLaCantidadDisponible_retornaValorYQuedaEnCero() {
		double valor = maquina.servirCerveza(1000);

		// 1000 ml * 0.05 = 50.0
		assertEquals(50.0, valor, DELTA);
		assertEquals(0.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 4: se pide más de lo disponible, no se sirve y retorna 0
	@Test
	public void servirMasDeLoDisponible_retornaCero() {
		double valor = maquina.servirCerveza(1500);

		assertEquals(0.0, valor, DELTA);
	}

	// Caso 5: si no se sirve nada, la cantidad actual no cambia
	@Test
	public void servirMasDeLoDisponible_noModificaCantidadActual() {
		maquina.servirCerveza(1500);

		assertEquals(1000.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 6: se pide apenas un poco más de lo disponible (caso límite)
	@Test
	public void servirUnPocoMasDeLoDisponible_noSirveNada() {
		double valor = maquina.servirCerveza(1000.01);

		assertEquals(0.0, valor, DELTA);
		assertEquals(1000.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 7: máquina vacía, cualquier pedido positivo no se puede servir
	@Test
	public void servirEnMaquinaVacia_retornaCeroYNoCambiaCantidad() {
		Maquina vacia = new Maquina("Stout", "Cerveza oscura", 0.08, 3000, 0, "MQ-002");

		double valor = vacia.servirCerveza(100);

		assertEquals(0.0, valor, DELTA);
		assertEquals(0.0, vacia.getCantidadActual(), DELTA);
	}

	// Caso 8: pedir 0 ml no resta nada y el valor a pagar es 0
	@Test
	public void servirCeroMililitros_retornaCeroYNoCambiaCantidad() {
		double valor = maquina.servirCerveza(0);

		assertEquals(0.0, valor, DELTA);
		assertEquals(1000.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 9: varios servicios consecutivos acumulan el descuento y los valores
	@Test
	public void servirVariasVeces_descuentaAcumuladoYCalculaCadaValor() {
		double valor1 = maquina.servirCerveza(200); // 10.0
		double valor2 = maquina.servirCerveza(300); // 15.0

		assertEquals(10.0, valor1, DELTA);
		assertEquals(15.0, valor2, DELTA);
		// 1000 - 200 - 300 = 500
		assertEquals(500.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 10: un pedido fallido no impide servir luego una cantidad válida
	@Test
	public void servirDespuesDeUnPedidoFallido_funcionaNormalmente() {
		double fallido = maquina.servirCerveza(5000);
		double valido = maquina.servirCerveza(400);

		assertEquals(0.0, fallido, DELTA);
		assertEquals(20.0, valido, DELTA);
		assertEquals(600.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 11: después de servir hasta agotar, un nuevo pedido ya no se sirve
	@Test
	public void servirDespuesDeAgotarLaCerveza_retornaCero() {
		maquina.servirCerveza(1000);

		double valor = maquina.servirCerveza(50);

		assertEquals(0.0, valor, DELTA);
		assertEquals(0.0, maquina.getCantidadActual(), DELTA);
	}

	// Caso 12: el valor a pagar depende del precio por ml (precio con decimales)
	@Test
	public void servirConPrecioDecimal_calculaValorCorrecto() {
		Maquina otra = new Maquina("IPA", "Cerveza amarga", 0.075, 4000, 2000, "MQ-003");

		double valor = otra.servirCerveza(250);

		// 250 * 0.075 = 18.75
		assertEquals(18.75, valor, DELTA);
		assertEquals(1750.0, otra.getCantidadActual(), DELTA);
	}

	// Caso 13: cantidad decimal de mililitros
	@Test
	public void servirCantidadDecimal_calculaValorYDescuentaCorrectamente() {
		double valor = maquina.servirCerveza(150.5);

		// 150.5 * 0.05 = 7.525
		assertEquals(7.525, valor, DELTA);
		assertEquals(849.5, maquina.getCantidadActual(), DELTA);
	}

	// Caso 14: precio por ml en 0, se sirve pero no hay nada que pagar
	@Test
	public void servirConPrecioCero_sirveYRetornaCero() {
		Maquina gratis = new Maquina("Promo", "Cerveza de cortesia", 0.0, 2000, 500, "MQ-004");

		double valor = gratis.servirCerveza(100);

		assertEquals(0.0, valor, DELTA);
		// Aquí sí se sirvió: la cantidad actual disminuye
		assertEquals(400.0, gratis.getCantidadActual(), DELTA);
	}

	// Caso 15: servir no modifica la capacidad máxima ni el precio por ml
	@Test
	public void servirCerveza_noAlteraCapacidadMaximaNiPrecio() {
		maquina.servirCerveza(300);

		assertEquals(5000.0, maquina.getCapacidadMaxima(), DELTA);
		assertEquals(0.05, maquina.getPrecioPorMl(), DELTA);
	}

	// Caso 16: máquina llenada con llenarMaquina(), luego se sirve
	@Test
	public void servirDespuesDeLlenarMaquina_funcionaConLaCantidadResultante() {
		Maquina m = new Maquina("Lager", "Cerveza suave", 0.05, 5000, 0, "MQ-005");
		m.llenarMaquina();
		double disponible = m.getCantidadActual();

		double valor = m.servirCerveza(500);

		assertEquals(25.0, valor, DELTA);
		assertEquals(disponible - 500, m.getCantidadActual(), DELTA);
	}
}