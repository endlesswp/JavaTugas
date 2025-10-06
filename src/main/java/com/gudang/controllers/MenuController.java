
package com.gudang.controllers;

import com.gudang.App;
import javafx.fxml.FXML;

public class MenuController {

    @FXML
    public void toBarang() {
        App.setRoot("barang");
    }

    @FXML
    public void toSupplier() {
        App.setRoot("supplier");
    }

    @FXML
    public void toCustomer() {
        // Halaman customer tidak diminta untuk NPM ganjil; placeholder:
        // App.setRoot("customer");
    }

    @FXML
    public void logout() {
        App.setRoot("login");
    }
}
