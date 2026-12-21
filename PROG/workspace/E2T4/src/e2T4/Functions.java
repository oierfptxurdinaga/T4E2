package e2T4;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Functions {

	private static Scanner t = new Scanner(System.in);

	public static String lerroa(String mezua) {
		System.out.println(mezua);
		return t.nextLine();
	}

	    // Testua eta ertzak ONPLANen koloreekin erakutsi.
    public static void txartela(String[] lerroak) {
        String atzealdea = "\u001B[48;2;110;5;35m";
        String arrosa = "\u001B[38;2;255;182;201m";
        String krema = "\u001B[38;2;255;248;231m";
        String amaiera = "\u001B[0m";
        int zabalera = 55;
        for (String lerroa : lerroak) {
            zabalera = Math.max(zabalera, lerroa.length() + 6);
        }
        System.out.println(atzealdea + arrosa + "╭" + "─".repeat(zabalera) + "╮" + amaiera);
        for (int i = 0; i < lerroak.length; i++) {
            String lerroa = lerroak[i];
            String lodia = "";
            if (i == 1) {
                lodia = "\u001B[1m";
            }
            System.out.println(atzealdea + arrosa + "│" + krema + "   "
                    + lodia + lerroa + "\u001B[22m"
                    + " ".repeat(zabalera - lerroa.length() - 3) + arrosa + "│" + amaiera);
        }
        System.out.println(atzealdea + arrosa + "╰" + "─".repeat(zabalera) + "╯" + amaiera);
    }

    // Aukerak 0tik zenbakitu, erakutsi eta hautatutako zenbakia itzuli.
    public static int menuaErakutsi(String[] aukerak, String titulua) {
        if (aukerak == null || aukerak.length == 0) {
            throw new IllegalArgumentException("Menuak gutxienez aukera bat behar du.");
        }
        String[] lerroak = new String[aukerak.length + 4];
        lerroak[0] = "";
        lerroak[1] = titulua;
        lerroak[2] = "";
        for (int i = 0; i < aukerak.length; i++) {
            lerroak[i + 3] = i + ". " + aukerak[i];
        }
        lerroak[lerroak.length - 1] = "";
        txartela(lerroak);
        return zenbakia("   Zure aukera >", 0, aukerak.length - 1);
    }
    public static String eremua(String izenburua) {
        String arrosa = "\u001B[38;2;255;182;201m";
        String amaiera = "\u001B[0m";
        System.out.println(arrosa + "   ┌─ " + izenburua + " " + "─".repeat(30) + amaiera);
        System.out.print(arrosa + "   │  > " + amaiera);
        String balioa = t.nextLine();
        System.out.println(arrosa + "   └" + "─".repeat(45) + amaiera);
        System.out.println();
        return balioa;
    }
public static boolean comprobar(String texto, boolean decimales) {
		
		boolean zenbaki = false;
		
		if (decimales == true) {
			if (texto.matches("^[0-9.0-9]+$")) {
				zenbaki = true;
			} else {
				zenbaki = false;
			}
				
		} else {
			if (texto.matches("^[0-9]+$")) {
				zenbaki = true;
			} else {
				zenbaki = false;
			}
		}
		
		return zenbaki;
				
	}
	
	public static int zenbakia(String mezua, int minimoa, int maximoa) {

	
		while (true) {
			String entrada = lerroa(mezua).trim();
	
			if (comprobar(entrada, false)) {
				double zenbakia = Double.parseDouble(entrada);
				if (zenbakia >= minimoa && zenbakia <= maximoa) {

					return Integer.parseInt(entrada);
				}
			}
			System.out.println("Sartu " + minimoa + " eta " + maximoa + " arteko zenbaki bat.");
		}
	}
	
	
	public static double prezioa(String mezua) {

		while (true) {
			String entrada = lerroa(mezua).trim();
			if (comprobar(entrada, true)) {
				double prezioa = Double.parseDouble(entrada.replace(',', '.'));
				if (prezioa >= 0 && prezioa <= 1000000) {

					return prezioa;
				}
			}
			System.out.println("Sartu 0 eta 1000000 arteko prezio bat.");
		}
	}
	
	public static String testua(String mezua) {

		String testua;
		do {
			testua = lerroa(mezua).trim();
			if (testua.isEmpty()) {
				System.out.println("Ezin da hutsik utzi.");
			}
		} while (testua.isEmpty());

		return testua;
	}
	
	public static void ErakutziLogoa(String izena) {
		String granate = "\u001B[48;2;110;5;35m";
		String rosa    = "\u001B[38;2;255;182;201m";
		String crema   = "\u001B[38;2;255;248;231m";
		String negrita = "\u001B[1m";
		String reset   = "\u001B[0m";

		String[] logo = {
		    " _____ _   _ ______ _       ___   _   _ ",
		    "|  _  | \\ | || ___ \\ |     / _ \\ | \\ | |",
		    "| | | |  \\| || |_/ / |    / /_\\ \\|  \\| |",
		    "| | | | . ` ||  __/| |    |  _  || . ` |",
		    "\\ \\_/ / |\\  || |   | |____| | | || |\\  |",
		    " \\___/\\_| \\_/\\_|   \\_____/\\_| |_/\\_| \\_/"
		};

		int ancho = Math.max(55, izena.length() + 10);

		System.out.println();
		System.out.println(granate + rosa + "╭" + "─".repeat(ancho) + "╮" + reset);
		System.out.println(granate + rosa + "│" + " ".repeat(ancho) + "│" + reset);

		for (String linea : logo) {
		    int izquierda = (ancho - linea.length()) / 2;
		    int derecha = ancho - linea.length() - izquierda;

		    System.out.println(
		        granate + rosa + "│"
		        + " ".repeat(izquierda)
		        + crema + negrita + linea
		        + " ".repeat(derecha)
		        + rosa + "│" + reset
		    );
		}

		System.out.println(granate + rosa + "│" + " ".repeat(ancho) + "│" + reset);

				String agurra = "Kaixo, " + izena + "!";
		int ezkerra = (ancho - agurra.length()) / 2;
		int eskuina = ancho - agurra.length() - ezkerra;
		System.out.println(
		    granate + rosa + "│"
		    + " ".repeat(ezkerra)
		    + crema + negrita + agurra
		    + " ".repeat(eskuina)
		    + rosa + "│" + reset
		);
		System.out.println(granate + rosa + "│" + " ".repeat(ancho) + "│" + reset);

		String lema = "Zure auzoa. Zure jendea. Zure planak.";
		int margen = (ancho - lema.length()) / 2;

		System.out.println(
		    granate + rosa + "│"
		    + " ".repeat(margen)
		    + crema + lema
		    + " ".repeat(ancho - margen - lema.length())
		    + rosa + "│" + reset
		);

		System.out.println(granate + rosa + "│" + " ".repeat(ancho) + "│" + reset);
		System.out.println(granate + rosa + "╰" + "─".repeat(ancho) + "╯" + reset);
		System.out.println();

	}
	
	public static int bilatu(int id, int array, int[] Id) {
		for (int i = 0; i < array; i++) {
			if (Id[i] == id) {
				return i;
			}
		}
		return -1;
	}
	
	public static void EzabatuConsola() {
		for (int i = 0; i < 20; i++) {
			System.out.println();
		}
	}
	
	public static Path getFilePath (String inPath) {
		Path path = Path.of(inPath);
		System.out.println("Balaketa tokia: " + path.toAbsolutePath());
	       if (!Files.exists(path)) {
	           System.err.println("Ez da existitzen");
	       }
	       return path;
	}
	
	
}





