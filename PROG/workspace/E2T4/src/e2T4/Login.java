package e2T4;

public class Login {

    public static String[] saioaHasi() {
        System.out.println("-- Saioa hasi --");
        String izena = Functions.lerroa("Erabiltzailea (Enter uzteko):").trim();
        if (izena.isEmpty()) {
            return null;
        }

        String pasahitza = Functions.lerroa("Pasahitza:");
        String[] erabiltzailea = Artxiboak.erabiltzaileaBilatu(izena, pasahitza);
        if (erabiltzailea == null) {
            System.out.println("Ezin izan da saioa hasi. Egiaztatu datuak eta erabiltzaileen fitxategia.");
        }
        return erabiltzailea;
    }
}
