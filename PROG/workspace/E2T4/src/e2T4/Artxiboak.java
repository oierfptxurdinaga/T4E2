package e2T4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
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
	public static ArrayList<Plana> kargatuPlanak(String ruta) {
	    ArrayList<Plana> planak = new ArrayList<Plana>();
	    Path path = Path.of(ruta);
	    try {
	        List<String> lines = Files.readAllLines(path);
	        for (int i = 0; i < lines.size(); i++) {
	            String line = lines.get(i);
	            String[] zatiak = line.split(",");

	            int id = Integer.parseInt(zatiak[0]);
	            String izena = zatiak[1];
	            double prezioa = Double.parseDouble(zatiak[2]);
	            String data = zatiak[3];
	            String lekua = zatiak[4];
	            int edukiera = Integer.parseInt(zatiak[5]);
	            int min = Integer.parseInt(zatiak[6]);

	            Plana p = new Plana(id, izena, prezioa, data, lekua, edukiera, min);
	            planak.add(p);
	        }
	    } catch (IOException e) {
	        System.err.println("Errorea irakurtzean: " + e.getMessage());
	    }
	    return planak;
	}
		public static String[] irakurriOrdena(String ruta) {
			Path path = Path.of(ruta);
			try {
			List<String> lines = Files.readAllLines(path);
	        return lines.get(0).split(",");
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
    return new String[0];
	}
	public static String[] erabiltzaileaBilatu(String izena, String pasahitza) {
		Path bidea = Path.of("Datuak/erabiltzaileak.csv");
		try {
		    List<String> lerroak = Files.readAllLines(
		        Path.of("Datuak/erabiltzaileak.csv")
		    );

		    for (int i = 1; i < lerroak.size(); i++) {
		        String[] datuak = lerroak.get(i).split(",");

		        if (datuak.length == 4
		                && datuak[1].equals(izena)
		                && datuak[2].equals(pasahitza)
		                && (datuak[3].equals("ADMIN") || datuak[3].equals("ERABILTZAILE"))) {
		            return new String[] {datuak[0], datuak[1], datuak[3]};
		        }
		    }
		} catch (IOException e) {
		    error("Errorea irakurtzean: " + e.getMessage());
		}
		return null;
	}
}



	




