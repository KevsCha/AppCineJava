package ejemplo2Cine.entities;

import java.util.ArrayList;

public class Cine {
	
	private ArrayList<Sala> listaSalas;
	private Sala sala;
	
	public Cine() {
		this.listaSalas = new ArrayList<Sala>();
		addSala();
	}
	public ArrayList<Sala> getSalas() {
		return this.listaSalas;
	}
	public void addSala() {
		sala = new Sala();
		this.listaSalas.add(sala);
	}
	
}
