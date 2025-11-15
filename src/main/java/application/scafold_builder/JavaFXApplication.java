package application.scafold_builder;

import application.app.AppContext;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class JavaFXApplication extends Application {

    @Override
    public void start(Stage stage) {
        AppContext.setFxmlEngine(new FXMLEngine());
        AppContext.setStage(stage);
        stage.setTitle("JavaFX Application");
        stage.setResizable(true);
        stage.setWidth(800);
        stage.setHeight(600);
        Scene scene = new Scene(AppContext.getFxmlEngine()
                .loadParent("/scenes/main/main_scene.fxml"));
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
    }
}
