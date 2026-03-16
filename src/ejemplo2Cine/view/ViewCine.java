package ejemplo2Cine.view;

import ejemplo2Cine.entities.Sala;

public class ViewCine {
	public void mostrarMenu() {
		//Hacer la transaccion... ver peliculas... horarios (o al reves), ver las butacas.
		System.out.println("1. Comprar Entrada");
		//Mostrar en una lista las peliculas
		System.out.println("2. Ver Peliculas");
		//Por Horarios ver las peliculas que hay 
		/* Ejemplo
		 * 
		 * 18:00 -- Super Mario - Sala 3 | Rapuncel - Sala 1 | Scream - Sala 4 
		 * 18:30 -- Aliens - Sala 2 | Pixels - Sala 5 | Resident Evil - Sala 6
		 * 20:00 -- ETC   
		 * 
		 * Oooo
		 * 
		 * Lista de peliculas - Despues de eso darle la opcion de ver sus horarios selecionando una de la lista
		 * */
		
		System.out.println("3. Ver Horarios");
		//Vizualizar las Salas con la proxima Pelicula y las butacas
		System.out.println("4. Ver salas");
		//Detalles de la compra
		System.out.println("5. Detalles de la compra");
		//Cerrar el programa
		System.out.println("6. Exit");
	}
	public void listaPeliculas() {
		
	}
	public void mostrarSala(Sala sala) {
		
		System.out.println(sala.toString());
		sala.addSesion("aliens", "17:00");
		System.out.println(sala.getSesions());
		
		
		
	}
}
