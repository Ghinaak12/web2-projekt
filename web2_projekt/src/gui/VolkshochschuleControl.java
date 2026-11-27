
package gui;

import business.Volkshochschulkurs;

import java.io.IOException;

import business.VolkshochschuleModel;
import javafx.stage.Stage;

public class VolkshochschuleControl {

    private VolkshochschuleView volkshochschuleView;
    private VolkshochschuleModel volkshochschuleModel = new VolkshochschuleModel();

    public VolkshochschuleControl(Stage primaryStage) {

        this.volkshochschuleView = new VolkshochschuleView(
            primaryStage, this, volkshochschuleModel
        );
    }

    public void nehmeVolkshochschulkursAuf(
            String kursname, int kursbeitrag, String wochentag,
            float startuhrzeit, String[] vorkenntnisse) {

        try {
            volkshochschuleModel.setVolkshochschulkurs(
                new Volkshochschulkurs(
                    kursname, kursbeitrag, wochentag,
                    startuhrzeit, vorkenntnisse
                )
            );

            volkshochschuleView.zeigeInformationsfensterAn(
                "Der Volkshochschulkurs wurde aufgenommen!"
            );
        }
        catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn(exc.getMessage());
        }
    }

    public void zeigeVolkshochschulkurseAn() {

        if (volkshochschuleModel.getVolkshochschulkurs() != null) {
            volkshochschuleView.zeigeAn(
                volkshochschuleModel.getVolkshochschulkurs().gibVolkshochschuleZurueck(' '));
        }
        else {
            volkshochschuleView.zeigeInformationsfensterAn(
                "Bisher wurde kein Volkshochschulkurs aufgenommen!"
            );
        }
    }

    void leseAusDatei(String typ) {
        try {
            if ("csv".equals(typ)) {
                volkshochschuleModel.leseAusDatei(typ);

                volkshochschuleView.zeigeInformationsfensterAn(
                    "Der Volkshochschulkurs wurde gelesen!"
                );
            }
            else {
                volkshochschuleView.zeigeInformationsfensterAn(
                    "Noch nicht implementiert!"
                );
            }
        }
        catch (IOException exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn(
                "IOException beim Lesen!"
            );
        }
        catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn(
                "Unbekannter Fehler beim Lesen!"
            );
        }
    }

    public void schreibeVolkshochschulkurseInCsvDatei() {

        try {
            volkshochschuleModel.schreibeVolkshochschulkurseInCsvDatei();

            volkshochschuleView.zeigeInformationsfensterAn(
                "Die Volkshochschulkurse wurden gespeichert!"
            );
        }
        catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn(
                "Unbekannter Fehler beim Speichern!"
            );
        }
    }
}
