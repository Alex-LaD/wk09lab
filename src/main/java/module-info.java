module com.example.wk09lab {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.wk09lab to javafx.fxml;
    exports com.example.wk09lab;
}