package e2T4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Artxiboak {
	
	static Path exe = Path.of("Datuak/exe.log");
	static Path planak = Path.of("Datuak/planak.csv");
	
	public static void log(String mezua) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(exe.toFile(), true))) {
	            bw.write(mezua);
	            bw.newLine();
	        } catch (IOException e) {
	            System.err.println("Errorea log-ean idaztean: " + e.getMessage());
	        }
	}
	
	public static void error(String mezua) {
		System.err.println(mezua);
	}
	public static void irakurri(String ruta) {
		Path path = Path.of(ruta);
		try {
			List<String> lines = Files.readAllLines(path);
			for (String line : lines) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.err.println("Errorea irakurtzean: " + e.getMessage());
		}
	}
	public static String[] erabiltzaileaBilatu(String izena, String pasahitza) {
		Path bidea = Path.of("Datuak/erabiltzaileak.csv");
		try {
			List<String> lerroak = Files.readAllLines(bidea);
			for (int i = 1; i < lerroak.size(); i++) {
				String[] datuak = lerroak.get(i).split(",");
				if (datuak.length == 4) {
					if (datuak[1].equals(izena) && datuak[2].equals(pasahitza)) {
						if (datuak[3].equals("ADMIN") || datuak[3].equals("ERABILTZAILE")) {
							return new String[] {datuak[0], datuak[1], datuak[3]};
						}
					}
				}
			}
		} catch (IOException e) {
			error("Errorea irakurtzean: " + e.getMessage());
		}
		return null;
	}
}



	




