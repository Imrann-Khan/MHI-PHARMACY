package com.example.pharma.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;

public class generateBill implements Initializable {
    @FXML
    private Button add;

    @FXML
    private TextField billlFrom;

    @FXML
    private TextField billFromAdd;

    @FXML
    private TextField date;

    @FXML
    private TextField drugName;

    @FXML
    private Label pr;

    @FXML
    private TextField shipToAdd;

    @FXML
    private TextField shipTo;

    @FXML
    private TextField shipToPhone;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        add.setOnMouseClicked(MouseEvent->
        {
            try {
                add();
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        });
    }
    private void add() throws FileNotFoundException {
        String billfrom=billlFrom.getText();
        String branch=billFromAdd.getText();
        String billto=shipTo.getText();
        String shipto=shipToAdd.getText();
        String Date=date.getText();
        String shipPhone=shipToPhone.getText();
        String drug=drugName.getText();
        File file2=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\generateBill"+branch+".txt");
        File file1=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\generateBill.txt");
        Scanner sc=new Scanner(file2);
        boolean p=false;
        while(sc.hasNextLine())
        {
            if(drug.equals(sc.nextLine()))
            {
                p=true;
                break;
            }
        }
        sc.close();
        String prr="";
        if(p)
        {
            sc=new Scanner(file1);
            while(sc.hasNextLine())
            {
                if(drug.equals(sc.nextLine()))
                {
                    prr=sc.nextLine();
                    break;
                }
            }
        }
        sc.close();
        int total=0;
        int g=Integer.parseInt(prr);
        try{
            total+=g;
        } catch (Exception e) {
            if(g<20)
            throw new ArithmeticException("Bill less than 10 can't be added");
        }
        String h=String.valueOf(total);
        pr.setText(h);
        System.out.println(pr);
    }
}
