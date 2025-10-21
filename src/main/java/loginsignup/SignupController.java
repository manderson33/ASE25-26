package loginsignup;

/**
 * @author marilounanderson on 10/09/2025
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class SignupController {
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmField;
    @FXML private Label messageLabel;

    private final UserDao userDao = new UserDao();

    @FXML
    private void onSignup(ActionEvent evt) {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String pass = passwordField.getText();
        String confirm = confirmField.getText();

        if (username.isEmpty() || email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            messageLabel.setText("All fields required.");
            return;
        }
        if (!pass.equals(confirm)) {
            messageLabel.setText("Passwords do not match.");
            return;
        }
        if (userDao.usernameOrEmailExists(username, email)) {
            messageLabel.setText("Username or Email already exists.");
            return;
        }

        String hash = PasswordUtil.hash(pass);
        userDao.create(username, email, hash);
        messageLabel.setText("Account created. You can log in now.");
    }

    @FXML
    private void onGoToLogin(ActionEvent evt) {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("login_view.fxml"));
            stage.setScene(new Scene(loader.load()));
        } catch (Exception e) {
            messageLabel.setText("Navigation failed.");
            e.printStackTrace();
        }
    }
}
