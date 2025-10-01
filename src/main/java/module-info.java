module com.example.frogrps {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.almasb.fxgl.all;

    opens com.example.frogrps to javafx.fxml;
    exports com.example.frogrps;
}