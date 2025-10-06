module com.gudang {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.gudang to javafx.fxml;
    exports com.gudang;
}
