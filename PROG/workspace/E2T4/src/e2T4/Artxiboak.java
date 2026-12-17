package e2T4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Artxiboak {
	
	static Path exe = Path.of("Datuak/exe.log");
		
	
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
}



	


