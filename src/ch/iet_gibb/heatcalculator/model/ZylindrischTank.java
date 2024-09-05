package ch.iet_gibb.heatcalculator.model;



/**
 * Repräsentiert einen zylindrischen Tank für die Speicherung von Wasser.
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie grundlegende Methoden zur Berechnung und Handhabung seiner Eigenschaften.
 *
 * @author Ahmed Jakubovic
 * @version 1.0.0
 * @since 30.08.2024
 */
public class ZylindrischTank {

    // Attribute
    protected String name;
    protected int hoehe;
    protected int durchmesser;
    protected int maxTemperatur;
    protected int energie;

    // Konstruktor
    public ZylindrischTank(String name, int hoehe, int durchmesser, int maxTemperatur, int energie) {
        this.name = name;
        this.hoehe = hoehe;
        this.durchmesser = durchmesser;
        this.maxTemperatur = maxTemperatur;
        this.energie = energie;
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
        this.hoehe = hoehe;
    }

    public int getDurchmesser() {
        return durchmesser;
    }

    public void setDurchmesser(int durchmesser) {
        this.durchmesser = durchmesser;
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
        double volumen = Math.PI * Math.pow(durchmesser / 2.0, 2) * hoehe / 1_000_000.0; // Umrechnung von mm³ nach Litern
        double gespeicherteEnergie = volumen * 4.18 * maxTemperatur / 1_000; // Beispielhafte Berechnung
        double tage = gespeicherteEnergie / energie;

        return String.format("Zylindrischer Tank:\n" +
                        "Name: %s\n" +
                        "Höhe: %d mm\n" +
                        "Durchmesser: %d mm\n" +
                        "Fassungsvermögen: %.2f Liter\n" +
                        "Gespeicherte Energie: %.2f kWh\n" +
                        "Tage, die beheizt werden können: %.2f\n",
                name, hoehe, durchmesser, volumen, gespeicherteEnergie,tage);
    }
}