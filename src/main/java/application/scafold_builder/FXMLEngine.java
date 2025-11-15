package application.scafold_builder;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

public class FXMLEngine {

    public Parent loadParent(String path) {
        Parent root  = null;
        try {
            root = load(path).load();
        }  catch (IOException ex) {
            throw new RuntimeException();
        }
        return root;
    }

    public FXMLLoader load(String FXMLPath) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(FXMLPath));
        Locale locale = Locale.ENGLISH;
        String languagePath = "languages/messages_en";
        ResourceBundle resources = ResourceBundle.getBundle(languagePath, locale);
        loader.setResources(resources);
        return loader;
    }

}
