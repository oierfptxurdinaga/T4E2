package e2T4;

import java.util.ArrayList;
import java.util.Scanner;

public class Maina {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner t = new Scanner(System.in);
		int aukera1;
		
		ArrayList<Plana> planak = Artxiboak.kargatuPlanak("Datuak/planak.csv");
		
		do {
			Functions.EzabatuConsola();
			Functions.ErakutziLogoa();
			System.out.println("-- Menu --");
			System.out.println("1. Kudeatu plana");
			System.out.println("2. Planera apuntatu");
			System.out.println("3. Irten");
			aukera1 = Functions.zenbakia("Aukeratu:", 1, 3);
			
			switch (aukera1) {
			case 1:
				for (Plana p : planak) {
			        System.out.println(p);
			    }
			    System.out.println("Sakatu Enter menu nagusira itzultzeko.");
			    t.nextLine();
				break;
			case 2:
				
				System.out.println("Sakatu Enter menu nagusira itzultzeko.");
				t.nextLine();
				break;
		}
			
		} while (aukera1 != 3);
		
		t.close();
	}

}