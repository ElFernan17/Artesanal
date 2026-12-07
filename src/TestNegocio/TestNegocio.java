package TestNegocio;

import com.krakedev.artesanal.Maquina;
import com.krakedev.artesanal.Negocio;

public class TestNegocio {

	public static void main(String[] args) {
		
		Maquina Ma1 = new Maquina("Pilsener", "Cerveza Rubia", 0.02, 8000, 5000, "c5432");
		
		Negocio n1 = new Negocio("mi negocio", Ma1);
		
		System.out.println("Nombre: " + n1.getNombre());
		System.out.println("Maquina: " + n1.getMaquinaA());

		Maquina m1 = n1.getMaquinaA();
		double capacidad = m1.getCapacidadMaxima();
	}

}
