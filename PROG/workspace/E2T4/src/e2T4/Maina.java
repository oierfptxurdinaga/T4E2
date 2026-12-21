package e2T4;

import java.util.ArrayList;


public class Maina {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int aukera;
		String[] erabiltzailea = null;
		
		aukera = Functions.menuaErakutsi(new String[] { "Irten", "Erregistratu", "Log in"}, "Aukeratu, erabiltzaile berria erregistratuko duzu edo Log in egingo duzu");
		
		switch(aukera) {
		case 0:
			System.out.println("Navarrete la chupa");
			return;
		case 1:
			Login.erregistratu();
			
			erabiltzailea = Login.saioaHasi();
			if (erabiltzailea == null) {
				return;
			}
			break;
		case 2:
			erabiltzailea = Login.saioaHasi();
			if (erabiltzailea == null) {
				return;
			}
			break;
		}
		
//		String[] erabiltzailea = Login.saioaHasi();
//		if (erabiltzailea == null) {
//			return;
//		}
		int aukera1;
		
		ArrayList<Plana> planak = Artxiboak.kargatuPlanak("Datuak/planak.csv");
		String[] ordena = Artxiboak.irakurriOrdena("Datuak/orden.txt");
		
		do {
			Functions.EzabatuConsola();
			Functions.ErakutziLogoa(erabiltzailea[1]);
			 
			if (erabiltzailea[2].equals("ADMIN")) {
                aukera1 = Functions.menuaErakutsi(new String[] { "Irten", "Plana kudeatu", "Planera apuntatu"}, "Navarrete la chupa en modo administrador");
            } else {
                aukera1 = Functions.menuaErakutsi(new String[] { "Irten", "Planera apuntatu"}, "Navarrete la chupa en modo normal");
                // Menu honetako 1 aukera switch-eko 2 kasua da.
                if (aukera1 == 1) {
                    aukera1 = 2;
                }
            }

            switch (aukera1) {
			case 1:
				if (!erabiltzailea[2].equals("ADMIN")) {
					System.out.println("Ez duzu planak kudeatzeko baimenik.");
					Functions.lerroa("Sakatu Enter menu nagusira itzultzeko.");
					break;
				}
				for (String s : ordena) {
					System.out.print(s + " ");
				}
				System.out.println(" ");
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
			
		} while (aukera1 != 0);
		
		
	}

}

 


