package loginsignup;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Database.init(); // ensure DB/table exists
        FXMLLoader loader = new FXMLLoader(getClass().getResource("login_view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("AuthApp");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

