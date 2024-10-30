package ch.iet_gibb.heatcalculatorfx.model;

import java.lang.Math;

/**
 * Repräsentiert einen zylindrischen Tank, der von der Superklasse {@link SuperTank} erbt.
 * Diese Klasse erweitert die Superklasse um spezifische Eigenschaften eines zylindrischen Tanks.
 * <p>
 * Ein zylindrischer Tank hat eine definierte Höhe und einen Durchmesser,
 * die zur Berechnung des Volumens und anderer Eigenschaften verwendet werden.
 * </p>
 *
 * @author Nils Hermann
 * @version 4.1
 * @date 30.10.2024
 */
public class ZylindrischTank extends SuperTank {

    /** Die Höhe des Tanks in Millimetern. */
    private int hoehe;

    /** Der Durchmesser des Tanks in Millimetern. */
    private int durchmesser;

    /**
     * Konstruktor zur Initialisierung eines zylindrischen Tanks.
     *
     * @param name Der Name des Tanks.
     * @param hoehe Die Höhe des Tanks in Millimetern.
     * @param durchmesser Der Durchmesser des Tanks in Millimetern.
     * @param maxTemperatur Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     * @param energie Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh.
     */
    public ZylindrischTank(String name, int hoehe, int durchmesser, int maxTemperatur, int energie) {
        super(name, maxTemperatur, energie);
        setHoehe(hoehe);
        setDurchmesser(durchmesser);
    }

    /**
     * Gibt die Höhe des Tanks zurück.
     *
     * @return die Höhe des Tanks in Millimetern.
     */
    public int getHoehe() {
        return hoehe;
    }

    /**
     * Setzt die Höhe des Tanks.
     *
     * @param hoehe Die Höhe des Tanks in Millimetern.
     * @throws IllegalArgumentException wenn die Höhe kleiner oder gleich 0 ist.
     */
    public void setHoehe(int hoehe) {
        if (hoehe <= 0) {
            throw new IllegalArgumentException("Die Höhe muss größer als 0 sein.");
        }
        this.hoehe = hoehe;
    }

    /**
     * Gibt den Durchmesser des Tanks zurück.
     *
     * @return der Durchmesser des Tanks in Millimetern.
     */
    public int getDurchmesser() {
        return durchmesser;
    }

    /**
     * Setzt den Durchmesser des Tanks.
     *
     * @param durchmesser Der Durchmesser des Tanks in Millimetern.
     * @throws IllegalArgumentException wenn der Durchmesser kleiner oder gleich 0 ist.
     */
    public void setDurchmesser(int durchmesser) {
        if (durchmesser <= 0) {
            throw new IllegalArgumentException("Der Durchmesser muss größer als 0 sein.");
        }
        this.durchmesser = durchmesser;
    }

    /**
     * Berechnet das Volumen des zylindrischen Tanks.
     * <p>
     * Das Volumen wird in Litern berechnet und gibt die Menge an Wasser zurück,
     * die der Tank halten kann.
     * </p>
     *
     * @return das Volumen des Tanks in Litern.
     */
    @Override
    public double berechneVolumen() {
        return Math.PI * Math.pow(durchmesser / 2.0, 2) * hoehe / 1_000_000.0; // Volumen in Litern
    }

    /**
     * Gibt eine stringbasierte Darstellung des zylindrischen Tanks zurück.
     *
     * @return Eine formatierte Zeichenkette mit den Eigenschaften des Tanks,
     *         einschließlich Name, Fassungsvermögen, maximaler Temperatur,
     *         gespeicherter Energie und Heiztagen.
     */
    @Override
    public String toString() {
        return String.format(
                "Zylindrischer Tank:\n" +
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
                berechneHeizTage()
        );
    }
}
