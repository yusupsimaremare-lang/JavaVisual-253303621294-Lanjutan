package com.unpri.charactermanager;

import java.io.IOException;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.CharacterController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // 1. Siapkan MODEL dengan data awal (sama seperti Main.java di v0.6)
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 5));
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 3));
        manager.addCharacter(new Character("Athena", CharacterType.ARCHER, 4));

        // 2. Muat VIEW dari FXML (jalur dihitung dari akar classpath)
        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/unpri/charactermanager/view/CharacterView.fxml"));
        Parent root = loader.load();                          // membangun node + membuat controller

        // 3. Hubungkan CONTROLLER dengan MODEL
        CharacterController controller = loader.getController();
        controller.setManager(manager);

        // 4. Tampilkan
        stage.setTitle("Character Manager v0.7");
        stage.setScene(new Scene(root));
        stage.setMinWidth(640);
        stage.setMinHeight(400);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}