package ch.iet_gibb.heatcalculator.model;

/**
 * Repräsentiert einen generischen Tank für die Speicherung von Wasser.
 * Diese Klasse dient als Superklasse für spezifische Tankformen und enthält gemeinsame Attribute und Methoden.
 *
 * @author Nils Herrmann
 * @version 1.0.0
 * @since 30.09.2024
 */
public abstract class SuperTank {

    /** Der Name des Tanks. */
    protected String name;

    /** Die maximale Temperatur des Wassers im Tank in Grad Celsius. */
    protected int maxTemperatur;

    /** Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh. */
    protected int energie;

    /**
     * Konstruktor zur Initialisierung eines generischen Tanks.
     *
     * @param name Der Name des Tanks.
     * @param maxTemperatur Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     * @param energie Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh.
     */
    public SuperTank(String name, int maxTemperatur, int energie) {
        this.name = name;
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

    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    public void setMaxTemperatur(int maxTemperatur) {
        if (maxTemperatur <= 30) {
            throw new IllegalArgumentException("Die Temperatur muss über 30 Grad sein.");
        }
        this.maxTemperatur = maxTemperatur;
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        if (energie <= 0) {
            throw new IllegalArgumentException("Die Energie muss größer als 0 sein.");
        }
        this.energie = energie;
    }

    /**
     * Abstrakte Methode zur Berechnung des Volumens, die von den Unterklassen implementiert werden muss.
     *
     * @return Das Volumen des Tanks in Litern.
     */
    public abstract double berechneVolumen();

    /**
     * Berechnet die im Tank gespeicherte Energie basierend auf dem Volumen, der Temperaturdifferenz und dem Wasser.
     *
     * @return Die gespeicherte Energie in kWh.
     */
    public double berechneGespeicherteEnergie() {
        double volumen = berechneVolumen();
        return volumen * 4.18 * (maxTemperatur - 23) / 3600.0; // Energie in kWh
    }

    /**
     * Berechnet, wie viele Tage der Tank heizen kann, basierend auf der gespeicherten Energie und der benötigten Energie pro Tag.
     *
     * @return Die Anzahl der Tage, die der Tank heizen kann.
     */
    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    /**
     * Abstrakte Methode für die textuelle Beschreibung des Tanks.
     *
     * @return Eine formatierte Zeichenkette mit den Informationen des Tanks.
     */
    @Override
    public abstract String toString();
}
