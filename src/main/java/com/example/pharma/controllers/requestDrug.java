package com.example.pharma.controllers;

import com.example.pharma.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class requestDrug implements Initializable {
    @FXML
    private TextField amountField;

    @FXML
    private Button cancel;

    @FXML
    private TextField drugNameField;

    @FXML
    private Button save;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
            save.setOnMouseClicked(MouseEvent->
            {
                try {
                    save();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        cancel.setOnMouseClicked(MouseEvent->
        {
            try{
                cancel();
            }catch (IOException e){
                e.printStackTrace();
            }
        });
    }

    private void save() throws IOException {
        String drugName=drugNameField.getText();
        String Amount = amountField.getText();
        File fileEx=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\curSal.txt");
        Scanner sc=new Scanner(fileEx);
        String a=sc.nextLine();
        String b=sc.nextLine();
        String branch=sc.nextLine();
        File file=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\reqDrug.txt");
        FileWriter hehe=new FileWriter(file,true);
        hehe.write(drugName+'\n');
        hehe.write(Amount+'\n');
        hehe.write(branch+'\n');
        hehe.close();
    }
    private void cancel() throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/managerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("MHIPharma");
        stage.setScene(scene);
        stage.setResizable(false);
        Stage currentStage = (Stage) cancel.getScene().getWindow();
        currentStage.close();
        stage.show();
    }
}
