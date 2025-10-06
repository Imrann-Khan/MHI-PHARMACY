package com.example.pharma.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import java.util.Scanner;

public class adminAddRmvDrug implements Initializable {
    @FXML
    private Button add;

    @FXML
    private TextField bName;

    @FXML
    private TextField dName;

    @FXML
    private DatePicker eDate;

    @FXML
    private TextField id;

    @FXML
    private DatePicker pDate;

    @FXML
    private TextField qnt;

    @FXML
    private Button remove;

    public void initialize(URL url, ResourceBundle resourceBundle) {

        add.setOnMouseClicked(MouseEvent->
        {
            try
            {
                add();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

    }
    public void add() throws IOException {
        String ID=id.getText();
        String dname=dName.getText();
        String bname=bName.getText();
        String quantity=qnt.getText();
        String pdate=pDate.getValue().format(DateTimeFormatter.ofPattern("dd/MM/yy"));
        String edate=eDate.getValue().format(DateTimeFormatter.ofPattern("dd/MM/yy"));
            File file1=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\"+bname+".txt");
            FileWriter hehe2=new FileWriter(file1,true);
            hehe2.write(ID+"\n");
            hehe2.write(dname+"\n");
            hehe2.write(quantity+"\n");
            hehe2.write(pdate+"\n");
            hehe2.write(edate+"\n");
            hehe2.close();
    }
}
