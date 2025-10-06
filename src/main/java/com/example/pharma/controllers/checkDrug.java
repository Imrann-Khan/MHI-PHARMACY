package com.example.pharma.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class checkDrug implements Initializable {

    @FXML
    private TextField drugName;

    @FXML
    private TableColumn<drug, String> drugName1;

    @FXML
    private Label exp;

    @FXML
    private TableColumn<drug, String> expireDate;

    @FXML
    private TableColumn<drug, String> item;

    @FXML
    private Button search;

    @FXML
    private TableView<drug> table;
    ObservableList<drug> list= FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
            drugName1.setCellValueFactory(new PropertyValueFactory<drug,String>("drugname1"));
            item.setCellValueFactory(new PropertyValueFactory<drug,String>("item"));
            expireDate.setCellValueFactory(new PropertyValueFactory<drug,String>("expire"));
            search.setOnMouseClicked(MouseEvent->
            {
                try{
                    search();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
    }
    private void search() throws FileNotFoundException {
        String drugs=drugName.getText();
        File file1=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\curMan.txt");
        Scanner sc=new Scanner(file1);
        String a=sc.nextLine();
        String b=sc.nextLine();
        File file=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\"+b+".txt");
        Scanner sc1=new Scanner(file);
        String drugg="",expire="",item="";
        while(sc1.hasNextLine())
        {
            drugg=sc1.nextLine();
            if(drugg.equals(drugs)) {
            item = sc1.nextLine();
            String e=sc1.nextLine();
            expire=sc1.nextLine();
            list.add(new drug(drugs,item,expire));
            break;
        }
        }
        sc1.close();
        table.setItems(list);
    }
}
