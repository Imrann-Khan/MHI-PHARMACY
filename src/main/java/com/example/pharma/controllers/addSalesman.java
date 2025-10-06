package com.example.pharma.controllers;

import com.example.pharma.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import javafx.scene.control.TextField;

import javafx.stage.Stage;


import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class addSalesman implements Initializable {
    @FXML
    private TextField address;

    @FXML
    private TextField br;

    @FXML
    private Button del;

    @FXML
    private TextField img;

    @FXML
    private TextField name;

    @FXML
    private TextField phone;

    @FXML
    private Button save;

    @FXML
    private TextField id;
    @FXML
    private TextField pass;


    public void initialize(URL url, ResourceBundle resourceBundle) {
        save.setOnMouseClicked(MouseEvent->
        {
            try{
                save();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        del.setOnMouseClicked(MouseEvent->
        {
            try{
                Del();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void Del() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/managerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("MHIPharma");
        stage.setScene(scene);
        stage.setResizable(false);
        Stage currentStage = (Stage) del.getScene().getWindow();
        currentStage.close();
        stage.show();
    }

    public void save() throws IOException {
        String Name=name.getText();
        String Phone=phone.getText();
        String Address=address.getText();
        String Branch=br.getText();
        String User=id.getText();
        String Pass=pass.getText();
        File file1=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\SalesmanBranchInfo.txt");
        Scanner sc=new Scanner(file1);
        boolean p = false;
        while(sc.hasNextLine())
        {
            if(sc.nextLine().equals(User))
            {
                p=true;
                break;
            }
        }
        sc.close();
        if(p==false) {
            File file2 = new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\SalesmanBranchInfo.txt");
            FileWriter hehe = new FileWriter(file2, true);
            hehe.write(User+"\n");
            hehe.write(Pass+"\n");
            hehe.write(Branch+"\n");
            hehe.write(Name + "\n");
            hehe.write(Phone+"\n");
            hehe.write(Address+"\n");
            hehe.close();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/managerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("MHIPharma");
            stage.setScene(scene);
            stage.setResizable(false);
            Stage currentStage = (Stage) del.getScene().getWindow();
            currentStage.close();
            stage.show();
        }
        else {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/accountExistAccount.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("MHIPharma");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        }
    }
}
