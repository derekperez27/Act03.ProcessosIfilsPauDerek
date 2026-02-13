package com.matrices;

public class HiloCalculoElemento extends Thread {
	private Matriz matriz1;
	private Matriz matriz2;
	private int filaResultado;
	private int columnaResultado;
	private int resultado;
	

	public HiloCalculoElemento(Matriz matriz1, Matriz matriz2, int filaResultado, int columnaResultado) {
		this.matriz1 = matriz1;
		this.matriz2 = matriz2;
		this.filaResultado = filaResultado;
		this.columnaResultado = columnaResultado;
		this.resultado = 0;
	}
	

	@Override
	public void run() {
		int suma = 0;
		
		// Multiplicar fila de matriz1 por columna de matriz2
		// El número de columnas de matriz1 debe ser igual al número de filas de matriz2
		for (int k = 0; k < matriz1.getColumnas(); k++) {
			suma += matriz1.getElemento(filaResultado, k) * matriz2.getElemento(k, columnaResultado);
		}
		
		this.resultado = suma;
	}
	
	
	public int getResultado() {
		return this.resultado;
	}
	
	
	public int getFilaResultado() {
		return this.filaResultado;
	}
	

	public int getColumnaResultado() {
		return this.columnaResultado;
	}
}
