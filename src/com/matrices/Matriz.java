package com.matrices;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Matriz {
	private int[][] datos;
	private int filas;
	private int columnas;
	

	public Matriz(int filas, int columnas) {
		this.filas = filas;
		this.columnas = columnas;
		this.datos = new int[filas][columnas];
	}
	

	public void setElemento(int fila, int columna, int valor) {
		this.datos[fila][columna] = valor;
	}
	

	public int getElemento(int fila, int columna) {
		return this.datos[fila][columna];
	}
	

	public int getFilas() {
		return this.filas;
	}
	
	public int getColumnas() {
		return this.columnas;
	}
	
	public void mostrarMatriz() {
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				System.out.print(datos[i][j] + "\t");
			}
			System.out.println();
		}
	}
	

	public static Matriz leerDesdeTeclado(int filas, int columnas) {
		Scanner scanner = new Scanner(System.in);
		Matriz matriz = new Matriz(filas, columnas);
		
		System.out.println("Introduce los valores de la matriz (" + filas + "x" + columnas + "):");
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				System.out.print("Elemento [" + i + "][" + j + "]: ");
				matriz.setElemento(i, j, scanner.nextInt());
			}
		}
		
		return matriz;
	}
	

	public static Matriz leerDesdeArchivo(String ruta) throws IOException {
		BufferedReader reader = new BufferedReader(new FileReader(ruta));
		
		try {
			// Leer dimensiones de la primera línea
			String primeraLinea = reader.readLine();
			if (primeraLinea == null) {
				throw new IOException("El archivo está vacío");
			}
			
			String[] dimensiones = primeraLinea.trim().split("\\s+");
			if (dimensiones.length != 2) {
				throw new IOException("Formato incorrecto en la primera línea");
			}
			
			int filas = Integer.parseInt(dimensiones[0]);
			int columnas = Integer.parseInt(dimensiones[1]);
			
			Matriz matriz = new Matriz(filas, columnas);
			
			// Leer los valores de la matriz
			for (int i = 0; i < filas; i++) {
				String linea = reader.readLine();
				if (linea == null) {
					throw new IOException("El archivo no contiene suficientes filas");
				}
				
				String[] valores = linea.trim().split("\\s+");
				if (valores.length != columnas) {
					throw new IOException("La fila " + i + " no tiene el número correcto de columnas");
				}
				
				for (int j = 0; j < columnas; j++) {
					matriz.setElemento(i, j, Integer.parseInt(valores[j]));
				}
			}
			
			return matriz;
			
		} finally {
			reader.close();
		}
	}
	

	public void guardarEnArchivo(String ruta) throws IOException {
		BufferedWriter writer = new BufferedWriter(new FileWriter(ruta));
		
		try {
			// Escribir dimensiones en la primera línea
			writer.write(filas + " " + columnas);
			writer.newLine();
			
			// Escribir los valores de la matriz
			for (int i = 0; i < filas; i++) {
				for (int j = 0; j < columnas; j++) {
					writer.write(datos[i][j] + "");
					if (j < columnas - 1) {
						writer.write(" ");
					}
				}
				writer.newLine();
			}
			
		} finally {
			writer.close();
		}
	}
}
