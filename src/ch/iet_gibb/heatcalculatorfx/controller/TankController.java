package ch.iet_gibb.heatcalculatorfx.controller;

import ch.iet_gibb.heatcalculatorfx.model.SuperTank;
import ch.iet_gibb.heatcalculatorfx.view.TankView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import java.util.List;

/**
 * Der TankController steuert die Anzeige und Verwaltung von Tanks.
 * <p>
 * Er ist verantwortlich für das Wechseln der Tanks und das Aktualisieren der Ansicht.
 * Der Controller kommuniziert zwischen der Modell- und der Ansichtsebene der Anwendung.
 * </p>
 *
 * @author Nils Hermann
 * @version 4.1
 * @date 30.10.2024
 */
public class TankController implements EventHandler<ActionEvent> {

    /** Die Liste der zu verwaltenden Tanks. */
    protected List<SuperTank> tanks;

    /** Die Ansicht, die mit dem Controller verbunden ist. */
    protected TankView view;

    /** Der Index des aktuell angezeigten Tanks. */
    protected int currentTankIndex = 0;

    /**
     * Konstruktor zur Initialisierung des TankControllers mit einer Liste von Tanks.
     *
     * @param tanks Die Liste der zu verwaltenden Tanks.
     */
    public TankController(List<SuperTank> tanks) {
        this.tanks = tanks;
    }

    /**
     * Setzt die zu verwendende Ansicht für den Controller.
     *
     * @param view Die Ansicht, die mit dem Controller verbunden wird.
     */
    public void setView(TankView view) {
        this.view = view;
    }

    /**
     * Startet die Ansicht und zeigt den ersten Tank an.
     * Diese Methode wird in der Regel beim Start der Anwendung aufgerufen.
     */
    public void startView() {
        view.startView(tanks.get(currentTankIndex));
    }

    /**
     * Zeigt den nächsten Tank in der Liste an.
     * <p>
     * Wenn das Ende der Liste erreicht ist, beginnt die Anzeige von vorn.
     * </p>
     */
    public void showNextTank() {
        if (currentTankIndex < tanks.size() - 1) {
            currentTankIndex++;
        } else {
            currentTankIndex = 0;
        }
        view.startView(tanks.get(currentTankIndex));
    }

    /**
     * Gibt die Details des aktuellen Tanks als Zeichenkette zurück.
     *
     * @return Eine String-Darstellung des aktuellen Tanks.
     */
    public String getTank() {
        return tanks.get(currentTankIndex).toString();
    }

    /**
     * Behandelt das ActionEvent und wechselt zum nächsten Tank.
     *
     * @param actionEvent Das ausgelöste ActionEvent.
     */
    @Override
    public void handle(ActionEvent actionEvent) {
        showNextTank();
    }
}
