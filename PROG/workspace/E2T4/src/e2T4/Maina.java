package e2T4;

import java.util.ArrayList;


public class Maina {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] erabiltzailea = Login.saioaHasi();
		if (erabiltzailea == null) {
			return;
		}
		int aukera1;
		
		ArrayList<Plana> planak = Artxiboak.kargatuPlanak("Datuak/planak.csv");
		String[] ordena = Artxiboak.irakurriOrdena("Datuak/orden.txt");
		
		do {
			Functions.EzabatuConsola();
			Functions.ErakutziLogoa(erabiltzailea[1]);
			System.out.println("-- Menua --");
			if (erabiltzailea[2].equals("ADMIN")) {
				System.out.println("1. Plana kudeatu");
				System.out.println("2. Planera apuntatu");
				System.out.println("3. Irten");
				aukera1 = Functions.zenbakia("Aukeratu:", 1, 3);
			} else {
				System.out.println("1. Planera apuntatu");
				System.out.println("2. Irten");
				aukera1 = Functions.zenbakia("Aukeratu:", 1, 2);
				// Erabiltzailearen aukerak switch-eko 2 eta 3 kasuetara egokitu.
				aukera1 = aukera1 + 1;
			}
			
			switch (aukera1) {
			case 1:
				if (!erabiltzailea[2].equals("ADMIN")) {
					System.out.println("Ez duzu planak kudeatzeko baimenik.");
					Functions.lerroa("Sakatu Enter menu nagusira itzultzeko.");
					break;
				}
				Artxiboak.irakurriOrdena("Datuak/orden.txt");
				for (Plana p : planak) {
					System.out.println(p);
				}
				Functions.lerroa("Sakatu Enter menu nagusira itzultzeko.");
				break;
			case 2:
				for (Plana p : planak) {
					System.out.println(p);
				}
				Functions.lerroa("Sakatu Enter menu nagusira itzultzeko.");
				break;
			}
			
		} while (aukera1 != 3);
		
		
	}

}


