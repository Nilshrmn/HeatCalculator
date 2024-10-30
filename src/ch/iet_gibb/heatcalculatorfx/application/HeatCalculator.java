package ch.iet_gibb.heatcalculatorfx.application;

import ch.iet_gibb.heatcalculatorfx.controller.TankController;
import ch.iet_gibb.heatcalculatorfx.model.LiterTank;
import ch.iet_gibb.heatcalculatorfx.model.QuadratischTank;
import ch.iet_gibb.heatcalculatorfx.model.SuperTank;
import ch.iet_gibb.heatcalculatorfx.view.TankView;
import javafx.application.Application;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

/**
 * Die Hauptanwendungsklasse für den Heat Calculator.
 * <p>
 * Diese Klasse erweitert die JavaFX-Anwendung und verwaltet den Startprozess
 * der Benutzeroberfläche sowie die Interaktion zwischen den verschiedenen Komponenten
 * des Heat Calculators, einschließlich der Modelle, der Ansicht und des Controllers.
 * </p>
 *
 * @author Nils Hermann
 * @version 4.1
 * @date 30.10.2024
 */
public class HeatCalculator extends Application {

    /**
     * Die Startmethode, die die Benutzeroberfläche initialisiert.
     *
     * @param primaryStage Die Hauptbühne für die Anwendung.
     */
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Heat Calculator");

        // Erstelle verschiedene Tank-Modelle
        List<SuperTank> tanks = new ArrayList<>();
        tanks.add(new QuadratischTank("Quadratischer Tank", 1000, 800, 600, 65, 15));
        // Hier könnte man weitere Tank-Modelle hinzufügen, z.B. LiterTank oder andere.

        // Initialisiere den Controller mit der Tank-Liste
        TankController controller = new TankController(tanks);

        // Erstelle die View und verbinde sie mit dem Controller
        TankView view = new TankView(primaryStage, controller);
        controller.setView(view);

        // Starte die Ansicht mit dem ersten Tank
        controller.startView();
    }

    /**
     * Der Einstiegspunkt für die JavaFX-Anwendung.
     *
     * @param args Die Argumente, die beim Starten der Anwendung übergeben werden.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
