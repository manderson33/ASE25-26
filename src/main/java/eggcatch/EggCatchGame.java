package eggcatch;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * @author marilounanderson on 13/10/2025
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class EggCatchGame extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(EggCatchGame.class.getResource("game-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(EggCatchGame.class.getResource("style.css").toExternalForm());

        stage.setTitle("🥚 Egg Catch Game");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
