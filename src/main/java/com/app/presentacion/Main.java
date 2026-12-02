package com.app.presentacion;

import com.app.logica.Artista;
import com.app.logica.Cancion;
import com.app.logica.ControladoraLogica;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		
		Calendar cal1 = new GregorianCalendar(1972, Calendar.AUGUST, 9);
		Date fechaJuanes = cal1.getTime();
		
		Calendar cal2 = new GregorianCalendar(2009, Calendar.DECEMBER, 11);
		Date fechaChepe = cal2.getTime();
		
		ControladoraLogica conLog = new ControladoraLogica();
		
		// ----- CREACIÓN E INSERCIÓN -----
		try {
			Artista a1 = new Artista("Juanes", "Pop", "colombiano", 45, fechaJuanes);
			conLog.crearArtista(a1);
			
			Artista a2 = new Artista("Chepe", "Tango", "argentino", 17, fechaChepe);
			conLog.crearArtista(a2);
			
			Cancion c1 = new Cancion("camisa azul", 2.54f, 1997);
			conLog.crearCancion(c1);
			Cancion c2 = new Cancion("camisa verde", 2.54f, 1997);
			conLog.crearCancion(c2);
		} catch (Exception e) {
			System.out.println("No se pudo crear el elemento: " + e.getMessage());
		}

		// ----- LECTURA DE ARTISTAS -----
		System.out.println("=== TODOS LOS ARTISTAS ===");
		List<Artista> artistas = conLog.listarArtistas();
		for (Artista a : artistas) {
			System.out.println(a);
		}

		System.out.println("\n=== BUSCAR ARTISTA CON ID 1 ===");
		Artista encontrado = conLog.buscarUnArtista(1);
		if (encontrado != null) {
			System.out.println(encontrado);
		} else {
			System.out.println("No existe un artista con ese id");
		}

		System.out.println("\n=== BUSCAR ARTISTA CON ID 999 ===");
		Artista noExiste = conLog.buscarUnArtista(999);
		if (noExiste != null) {
			System.out.println(noExiste);
		} else {
			System.out.println("No existe un artista con ese id");
		}

		// ----- LECTURA DE CANCIONES -----
		System.out.println("\n=== TODAS LAS CANCIONES ===");
		List<Cancion> canciones = conLog.listarCanciones();
		for (Cancion c : canciones) {
			System.out.println(c);
		}

		System.out.println("\n=== BUSCAR CANCION CON ID 1 ===");
		Cancion cancEncontrada = conLog.buscarUnaCancion(1);
		if (cancEncontrada != null) {
			System.out.println(cancEncontrada);
		} else {
			System.out.println("No existe una canción con ese id");
		}

		System.out.println("\n=== BUSCAR CANCION CON ID 999 ===");
		Cancion cancNoExiste = conLog.buscarUnaCancion(999);
		if (cancNoExiste != null) {
			System.out.println(cancNoExiste);
		} else {
			System.out.println("No existe una canción con ese id");
		}
	}
}