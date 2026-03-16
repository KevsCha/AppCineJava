package ejemplo2Cine;

import ejemplo2Cine.controller.CineController;
import ejemplo2Cine.entities.Butaca;
import ejemplo2Cine.entities.Cine;
import ejemplo2Cine.entities.Sala;
import ejemplo2Cine.view.ViewCine;

public class AppCine {

	public static void main(String[] args) {
		
		
		CineController cineController = new CineController();
		ViewCine viewCine = new ViewCine();
		
		cineController.iniciarController();
		// TODO Auto-generated method stub
		/*Realizar un programa que gestione la venta de entradas en un cine. Como máximo se
		pueden comprar 5 entradas en una misma transacción. Al comprar las entradas se
		podrán elegir butacas. La sala tiene 14 filas con 20 asientos cada una. Se mostrarán al
		usuario las butacas del cine (libres y ocupadas) para que pueda elegir donde sentarse. */
		
		//appCine -> donde se compraran los boletos
		//sala -> cada sala tendra titulo(nombrePeli), matriz(filas, columnas)
		//butacas -> asiento(ocupado o no)
		//usuario -> puede comprar hasta 5 lugares, nombre, sala, butaca
		
		
		
		//System.out.println(salaUno.getSesions().get(0).getListaButacas());
		/*for (Butaca[] butaca : salaUno.getSesions().get(0).getListaButacas()) {
			System.out.println("[" + butaca.getFila() + "--" + butaca.getNum() + ']');
		}*/
		
		
	}
	/*
menu:
- mostrar las salas con la pelicula actual
- mostrar la sala de una pelicula y sus butacas
- transaccion
- mostrar horarios  y peliculas 


- desde la app se podra hacer una transaccion
                  - quien hace la transaccion?? un usuario (crear nuevo usuario)
                  - usuario escoje la pelicula
                  - se muestran los horarios y las salas
- un usuario puede hacer una transaccion y comprar 5 sitios.
             - se debe actualizar la sala con los asientos ocupados


Apenas instancio la app cine
           - debo instanciar las salas
                       - debe tener una lista de sesiones
                                 - debo matriz de butacas
                                       - fila
                                       - numero
                                       - ocupada (si o no)
                                 - horario
                                 - pelicula*/

}
