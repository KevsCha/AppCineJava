package ejemplo2Cine.controller;

import java.util.ArrayList;
import java.util.Scanner;

import ejemplo2Cine.entities.Cine;
import ejemplo2Cine.entities.Sala;
import ejemplo2Cine.view.ViewCine;

public class CineController {
	
	private Cine cine;
	private ViewCine viewCine;
	
	public CineController() {
		cine = new Cine();
		viewCine = new ViewCine(); 
	}
	public void iniciarController() {
		Scanner sc = new Scanner(System.in);
		int eleccion = 0;
		verSalas();
		/*while(true) {
			mostrarMenu();
			
			
		}*/
	}
	public void mostrarMenu() {
		 this.viewCine.mostrarMenu();
	}
	public void comprarEntrada() {
		
	}
	//traer la siguieente las salas con sus siguientes peliculas
	//Ordenar las peliculas por horarios y fecha
	
	public void verSalas() {
		ArrayList<Sala> salas = cine.getSalas();
		
		for(int i = 0; i < salas.size(); i++) {
			viewCine.mostrarSala(salas.get(i));
		}
		
	}
	//public void verPeliculas(){
	
	
	//}
	
	
	
}
