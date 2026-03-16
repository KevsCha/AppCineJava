package ejemplo2Cine.entities;

public class Butaca {
	private static int id = 0;
	private int fila;
	private int num;
	private boolean ocupado;
	
	public Butaca (int fila, int num) {
		id = id++;
		this.fila = fila;
		this.num = num;
		this.ocupado = false;
	}

	public int getFila() {
		return fila;
	}

	public void setFila(int fila) {
		this.fila = fila;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public boolean isOcupado() {
		return ocupado;
	}

	public void setOcupado(boolean ocupado) {
		this.ocupado = ocupado;
	}
	
}
