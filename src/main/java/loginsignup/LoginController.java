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

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private final UserDao userDao = new UserDao();

    @FXML
    private void onLogin(ActionEvent evt) {
        String identity = usernameField.getText().trim();
        String pass = passwordField.getText();

        if (identity.isEmpty() || pass.isEmpty()) {
            messageLabel.setText("Please fill out all fields.");
            return;
        }

        User u = userDao.findByUsernameOrEmail(identity);
        if (u == null) {
            messageLabel.setText("User not found.");
            return;
        }

        if (PasswordUtil.verify(pass, u.getPasswordHash())) {
            messageLabel.setText("Login successful!");
            // Navigate to a dashboard view if desired
            // or just clear fields.
        } else {
            messageLabel.setText("Invalid credentials.");
        }
    }

    @FXML
    private void onGoToSignup(ActionEvent evt) {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("signup_view.fxml"));
            stage.setScene(new Scene(loader.load()));
        } catch (Exception e) {
            messageLabel.setText("Navigation failed.");
            e.printStackTrace();
        }
    }
}
