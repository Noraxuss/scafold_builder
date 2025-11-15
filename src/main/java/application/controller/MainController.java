package application.controller;

import application.app.AppContext;
import javafx.fxml.FXML;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;


public class MainController {

    @FXML
    public TabPane tabPane;

    @FXML
    public void initialize() {
        Tab tab = new Tab();
        tab.setClosable(false);
        tab.setContent(AppContext.getFxmlEngine().loadParent("/scenes/general/general_scene.fxml"));
        tab.setText("General");
        tabPane.getTabs().add(tab);

    }
}
