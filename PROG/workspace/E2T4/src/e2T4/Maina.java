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
		
		Plana plan1 = new Plana(1, "Argazkilaritza tailerra", 3.0, "2026-10-15", "Otxarkoaga", 20, 6);
		Plana plan2 = new Plana(2, "Saskibaloi-txapelketa", 6.0, "2026-10-17", "Txurdinaga", 30, 10);
		Plana plan3 = new Plana(3, "Liburu-trukea", 2.0, "2026-10-18", "Otxarkoaga", 20, 8);
		Plana plan4 = new Plana(4, "Boluntarioaren eguna", 0.0, "2026-10-21", "Txurdinaga", 25, 7);
		
		ArrayList<Plana> planak = new ArrayList<Plana>();
		planak.add(plan1);
		planak.add(plan2);
		planak.add(plan3);
		planak.add(plan4);
		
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
					break;
				}
				Artxiboak.irakurri(Artxiboak.planak.toString());
				break;
			case 2:
				
				Functions.lerroa("Sakatu Enter menu nagusira itzultzeko.");
				break;
		}
			
		} while (aukera1 != 3);
		
		
	}

}


