package com.example.pharma.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;


public class adminDrugHistory implements Initializable {
    @FXML
    private TableColumn<req,String> brName;

    @FXML
    private TableColumn<req, String> drugName;

    @FXML
    private TableColumn<req, String> item;

    @FXML
    private TableView<req> table;
    ObservableList<req> list= FXCollections.observableArrayList();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        drugName.setCellValueFactory(new PropertyValueFactory<req,String>("drugName"));
        item.setCellValueFactory(new PropertyValueFactory<req,String>("item"));
        brName.setCellValueFactory(new PropertyValueFactory<req,String>("brName"));
        File file=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\reqDrug.txt");
        try {
            Scanner sc=new Scanner(file);
            while(sc.hasNextLine())
            {
                String drug=sc.nextLine();
                String Item=sc.nextLine();
                String branch=sc.nextLine();
                list.add(new req(drug,Item,branch));
                table.setItems(list);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
