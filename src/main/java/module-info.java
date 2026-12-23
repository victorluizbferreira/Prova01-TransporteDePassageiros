module com.example.prova01transportedepassageiros {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.prova01transportedepassageiros to javafx.fxml;
    exports com.example.prova01transportedepassageiros;
}