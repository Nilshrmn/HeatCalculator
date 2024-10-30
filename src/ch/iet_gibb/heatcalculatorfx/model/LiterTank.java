package ch.iet_gibb.heatcalculatorfx.model;

/**
 * Repräsentiert einen Tank, dessen Fassungsvermögen in Litern angegeben ist.
 * <p>
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie Methoden zur Verwaltung seiner Eigenschaften.
 * Der LiterTank modelliert einen Behälter, der eine bestimmte Menge an Flüssigkeit in Litern aufnehmen kann.
 * Die gespeicherte Energie wird anhand des Volumens und der maximalen Temperatur berechnet.
 * Diese Energie kann über eine bestimmte Anzahl von Tagen verteilt werden, abhängig von der Energieabgabe pro Tag.
 * </p>
 *
 * <h2>Berechnung:</h2>
 * <p>Die gespeicherte Energie wird mit folgender Formel berechnet:</p>
 * <pre>
 * gespeicherteEnergie = volumenLiter * 4.2 * maxTemperatur / 1_000
 * </pre>
 * <p>Hierbei ist 4.2 die spezifische Wärmekapazität von Wasser (kJ/kg°C), und die Division durch 1_000 erfolgt,
 * um das Ergebnis in Kilowattstunden (kWh) umzurechnen.</p>
 * <p>Die Heizdauer wird dann durch die Division der gespeicherten Energie durch die tägliche Energieabgabe berechnet.</p>
 *
 * @author Nils Hermann
 * @version 1.0.0
 * @since 30.08.2024
 */
public class LiterTank {

    /**
     * Der Name des Tanks.
     */
    protected String name;

    /**
     * Das Fassungsvermögen des Tanks in Litern.
     */
    protected int volumenLiter;

    /**
     * Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     */
    protected int maxTemperatur;

    /**
     * Die Energieabgabe pro Tag in Kilowattstunden (kWh).
     */
    protected int energie;

    /**
     * Konstruktor zur Initialisierung eines Liter-Tanks.
     *
     * @param name          Der Name des Tanks.
     * @param volumenLiter  Das Fassungsvermögen des Tanks in Litern.
     * @param maxTemperatur Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     * @param energie       Die Energieabgabe pro Tag in kWh.
     */
    public LiterTank(String name, int volumenLiter, int maxTemperatur, int energie) {
        this.name = name;
        try {
            setVolumenLiter(volumenLiter);
            setMaxTemperatur(maxTemperatur);
            setEnergie(energie);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * @return Der Name des Tanks.
     */
    public String getName() {
        return name;
    }

    /**
     * Setzt den Namen des Tanks.
     *
     * @param name Der Name des Tanks.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return Das Fassungsvermögen des Tanks in Litern.
     */
    public int getVolumenLiter() {
        return volumenLiter;
    }

    /**
     * Setzt das Fassungsvermögen des Tanks in Litern und überprüft, ob der Wert gültig ist (größer als 0).
     *
     * @param volumenLiter Das Fassungsvermögen des Tanks in Litern.
     * @throws IllegalArgumentException Wenn das Fassungsvermögen kleiner oder gleich 0 ist.
     */
    public void setVolumenLiter(int volumenLiter) {
        try {
            this.volumenLiter = checkNull(volumenLiter);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler beim Fassungsvermögen: " + e.getMessage());
        }
    }

    /**
     * @return Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     */
    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    /**
     * Setzt die maximale Temperatur des Wassers im Tank.
     * Überprüft, ob der Wert über 30 Grad Celsius liegt.
     *
     * @param maxTemperatur Die maximale Temperatur in Grad Celsius.
     * @throws IllegalArgumentException Wenn die Temperatur kleiner oder gleich 30 Grad ist.
     */
    public void setMaxTemperatur(int maxTemperatur) {
        try {
            checkmaxTemperatur(maxTemperatur);
            this.maxTemperatur = maxTemperatur;
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Maximaltemperatur: " + e.getMessage());
        }
    }

    /**
     * @return Die tägliche Energieabgabe in kWh.
     */
    public int getEnergie() {
        return energie;
    }

    /**
     * Setzt die Energieabgabe pro Tag in kWh und überprüft, ob der Wert gültig ist (größer als 0).
     *
     * @param energie Die Energieabgabe in kWh.
     * @throws IllegalArgumentException Wenn der Wert kleiner oder gleich 0 ist.
     */
    public void setEnergie(int energie) {
        try {
            this.energie = checkNull(energie);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Energieabgabe: " + e.getMessage());
        }
    }

    /**
     * Überprüft, ob ein gegebener Wert größer als 0 ist.
     *
     * @param value Der zu überprüfende Wert.
     * @return Der ursprüngliche Wert, wenn er gültig ist.
     * @throws IllegalArgumentException Wenn der Wert kleiner oder gleich 0 ist.
     */
    private int checkNull(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Der Wert muss größer als 0 sein.");
        }
        return value;
    }

    /**
     * Überprüft, ob die Maximaltemperatur über 30 Grad Celsius liegt.
     *
     * @param maxTemperatur Die maximale Temperatur.
     * @throws IllegalArgumentException Wenn die Temperatur kleiner oder gleich 30 Grad ist.
     */
    private void checkmaxTemperatur(int maxTemperatur) {
        if (maxTemperatur <= 30) {
            throw new IllegalArgumentException("Die Temperatur muss über 30 Grad sein.");
        }
    }

    /**
     * Berechnet die im Tank gespeicherte Energie basierend auf dem Volumen und der maximalen Temperatur.
     *
     * @return Die gespeicherte Energie in kWh.
     */
    public double berechneGespeicherteEnergie() {
        return volumenLiter * maxTemperatur * 1.16; // Umrechnung in kWh
    }

    /**
     * Berechnet, wie viele Tage der Tank heizen kann, basierend auf der gespeicherten Energie und der täglichen Energieabgabe.
     *
     * @return Die Anzahl der Tage, die der Tank heizen kann.
     */
    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    /**
     * Liefert eine textuelle Beschreibung des Tanks, einschließlich Name, Volumen, maximaler Temperatur, gespeicherter Energie und Heizdauer.
     *
     * @return Eine formatierte Zeichenkette mit den Informationen des Tanks.
     */
    @Override
    public String toString() {
        return String.format(
                "Liter-Tank:\n" +
                        "Name: %s\n" +
                        "Fassungsvermögen: %d Liter\n" +
                        "Maximale Temperatur: %d Grad Celsius\n" +
                        "Gespeicherte Energie: %.2f kWh\n" +
                        "Benötigte Energie pro Tag: %d kWh\n" +
                        "Tage, die geheizt werden können: %.2f Tage",
                name,
                volumenLiter,
                maxTemperatur,
                berechneGespeicherteEnergie(),
                energie,
                berechneHeizTage()
        );
    }
}
