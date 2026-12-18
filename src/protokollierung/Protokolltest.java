package protokollierung;

import java.time.LocalDate;

public class Protokolltest {

    public static void main(String[] args) {

        // 1. Protokolleinträge erstellen

        Protokolleintrag p1 = new Protokolleintrag(
                ProtokollArt.WARTUNG,
                LocalDate.of(2026, 12, 15),
                "Thomas",
                2.5,
                50.0,
                "Öl gewechselt"
        );

        Protokolleintrag p2 = new Protokolleintrag(
                ProtokollArt.INSPEKTION,
                LocalDate.of(2026, 12, 5),
                "Michael",
                1.0,
                50.0,
                "Maschine kontrolliert"
        );

        Protokolleintrag p3 = new Protokolleintrag(
                ProtokollArt.REPARATUR_STÖRUNG,
                LocalDate.of(2026, 12, 10),
                "Peter",
                4.0,
                50.0,
                "Motor repariert"
        );

        Protokolleintrag p4 = new Protokolleintrag(
                ProtokollArt.WARTUNG,
                LocalDate.of(2025, 6, 15),
                "Thomas",
                2.0,
                50.0,
                "Filter gewechselt"
        );

        // 2. Wartungshistorie erstellen

        Wartungshistorie historie = new Wartungshistorie();

        historie.eintragHinzufügen(p1);
        historie.eintragHinzufügen(p2);
        historie.eintragHinzufügen(p3);
        historie.eintragHinzufügen(p4);

        // 3. Anzahl der Einträge

        System.out.println("===== ANZAHL DER EINTRÄGE =====");
        System.out.println(historie.getAnzahlEinträge());
        System.out.println();

        // 4. Unsortierte Historie

        System.out.println("===== UNSORTIERTE HISTORIE =====");

        for (Protokolleintrag p : historie.getEinträge()) {
            System.out.println(
                    p.getDatum() + " | " +
                    p.getArt() + " | " +
                    p.getTechniker() + " | " +
                    p.berechneArbeitskosten() + " EUR"
            );
        }

        System.out.println();

        // 5. Chronologische Historie

        System.out.println("===== CHRONOLOGISCHE HISTORIE =====");

        for (Protokolleintrag p : historie.getChronologischeHistorie()) {
            System.out.println(
                    p.getDatum() + " | " +
                    p.getArt() + " | " +
                    p.getTechniker() + " | " +
                    p.berechneArbeitskosten() + " EUR"
            );
        }

        System.out.println();

        // 6. Einträge nach Jahr filtern

        System.out.println("===== HISTORIE 2026 =====");

        for (Protokolleintrag p : historie.getEinträgeNachJahr(2026)) {
            System.out.println(
                    p.getDatum() + " | " +
                    p.getArt() + " | " +
                    p.getTechniker()
            );
        }

        System.out.println();

        System.out.println("===== HISTORIE 2025 =====");

        for (Protokolleintrag p : historie.getEinträgeNachJahr(2025)) {
            System.out.println(
                    p.getDatum() + " | " +
                    p.getArt() + " | " +
                    p.getTechniker()
            );
        }

        System.out.println();

        // 7. Einträge nach Art filtern

        System.out.println("===== NUR WARTUNGEN =====");

        for (Protokolleintrag p :
                historie.getEinträgeNachArt(ProtokollArt.WARTUNG)) {

            System.out.println(
                    p.getDatum() + " | " +
                    p.getArt() + " | " +
                    p.getTechniker()
            );
        }

        System.out.println();

        // 8. Jahresarbeitskosten berechnen

        System.out.println("===== JAHRESARBEITSKOSTEN =====");

        System.out.println("2026: " +
                historie.berechneJahresarbeitskosten(2026) + " EUR");

        System.out.println("2025: " +
                historie.berechneJahresarbeitskosten(2025) + " EUR");

        System.out.println("2024: " +
                historie.berechneJahresarbeitskosten(2024) + " EUR");

        System.out.println();

        // 9. Fehlerhaften Eintrag markieren

        System.out.println("===== FEHLERHAFTER EINTRAG =====");

        p1.alsFehlerhaftMarkieren("Falsche Zeitangabe");

        System.out.println("Fehlerhaft: " + p1.isFehlerhaft());
        System.out.println("Fehlergrund: " + p1.getFehlergrund());

        System.out.println();

        // 10. Jahresarbeitskosten erneut berechnen

        System.out.println("===== KORRIGIERTE ARBEITSKOSTEN =====");

        System.out.println("2026: " +
                historie.berechneJahresarbeitskosten(2026) + " EUR");

        System.out.println();

        // 11. Schutz der Historie überprüfen

        System.out.println("===== SCHUTZ DER HISTORIE =====");

        try {
            historie.getEinträge().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("Einträge dürfen nicht gelöscht werden.");
        }

        System.out.println("Anzahl der Einträge: " +
                historie.getAnzahlEinträge());

        System.out.println();

        // 12. Validierung überprüfen

        System.out.println("===== VALIDIERUNG =====");

        try {
            historie.eintragHinzufügen(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            historie.getEinträgeNachArt(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        System.out.println("===== TEST BEENDET =====");
    }
}