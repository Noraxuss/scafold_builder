package application.app;

import application.scafold_builder.FXMLEngine;
import javafx.stage.Stage;

import java.util.ResourceBundle;

public class AppContext {

    private static FXMLEngine fxmlEngine;
    private static Stage stage;


    public static FXMLEngine getFxmlEngine() {
        return fxmlEngine;
    }

    public static void setFxmlEngine(FXMLEngine fxmlEngine) {
        AppContext.fxmlEngine = fxmlEngine;
    }

    public static Stage getStage() {
        return stage;
    }

    public static void setStage(Stage stage) {
        AppContext.stage = stage;
    }
}
