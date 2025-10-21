package gradebook;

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

    private static UserService userService = new UserService();
    @FXML
    public void btnLoginClick(){
        String username = txtUsername.getText();
        String password = pwdPassword.getText();
        if(username.isEmpty() || password.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Please fill all the fields");
            alert.showAndWait();
        }
        boolean success = userService.loginUser(username, password);
        Alert alert;
        if(success){
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setContentText("Login Successful");
        }else{
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Login Failed");
        }
        alert.showAndWait();

    }

    @FXML
    public void lblSignupLink() throws Exception {
        GradebookApplication.showSignup();
    }


}
