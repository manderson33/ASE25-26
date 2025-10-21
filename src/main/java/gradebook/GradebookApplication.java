package gradebook;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
* @author marilounanderson on 01/10/2025
*/
  public class GradebookApplication extends Application {

    private static Stage primaryStage;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        showLogin();
    }

    public static void showLogin() throws Exception {
        FXMLLoader loader = new FXMLLoader(gradebookT.GradebookApplication.class.getResource("login-view.fxml"));
        primaryStage.setScene(new Scene(loader.load()));
        primaryStage.setTitle("Login");
        primaryStage.show();
    }

    public static void showSignup() throws Exception {
        FXMLLoader loader = new FXMLLoader(gradebookT.GradebookApplication.class.getResource("signup-view.fxml"));
        primaryStage.setScene(new Scene(loader.load()));
        primaryStage.setTitle("Signup");
        primaryStage.show();
    }
}
