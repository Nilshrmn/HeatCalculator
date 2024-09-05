package ch.iet_gibb.heatcalculator.model;

/**
 * Repräsentiert einen quadratischen Tank für die Speicherung von Wasser.
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie grundlegende Methoden zur Berechnung und Handhabung seiner Eigenschaften.
 *
 * @author Ahmed Jakubovic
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
        this.hoehe = hoehe;
        this.breite = breite;
        this.laenge = laenge;
        this.maxTemperatur = maxTemperatur;
        this.energie = energie;
    }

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
        this.hoehe = hoehe;
    }

    public int getBreite() {
        return breite;
    }

    public void setBreite(int breite) {
        this.breite = breite;
    }

    public int getLaenge() {
        return laenge;
    }

    public void setLaenge(int laenge) {
        this.laenge = laenge;
    }

    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    public void setMaxTemperatur(int maxTemperatur) {
        this.maxTemperatur = maxTemperatur;
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        this.energie = energie;
    }

    @Override
    public String toString() {
        double volumen = (hoehe * breite * laenge) / 1_000_000.0; // Umrechnung von mm³ nach Litern
        double gespeicherteEnergie = volumen * 4.18 * maxTemperatur / 1_000; // Beispielhafte Berechnung
        double tage = gespeicherteEnergie / energie;

        return String.format("Quadratischer Tank:\n" +
                        "Name: %s\n" +
                        "Höhe: %d mm\n" +
                        "Breite: %d mm\n" +
                        "Länge: %d mm\n" +
                        "Fassungsvermögen: %.2f Liter\n" +
                        "Gespeicherte Energie: %.2f kWh\n" +
                        "Tage, die beheizt werden können: %.2f\n",
                name, hoehe, breite, laenge, volumen, gespeicherteEnergie,tage);
}
}