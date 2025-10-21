module com.example.ase25_26 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires org.slf4j;
    requires org.slf4j.nop;

    requires javafx.graphics;

    //HelloApplication
    opens com.example.ase25_26 to javafx.fxml;
    exports com.example.ase25_26;

    //CollegeApp
    opens CollegeApp to javafx.fxml;
    exports CollegeApp;

    //loginsignup
    opens loginsignup to javafx.fxml;
    exports loginsignup;

    exports gradebookT;
    opens gradebookT to javafx.fxml;

    exports eggcatch;
    opens eggcatch to javafx.fxml;

    exports csvApp;
    opens csvApp to javafx.fxml;

    exports quizApp;
    opens quizApp to javafx.fxml;

}