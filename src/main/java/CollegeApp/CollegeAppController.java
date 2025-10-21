package CollegeApp;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;

/**
 * @author marilounanderson on 03/09/2025
 */
public class CollegeAppController {

    @FXML
    private CheckBox chkIB;

    @FXML
    private CheckBox chkAP;

    @FXML
    private RadioButton radNA;

    @FXML
    private RadioButton radEU;

    @FXML
    private RadioButton radAS;

    @FXML
    private ToggleGroup regionGroup;

    @FXML
    private TextArea txtResult;

    @FXML
    public void chkIBSelect() {
        updateCollegePlan();
    }

    @FXML
    public void chkAPSelect() {
        updateCollegePlan();
    }

    @FXML
    public void radNASelect() {
        updateCollegePlan();
    }

    @FXML
    public void radEUSelect() {
        updateCollegePlan();
    }

    @FXML
    public void radASSelect() {
        updateCollegePlan();
    }

    private void updateCollegePlan() {
        // Build program string
        StringBuilder programs = new StringBuilder();
        if (chkIB.isSelected()) {
            programs.append("IB ");
        }
        if (chkAP.isSelected()) {
            programs.append("AP ");
        }
        String programText = programs.toString().trim();
        if (programText.isEmpty()) {
            programText = "None selected";
        }

        // Get selected region from toggle group
        Toggle selectedToggle = regionGroup.getSelectedToggle();
        String region = "No region selected";
        if (selectedToggle != null && selectedToggle instanceof RadioButton) {
            region = ((RadioButton) selectedToggle).getText();
        }

        // Create and show plan
        CollegePlan plan = new CollegePlan(programText, region);
        txtResult.setText(plan.toString());
    }
}
