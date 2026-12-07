package com.krakedev.artesanal;

public class Maquina {

	private String cerveza;
	private String descripcion;
	private double precioPorMl;
	private double capacidadMaxima;
	private double cantidadActual;
	private String codigo;

	public Maquina(String cerveza, String descripcion, double precioPorMl, double capacidadMaxima,
			double cantidadActual, String codigo) {

		this.cerveza = cerveza;
		this.descripcion = descripcion;
		this.precioPorMl = precioPorMl;
		this.capacidadMaxima = capacidadMaxima;
		this.cantidadActual = cantidadActual;
		this.codigo = codigo;

	}

	public String getCerveza() {
		return cerveza;
	}

	public void setCerveza(String cerveza) {
		this.cerveza = cerveza;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getPrecioPorMl() {
		return precioPorMl;
	}

	public void setPrecioPorMl(double precioPorMl) {
		this.precioPorMl = precioPorMl;
	}

	public double getCapacidadMaxima() {
		return capacidadMaxima;
	}

	public double getCantidadActual() {
		return cantidadActual;
	}

	public String getCodigo() {
		return codigo;
	}

	public void imprimir() {

		String mensaje = ("  -   Nombre de cerveza: " + cerveza + "  -   Descripcion: " + descripcion
				+ "  -   Precio por ml: " + precioPorMl + "  -   Capaciidad maxima: " + capacidadMaxima
				+ "  -   Capacidad actual: " + cantidadActual + "  -   Codigo: " + codigo);

		System.out.println(mensaje);

	}

	public void llenarMaquina() {

		this.cantidadActual = capacidadMaxima - 100;

	}

	public boolean recargarCerveza(double cantidad) {

		double limitePermitido = capacidadMaxima - 100;

		if (cantidadActual + cantidad <= limitePermitido) {

			cantidadActual = cantidadActual + cantidad;

			return true;
		} else {

			return false;

		}

	}

	public double servirCerveza(double cantidad) {
		
		if (cantidadActual >= cantidad) {
			
			cantidadActual = cantidadActual - cantidad;
			
			double valor;
			
			valor = cantidad * precioPorMl;
			
			return valor;
		} else {
			
			return 0;
			
		}
		}
		
		
		

}
