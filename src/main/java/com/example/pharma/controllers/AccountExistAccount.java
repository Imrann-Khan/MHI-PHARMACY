package com.example.pharma.controllers;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class AccountExistAccount {

    @FXML
    void ok(MouseEvent event) {

        ((Stage)(((Node)event.getSource()).getScene().getWindow())).close();
    }

}
