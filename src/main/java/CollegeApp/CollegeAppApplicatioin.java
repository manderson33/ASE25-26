package CollegeApp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * @author marilounanderson on 03/09/2025
 */
public class CollegeAppApplicatioin extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader fxmlLoader =
                new FXMLLoader(CollegeAppApplicatioin.class.getResource("collegeapp_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        primaryStage.setTitle("College Application");
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
