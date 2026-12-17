package e2T4;

import java.util.ArrayList;
import java.util.Scanner;

public class Maina {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner t = new Scanner(System.in);
		int aukera1 = 0;
		Artxiboak.log("Programa hasi da");
		Plana plan1 = new Plana(1, "Argazkilaritza tailerra", 3.0, "2026-10-15", "Otxarkoaga", 20, 6);
		Plana plan2 = new Plana(2, "Saskibaloi-txapelketa", 6.0, "2026-10-17", "Txurdinaga", 30, 10);
		Plana plan3 = new Plana(3, "Liburu-trukea", 2.0, "2026-10-18", "Otxarkoaga", 20, 8);
		Plana plan4 = new Plana(4, "Boluntarioaren eguna", 0.0, "2026-10-21", "Txurdinaga", 25, 7);
		
		ArrayList<Plana> planak = new ArrayList<Plana>();
		planak.add(plan1);
		planak.add(plan2);
		planak.add(plan3);
		planak.add(plan4);
		Artxiboak.log("Datuak kargatu dira");

		do {
			Functions.EzabatuConsola();
			Functions.ErakutziLogoa();
			System.out.println("-- Menu --");
			System.out.println("1. Kudeatu plana");
			System.out.println("2. Planera apuntatu");
			System.out.println("3. Irten");
			aukera1 = Functions.zenbakia("Aukeratu:", 1, 3);
			System.out.println(aukera1);
			
			switch (aukera1) {
				case 1:
					Artxiboak.log("Lehenengo aukeran sartu da");
					System.out.println("pasa por aqui");
					break;
				case 2:
					System.out.println("Sakatu Enter menu nagusira itzultzeko.");
					break;
			}
			
		} while (true);
		
	}

}
