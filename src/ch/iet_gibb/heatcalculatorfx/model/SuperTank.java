package ch.iet_gibb.heatcalculatorfx.model;

import ch.iet_gibb.heatcalculatorfx.property.Property;
import java.util.ArrayList;
import java.util.List;

/**
 * Die SuperTank-Klasse repräsentiert einen generischen Tank.
 * Sie dient als Basisklasse für spezifische Tanktypen.
 */
public abstract class SuperTank {
    protected String name;
    protected int maxTemperatur;
    protected int energie;

    /**
     * Konstruktor zur Initialisierung eines SuperTank.
     *
     * @param name Der Name des Tanks.
     * @param maxTemperatur Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     * @param energie Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh.
     */
    public SuperTank(String name, int maxTemperatur, int energie) {
        this.name = name;
        this.maxTemperatur = maxTemperatur;
        this.energie = energie;
    }

    /**
     * @return Der Name des Tanks.
     */
    public String getName() {
        return name;
    }

    /**
     * @return Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     */
    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    /**
     * @return Die tägliche Energieabgabe in kWh.
     */
    public int getEnergie() {
        return energie;
    }

    /**
     * Gibt den Titel des Tanks zurück.
     * @return Der Titel des Tanks.
     */
    public String getTitle() {
        return name; // Der Titel ist hier der Name des Tanks
    }

    /**
     * Gibt die Eigenschaften des Tanks als Liste von Property-Objekten zurück.
     * @return Eine Liste von Property-Objekten, die die Eigenschaften des Tanks darstellen.
     */
    public List<Property> getProperties() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property("Maximale Temperatur", String.valueOf(maxTemperatur) + " °C"));
        properties.add(new Property("Energie pro Tag", String.valueOf(energie) + " kWh"));
        properties.add(new Property("Name", name));
        return properties;
    }

    /**
     * Abstrakte Methode zur Berechnung des Volumens des Tanks.
     * Muss in den Unterklassen implementiert werden.
     * @return Das Volumen des Tanks in Litern.
     */
    public abstract double berechneVolumen();

    /**
     * Berechnet die gespeicherte Energie in kWh.
     * @return Die gespeicherte Energie in kWh.
     */
    public double berechneGespeicherteEnergie() {
        return berechneVolumen() * maxTemperatur * 4.2 / 1000; // Beispielformel
    }

    /**
     * Berechnet die Heiztage des Tanks basierend auf der gespeicherten Energie.
     * @return Die Anzahl der Heiztage.
     */
    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    @Override
    public String toString() {
        return String.format("SuperTank: %s, Max Temp: %d °C, Energie: %d kWh", name, maxTemperatur, energie);
    }
}
