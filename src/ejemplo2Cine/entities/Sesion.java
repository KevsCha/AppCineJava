package ejemplo2Cine.entities;

import java.util.Arrays;
import java.util.Iterator;

public class Sesion {
	private static int id = 0;
	private String pelicula;
	private String horario;
	private Butaca[][] listaButacas;
	
	public Sesion(String pelicula, String horario) {
		System.out.println("Se genero sesion");
		id = id++;
		this.pelicula = pelicula;
		this.horario = horario;
		this.iniciarButacas();
	}
	private void iniciarButacas() {
		this.listaButacas = new Butaca[14][20];
		
		System.out.println(this.listaButacas[0].length);
		for (int i = 0; i < this.listaButacas.length; i++) {
			for (int j = 0; j < this.listaButacas[i].length; j++) {
				this.listaButacas[i][j] = new Butaca(i, j);
			}
		}
	}
	public void mostrarButacas() {
		
		/*for(int i = 0; i < this.listaButacas.length; i++) {
			for (Butaca butacas : listaButacas[i]) {
				System.out.println();
			}
		}*/
	}
	public String getPelicula() {
		return pelicula;
	}
	public void setPelicula(String pelicula) {
		this.pelicula = pelicula;
	}
	public String getHorario() {
		return horario;
	}
	public void setHorario(String horario) {
		this.horario = horario;
	}
	public Butaca[][] getListaButacas() {
		return listaButacas;
	}
	@Override
	public String toString() {
		return "Sesion [pelicula=" + pelicula + ", horario=" + horario + ", listaButacas="
				+ Arrays.toString(listaButacas) + "]";
	}
	
	
}
