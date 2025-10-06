
package com.gudang.controllers;

import com.gudang.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblError;

    @FXML
    public void onLogin(ActionEvent e) {
        String u = txtUsername.getText() == null ? "" : txtUsername.getText().trim();
        String p = txtPassword.getText() == null ? "" : txtPassword.getText().trim();

        if (u.equals("admin") && p.equals("123")) {
            App.setRoot("menu");
        } else {
            lblError.setText("Login gagal!");
        }
    }
}
