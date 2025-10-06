package com.example.pharma.controllers;

import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class salesmanLogin implements Initializable {
    @FXML
    public ImageView designImage;
    @FXML
    public Button back;
    @FXML
    public Button loginToDashboard;
    @FXML
    private TextField user;
    @FXML
    private PasswordField pass;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        back.setOnMouseClicked(MouseEvent->
        {
            try
            {
                startPage();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        loginToDashboard.setOnMouseClicked(MouseEvent->
        {
            try
            {
                salesmanloginToDashboard();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });


        ScaleTransition scale = new ScaleTransition();
        scale.setNode(designImage);
        scale.setDuration(Duration.millis(3000));
        scale.setCycleCount(TranslateTransition.INDEFINITE);
        scale.setByX(0.1);
        scale.setByY(0.1);
        scale.setAutoReverse(true);
        scale.play();
    }
    public void startPage() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(startPage.class.getResource("/loginRolePage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("MHIPharmacy");
        stage.setScene(scene);
        Stage currentStage = (Stage) back.getScene().getWindow();
        currentStage.close();
        stage.show();
    }
    public void salesmanloginToDashboard() throws IOException {
        String User=user.getText();
        String Pass=pass.getText();
        File file1=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\SalesmanBranchInfo.txt");
        Scanner sc=new Scanner(file1);
        String Address="";
        String Branch="";
        String name="";
        String p="";
        boolean s=false;
        while ((sc.hasNextLine()))
        {
            String u=sc.nextLine();
            if(User.equals(u))
            {
                p=sc.nextLine();
                if(Pass.equals(p)) {
                    Branch = sc.nextLine();
                    name = sc.nextLine();
                    String ph = sc.nextLine();
                    Address = sc.nextLine();
                    s=true;
                    break;
                }
            }
        }
        sc.close();
        if(s==true) {
            File file2 = new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\curSal.txt");
            FileWriter hehe = new FileWriter(file2);
            hehe.write(name + "\n");
            hehe.write(Address + "\n");
            hehe.write(Branch + "\n");
            hehe.write(User + "\n");
            hehe.close();
            FXMLLoader fxmlLoader = new FXMLLoader(startPage.class.getResource("/salesmanDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("MHIPharmacy");
            stage.setScene(scene);
            Stage currentStage = (Stage) loginToDashboard.getScene().getWindow();
            currentStage.close();
            stage.show();
        }
    }

}
