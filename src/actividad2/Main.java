package actividad2;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Automovil auto1 = new Automovil();
		auto1.marca = " rtrhg";
		auto1.modelo = " ferrario";
		auto1.nombreDueno = "ata";
		
		auto1.llenarTanque();
		auto1.encender();
		auto1.avanzar();
		
		Automovil auto2 = new Automovil();
		auto2.marca = " bwm";
		auto2.modelo = " ferrario";
		auto2.nombreDueno = "maxi";

		auto2.llenarTanque();
		auto2.encender();
		auto2.avanzar();
		
		System.out.println(auto1.mostrarDatos());;
		System.out.println(auto2.mostrarDatos());;


	}

}
