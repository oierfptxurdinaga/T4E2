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
}



	


