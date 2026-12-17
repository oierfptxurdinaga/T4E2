package e2T4;



public class Login {

    public static String[] saioaHasi() {
        String izena = Functions.lerroa("Erabiltzailea (sakatu Enter bertan behera uzteko):").trim();
        if (izena.isEmpty()) {
            return null;
        }

        String pasahitza = Functions.lerroa("Pasahitza:");

        String[] erabiltzailea = Artxiboak.erabiltzaileaBilatu(izena, pasahitza);
        if (erabiltzailea == null) {
            System.out.println("Erabiltzailea edo pasahitza okerra da, edo ezin izan da fitxategia irakurri.");
        }
        return erabiltzailea;
    }
}


