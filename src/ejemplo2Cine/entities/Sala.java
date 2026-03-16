package ejemplo2Cine.entities;

import java.util.ArrayList;

public class Sala {
	private static int id = 0;
	private int idAfr;
	private int idSala;
	private Sesion sesion;
	private ArrayList<Sesion> sesiones;
	
	public Sala() {
		this.idSala = idAfr++;
		this.sesiones = new ArrayList<Sesion>();
		generateSesion();
	}
	public void generateSesion() {
		sesion = new Sesion("Mario", "18");
		this.sesiones.add(sesion);
	}
	public void addSesion(String name, String dateTime) {
		this.sesion = new Sesion(name, dateTime);
		this.sesiones.add(sesion);
		
	}
	public ArrayList<Sesion> getSesions(){
		return this.sesiones;
	}
	public int getId() {
		return idAfr;
	}
	@Override
	public String toString() {
		return "Sala [idAfr=" + idAfr + ", idSala= " + idSala + ", sesiones=" + sesiones + "]";
	}
	
}
