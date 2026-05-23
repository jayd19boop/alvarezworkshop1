module com.example.alvarezworkshop23 {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.dlsc.formsfx;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;
    opens com.example.alvarezworkshop23 to javafx.fxml;
    exports com.example.alvarezworkshop23;
}