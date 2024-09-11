package ch.iet_gibb.heatcalculator.model;

/**
 * Repräsentiert einen quadratischen Tank für die Speicherung von Wasser.
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie Methoden zur Verwaltung und Berechnung seiner Eigenschaften.
 *
 * <p>Ein quadratischer Tank speichert Wasser auf Basis seiner Höhe, Breite und Länge, und seine
 * gespeicherte Energie wird durch die Temperatur und das Volumen bestimmt.</p>
 *
 * <p>Beispiel für die Berechnung des Fassungsvermögens:</p>
 * <pre>
 * {@code
 * Quadratisch_Tank tank = new Quadratisch_Tank("QuadratischerTank1", 2000, 1000, 1000, 60, 10);
 * double volumen = tank.getFassungsvermoegen(); // Berechnet das Volumen in Litern
 * }
 * </pre>
 *
 * @author Nils Herrmann
 * @version 1.0.0
 * @since 30.08.2024
 */
public class QuadratischTank {

    // Attribute
    protected String name;
    protected int hoehe;
    protected int breite;
    protected int laenge;
    protected int maxTemperatur;
    protected int energie;

    // Konstruktor
    public QuadratischTank(String name, int hoehe, int breite, int laenge, int maxTemperatur, int energie) {
        this.name = name;
        setHoehe(hoehe);
        setBreite(breite);
        setLaenge(laenge);
        setMaxTemperatur(maxTemperatur);
        setEnergie(energie);
    }

    // Getter und Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHoehe() {
        return hoehe;
    }

    public void setHoehe(int hoehe) {
        try {
            this.hoehe = checkNull(hoehe);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Höhe: " + e.getMessage());
        }
    }

    public int getBreite() {
        return breite;
    }

    public void setBreite(int breite) {
        try {
            this.breite = checkNull(breite);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Breite: " + e.getMessage());
        }
    }

    public int getLaenge() {
        return laenge;
    }

    public void setLaenge(int laenge) {
        try {
            this.laenge = checkNull(laenge);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Länge: " + e.getMessage());
        }
    }

    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    public void setMaxTemperatur(int maxTemperatur) {
        try {
            checkmaxTemperatur(maxTemperatur);
            this.maxTemperatur = maxTemperatur;
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Maximaltemperatur: " + e.getMessage());
        }
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        try {
            this.energie = checkNull(energie);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Energie: " + e.getMessage());
        }
    }

    // Hilfsmethoden
    private void checkmaxTemperatur(int maxTemperatur) {
        if (maxTemperatur <= 30) {
            throw new IllegalArgumentException("Die Temperatur muss über 30 Grad sein.");
        }
    }

    private int checkNull(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Der Wert muss größer als 0 sein.");
        }
        return value;
    }

    // Berechnungsmethoden
    public double berechneVolumen() {
        return (hoehe * breite * laenge) / 1_000_000.0; // Volumen in Litern
    }

    public double berechneGespeicherteEnergie() {
        double volumen = berechneVolumen();
        return volumen * 4.18 * (maxTemperatur - 23) / 3600.0; // Energie in kWh
    }

    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    // toString-Methode
    @Override
    public String toString() {
        return String.format(
                "Quadratischer Tank:\n" +
                        "Name: %s\n" +
                        "Fassungsvermögen: %.2f Liter\n" +
                        "Maximale Temperatur: %d Grad Celsius\n" +
                        "Gespeicherte Energie: %.2f kWh\n" +
                        "Benötigte Energie pro Tag: %d kWh\n" +
                        "Tage, die geheizt werden können: %.2f Tage",
                name,
                berechneVolumen(),
                maxTemperatur,
                berechneGespeicherteEnergie(),
                energie,
                berechneHeizTage());
    }
}