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

public class expireCheck implements Initializable {

    @FXML
    private TableColumn<branchDrugInfo,String> drugName;

    @FXML
    private TableColumn<branchDrugInfo,String> expireDate;

    @FXML
    private TableColumn<branchDrugInfo,String> no;

    @FXML
    private TableColumn<branchDrugInfo,String> item;

    @FXML
    private TableView<branchDrugInfo> table;
    ObservableList<branchDrugInfo> list= FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        no.setCellValueFactory(new PropertyValueFactory<branchDrugInfo,String>("no"));
        drugName.setCellValueFactory(new PropertyValueFactory<branchDrugInfo,String>("drugName"));
        item.setCellValueFactory(new PropertyValueFactory<branchDrugInfo,String>("productionDate"));
        expireDate.setCellValueFactory(new PropertyValueFactory<branchDrugInfo,String>("expireDate"));
        table.setItems(list);
        try {
            set();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void set() throws FileNotFoundException {
        File file1=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\curMan.txt");
        Scanner sc=new Scanner(file1);
        String a=sc.nextLine();
        String b=sc.nextLine();
        sc.close();
        File file=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\"+b+".txt");
        Scanner sc1=new Scanner(file);
        while(sc1.hasNextLine()) {
            String no = sc1.nextLine();
            String drug = sc1.nextLine();
            String item = sc1.nextLine();
            String e=sc1.nextLine();
            String expire=sc1.nextLine();
            list.add(new branchDrugInfo(no,drug,item,expire));
        }
        sc1.close();
        table.setItems(list);
    }
}
