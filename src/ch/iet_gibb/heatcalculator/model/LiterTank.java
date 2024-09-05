package ch.iet_gibb.heatcalculator.model;

/**
 * Repräsentiert einen Tank, dessen Fassungsvermögen in Litern angegeben ist.
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie Methoden zur Verwaltung seiner Eigenschaften.
 */
public class LiterTank {

    // Attribute
    protected String name;
    protected int volumenLiter;
    protected int maxTemperatur;
    protected int energie;

    // Konstruktor
    public LiterTank(String name, int volumenLiter, int maxTemperatur, int energie) {
        this.name = name;
        this.volumenLiter = volumenLiter;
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

    public int getVolumenLiter() {
        return volumenLiter;
    }

    public void setVolumenLiter(int volumenLiter) {
        this.volumenLiter = volumenLiter;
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
        double gespeicherteEnergie = volumenLiter * 4.18 * maxTemperatur / 1_000; // Beispielhafte Berechnung
        double tage = gespeicherteEnergie / energie;

        return String.format("Liter Tank:\n" +
                        "Name: %s\n" +
                        "Fassungsvermögen: %d Liter\n" +
                        "Gespeicherte Energie: %.2f kWh\n" +
                        "Tage, die beheizt werden können: %.2f\n",
                name, volumenLiter, gespeicherteEnergie,tage);
}
}
