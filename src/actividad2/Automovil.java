package actividad2;

public class Automovil {

	String marca;
	String modelo;
	String nombreDueno;

	boolean estaEncendido;
	boolean estaAbierto;
	boolean estaVacio = true;

	int kilometraje = 0;
	int nivelCombustible = 0;


	public void llenarTanque() {
		estaVacio = false;
		nivelCombustible = 100;

	}

	public void encender() {

		if (estaVacio || nivelCombustible == 0) {
			System.err.println(" ERROR NO HAY COMBUSTIBLE ");

		} else {
			estaEncendido = true;

		}
	}

	public void avanzar() {
		if (estaEncendido = true && !estaVacio) {
			kilometraje += 10;
			nivelCombustible -= 20;
			System.out.println("avanzar " + kilometraje + " km ");

		} else {
			System.out.println("no puede avanzar  ");

		}
	}

	
	public String mostrarDatos() {
		return "Automovil [marca=" + marca + ", modelo=" + modelo + ", nombreDueno=" + nombreDueno + ", estaEncendido="
				+ estaEncendido + ", estaAbierto=" + estaAbierto + ", estaVacio=" + estaVacio + ", kilometraje="
				+ kilometraje + ", nivelCombustible=" + nivelCombustible + "]";
	}

	public void abrirPuertas() {
		if (estaEncendido == false) {

			System.out.println("ABRIENDO PUERTA ");

		}

	}
}
