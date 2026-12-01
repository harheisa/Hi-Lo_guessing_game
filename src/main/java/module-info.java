module com.example.hilogame {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.hilogame to javafx.fxml;
    exports com.example.hilogame;
}