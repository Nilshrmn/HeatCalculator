package ch.iet_gibb.heatcalculator.application;

import ch.iet_gibb.heatcalculator.model.LiterTank;
import ch.iet_gibb.heatcalculator.model.ZylindrischTank;
import ch.iet_gibb.heatcalculator.model.QuadratischTank;

public class HeatCalculator {

    public static void main(String[] args) {
        // Erstellen der Objekte mit den korrekten Klassen
        QuadratischTank quadratischTank = new QuadratischTank("QuadratischeTank1", 2000, 1000, 1000, 60, 10);
        ZylindrischTank zylindrischTank = new ZylindrischTank("ZylindrischerTank1", 2000, 1000, 60, 10);
        LiterTank literTank = new LiterTank("LiterTank1", 5000, 60, 10);

        // Ausgabe der Objekte
        System.out.println(quadratischTank.toString());
        System.out.println(zylindrischTank.toString());
        System.out.println(literTank.toString());

        // Testen der Getter-Methoden
        System.out.println("Test Getter und Setter:");
        System.out.println("Quadratischer Tank - Name: " + quadratischTank.getName());
        System.out.println("Zylindrischer Tank - Höhe: " + zylindrischTank.getHoehe());
        System.out.println("Liter Tank - Fassungsvermögen: " + literTank.getVolumenLiter());
    }
}
