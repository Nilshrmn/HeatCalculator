package ch.iet_gibb.heatcalculatorfx.property;

/**
 * Repräsentiert eine Eigenschaft mit einem Schlüssel-Wert-Paar.
 * <p>
 * Die Klasse ermöglicht die Speicherung und Verwaltung von Eigenschaften,
 * die aus einem Schlüssel und einem entsprechenden Wert bestehen.
 * </p>
 *
 * @author Nils Hermann
 * @version 1.0
 * @date 30.10.2024
 */
public class Property {
    private String key;
    private String value;

    /**
     * Konstruktor zur Initialisierung einer Eigenschaft mit Schlüssel und Wert.
     *
     * @param key Der Schlüssel der Eigenschaft.
     * @param value Der Wert der Eigenschaft.
     */
    public Property(String key, String value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Gibt den Schlüssel der Eigenschaft zurück.
     *
     * @return Der Schlüssel der Eigenschaft.
     */
    public String getKey() {
        return key;
    }

    /**
     * Gibt den Wert der Eigenschaft zurück.
     *
     * @return Der Wert der Eigenschaft.
     */
    public String getValue() {
        return value;
    }

    /**
     * Setzt einen neuen Wert für die Eigenschaft.
     *
     * @param value Der neue Wert der Eigenschaft.
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Setzt einen neuen Schlüssel für die Eigenschaft.
     *
     * @param key Der neue Schlüssel der Eigenschaft.
     */
    public void setKey(String key) {
        this.key = key;
    }

    /**
     * Gibt die Eigenschaft als formatierte Zeichenkette zurück.
     *
     * @return Die formatierte Eigenschaft.
     */
    @Override
    public String toString() {
        return String.format("Property[key=%s, value=%s]", key, value);
    }
}
