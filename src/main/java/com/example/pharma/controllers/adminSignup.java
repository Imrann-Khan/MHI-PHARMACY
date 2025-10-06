package com.example.pharma.controllers;

import com.example.pharma.HelloApplication;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import java.util.Scanner;

public class adminSignup implements Initializable {

    @FXML
    private DatePicker adminDOB;

    @FXML
    private TextField adminEm;

    @FXML
    private RadioButton adminFemale;

    @FXML
    private TextField adminFname;

    @FXML
    private TextField adminLname;

    @FXML
    private RadioButton adminMale;

    @FXML
    private RadioButton adminOthers;

    @FXML
    private TextField adminPass;

    @FXML
    private TextField adminPh;

    @FXML
    private TextField adminRepass;
    @FXML
    private Button back;
    @FXML
    private Button toDBAdminSignupBtn;
    @Override

    public void initialize(URL url, ResourceBundle resourceBundle) {
        ScaleTransition scale = new ScaleTransition();
        Node designImage = null;
        scale.setNode(designImage);
        scale.setDuration(Duration.millis(3000));
        scale.setCycleCount(TranslateTransition.INDEFINITE);
        scale.setByX(0.1);
        scale.setByY(0.1);
        scale.setAutoReverse(true);
        scale.play();
        back.setOnMouseClicked(MouseEvent ->
        {
            try {
                back();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        toDBAdminSignupBtn.setOnMouseClicked(MouseEvent ->
        {
            try {
                toDBAdminSignup();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }
    private void back() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/adminLogin.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("MHIPharma");
        stage.setScene(scene);
        stage.setResizable(false);
        Stage currentStage = (Stage) back.getScene().getWindow();
        currentStage.close();
        stage.show();
    }
    private void toDBAdminSignup() throws IOException {
        String adminF= adminFname.getText();
        String adminL=adminLname.getText();
        String adminemail = adminEm.getText();
        String adminpass= adminPass.getText();
        String adminrepass= adminRepass.getText();
        String admingender="";
        String adminph=adminPh.getText();
        String admindob= adminDOB.getValue().format(DateTimeFormatter.ofPattern("dd/MM/yy"));
        if(adminMale.isSelected()) admingender="male";
        if(adminFemale.isSelected()) admingender="female";
        if(adminOthers.isSelected()) admingender="others";
        File file1=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\AdminInfo.txt");
        Scanner sc = new Scanner(file1);
        boolean f=false;
        boolean g=false;
        if(adminpass.equals(adminrepass))
        {
            g=true;
        }
        while(sc.hasNext())
        {
            String a=sc.next();
            if(a.equals(adminemail))
            {
                f=true;
                break;
            }
        }
        sc.close();
        if(f==true)
        {
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/accountExistAccount.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Stage stage = new Stage();
                stage.setTitle("MHIPharma");
                stage.setScene(scene);
                stage.setResizable(false);
                stage.show();

        }
        else if(g==true)
        {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/PassowrdMatch.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("MHIPharma");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        }
         else{
                FileWriter writer = new FileWriter(file1, true);
                writer.write(adminemail + "\n");
                writer.write(adminpass + "\n");
                writer.write(adminF + "\n");
                writer.write(adminL + "\n");
                writer.write(admingender + "\n");
                writer.write(adminph + "\n");
                writer.write(admindob + "\n");
                writer.close();
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/adminDashboard.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Stage stage = new Stage();
                stage.setTitle("MHIPharma");
                stage.setScene(scene);
                stage.setResizable(false);
                Stage currentStage = (Stage) toDBAdminSignupBtn.getScene().getWindow();
                currentStage.close();
                stage.show();
        }
    }


}