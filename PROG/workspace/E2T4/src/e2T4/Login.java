package e2T4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Login {

	public static String[] saioaHasi() {
		System.out.println("-- Saioa hasi --");
		String izena = Functions.lerroa("Erabiltzailea (Enter uzteko):").trim();
		if (izena.isEmpty()) {
			return null;
		}

		String pasahitza = Functions.lerroa("Pasahitza:");
		String[] erabiltzailea = Artxiboak.erabiltzaileaBilatu(izena, pasahitza);
		if (erabiltzailea == null) {
			System.out.println("Ezin izan da saioa hasi. Egiaztatu datuak eta erabiltzaileen fitxategia.");
		}
		return erabiltzailea;
	}
	
	public static int erabiltzailearenIDkalkulatu() {
		int id = -1;
		String ruta = "Datuak/erabiltzaileak.csv";
		
		try (BufferedReader br = new BufferedReader(new FileReader(ruta))){
			while (br.readLine() != null) {
				id++;
			}
		} catch (IOException e) {
			System.out.println("Errorea artziboa irakurtzerako orduan: "+ e.getMessage());
		}
		
		return id+1;
		
	}

	public static void erregistratu() {

		Scanner t = new Scanner(System.in);
		String izena;
		String pasahitza;
		String rola = "ERABILTZAILE";
		
		int id = erabiltzailearenIDkalkulatu();
		
		String ruta = "Datuak/erabiltzaileak.csv";

		// Usa 'true' en FileWriter para añadir al final sin borrar lo anterior; usa
		// 'false' o omítelo para sobrescribir

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {

			System.out.println("Sartu erabiltzailearen izena");
			izena = t.nextLine();
			System.out.println("Sartu erabiltzailearen pasahitza");
			pasahitza = t.nextLine();
			
			bw.append(id + "," + izena + "," + pasahitza + "," + rola);
			bw.newLine();

			System.out.println("Erregistroa egin da.");

		} catch (IOException e) {

			System.out.println("Error al escribir en el archivo: " + e.getMessage());

		}

	}
}
