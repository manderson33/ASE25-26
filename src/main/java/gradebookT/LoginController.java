package gradebookT;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * @author marilounanderson on 01/10/2025
 */
public class LoginController {
    @FXML private TextField txtUsername;
    @FXML private PasswordField pwdPassword;

    private final UserService userService = new UserService();

    @FXML
    private void btnLoginClick() {
        String username = txtUsername.getText();
        String password = pwdPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Login Error");
            alert.setHeaderText(null);
            alert.setContentText("Please enter both username and password.");
            alert.showAndWait();
            return;
        }

        boolean success = userService.loginUser(username, password);

        Alert alert;
        if (success) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Login Successful");
            alert.setHeaderText(null);
            alert.setContentText("Welcome, " + username + "!");
        } else {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setHeaderText(null);
            alert.setContentText("Invalid username or password.");
        }
        alert.showAndWait();
    }


    @FXML
    private void lblSignupLink() {
        try {
            GradebookApplication.showSignup(); // switch to signup scene
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
