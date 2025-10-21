package gradebookT;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SignupController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField pswPassword;
    @FXML private PasswordField pswCPassword;

    private final UserService userService = new UserService();

    @FXML
    public void btnClickSignup() {
        String username = txtUsername.getText();
        String password = pswPassword.getText();
        String confirmPassword = pswCPassword.getText();

        if (!password.equals(confirmPassword)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Signup Error");
            alert.setHeaderText(null);
            alert.setContentText("Passwords do not match!");
            alert.showAndWait();
            return; // stop further execution
        }

        //if password match
        boolean success = userService.addUser(username, password);
        Alert alert;
        if (success) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("User added!");
        } else {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Signup failed.");
        }

        alert.setTitle("Signup Status");
        alert.setHeaderText(null); // optional
        alert.showAndWait();
    }

    @FXML
    public void lblLoginLink() {
        try {
            GradebookApplication.showLogin();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
