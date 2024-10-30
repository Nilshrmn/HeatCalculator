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

public class HeatCalculator extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Heat Calculator");

        // Erstelle verschiedene Tank-Modelle
        List<SuperTank> tanks = new ArrayList<>();
        tanks.add(new QuadratischTank("Quadratischer Tank", 1000, 800, 600, 65, 15));

        // Initialisiere den Controller mit der Tank-Liste
        TankController controller = new TankController(tanks);

        // Erstelle die View und verbinde sie mit dem Controller
        TankView view = new TankView(primaryStage, controller);
        controller.setView(view);

        // Starte die Ansicht mit dem ersten Tank
        controller.startView();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
