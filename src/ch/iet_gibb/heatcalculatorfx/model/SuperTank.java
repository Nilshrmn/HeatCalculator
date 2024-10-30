package ch.iet_gibb.heatcalculatorfx.model;

import ch.iet_gibb.heatcalculatorfx.property.Property;
import java.util.ArrayList;
import java.util.List;

/**
 * Die SuperTank-Klasse repräsentiert einen generischen Tank und dient als Basisklasse für spezifische Tanktypen.
 * <p>
 * Sie enthält allgemeine Attribute wie den Namen, die maximale Temperatur und die tägliche Energieabgabe des Tanks.
 * Die Klasse definiert Methoden zur Berechnung des Volumens und zur Verwaltung der Eigenschaften,
 * die in den konkreten Unterklassen implementiert oder erweitert werden können.
 * </p>
 * <p>
 * Beispielhafte Implementierungen könnten zylindrische oder kubische Tanks sein.
 * </p>
 *
 * @author Nils Herrmann
 * @version 1.0.0
 * @since 30.08.2024
 */
public abstract class SuperTank {

    /** Der Name des Tanks. */
    protected String name;

    /** Die maximale Temperatur des Wassers im Tank in Grad Celsius. */
    protected int maxTemperatur;

    /** Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh. */
    protected int energie;

    /**
     * Konstruktor zur Initialisierung eines SuperTank.
     *
     * @param name Der Name des Tanks.
     * @param maxTemperatur Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     * @param energie Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh.
     *
     * @since 30.08.2024
     */
    public SuperTank(String name, int maxTemperatur, int energie) {
        this.name = name;
        this.maxTemperatur = maxTemperatur;
        this.energie = energie;
    }

    /**
     * Gibt den Namen des Tanks zurück.
     *
     * @return Der Name des Tanks als {@code String}.
     *
     * @since 30.08.2024
     */
    public String getName() {
        return name;
    }

    /**
     * Gibt die maximale Temperatur des Wassers im Tank zurück.
     *
     * @return Die maximale Temperatur in Grad Celsius.
     *
     * @since 30.08.2024
     */
    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    /**
     * Gibt die tägliche Energieabgabe des Tanks in kWh zurück.
     *
     * @return Die tägliche Energieabgabe in kWh.
     *
     * @since 30.08.2024
     */
    public int getEnergie() {
        return energie;
    }

    /**
     * Gibt den Titel des Tanks zurück. In dieser Implementierung ist der Titel
     * identisch mit dem Namen des Tanks.
     *
     * @return Der Titel des Tanks als {@code String}.
     *
     * @since 30.08.2024
     */
    public String getTitle() {
        return name; // Der Titel ist hier der Name des Tanks
    }

    /**
     * Gibt die Eigenschaften des Tanks als Liste von {@link Property}-Objekten zurück.
     * <p>
     * Diese Methode erstellt eine Liste von Eigenschaften, die allgemeine Informationen über
     * den Tank, wie die maximale Temperatur und die Energieabgabe, enthalten.
     * </p>
     *
     * @return Eine Liste von {@link Property}-Objekten, die die Eigenschaften des Tanks darstellen.
     *
     * @since 30.08.2024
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
     * <p>
     * Diese Methode muss in den Unterklassen implementiert werden, da das spezifische
     * Volumen von der Tankform und -größe abhängt.
     * </p>
     *
     * @return Das Volumen des Tanks in Litern.
     *
     * @since 30.08.2024
     */
    public abstract double berechneVolumen();

    /**
     * Berechnet die gespeicherte Energie im Tank basierend auf Volumen und Temperatur.
     * <p>
     * Die gespeicherte Energie wird mit einer beispielhaften Formel berechnet, die das
     * Volumen und die maximale Temperatur in die Berechnung einbezieht.
     * </p>
     *
     * @return Die gespeicherte Energie in kWh.
     *
     * @since 30.08.2024
     */
    public double berechneGespeicherteEnergie() {
        return berechneVolumen() * maxTemperatur * 4.2 / 1000; // Beispielformel
    }

    /**
     * Berechnet die Anzahl der Heiztage, die mit der gespeicherten Energie abgedeckt werden können.
     * <p>
     * Die Anzahl der Heiztage ergibt sich aus der gespeicherten Energie und der täglichen Energieabgabe.
     * </p>
     *
     * @return Die Anzahl der Tage, die geheizt werden können.
     *
     * @since 30.08.2024
     */
    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    /**
     * Gibt eine textuelle Darstellung des SuperTank-Objekts zurück, die Informationen
     * über den Namen, die maximale Temperatur und die Energieabgabe enthält.
     *
     * @return Eine formatierte String-Darstellung des SuperTank-Objekts.
     *
     * @since 30.08.2024
     */
    @Override
    public String toString() {
        return String.format("SuperTank: %s, Max Temp: %d °C, Energie: %d kWh", name, maxTemperatur, energie);
    }
}
