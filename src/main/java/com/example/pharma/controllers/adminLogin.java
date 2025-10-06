package com.example.pharma.controllers;

import com.example.pharma.HelloApplication;
import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class adminLogin implements Initializable {
    public AnchorPane adminLoginPg;
    public ImageView designImage;
    public Button backtorolpage;
    @FXML
    private Button login;
    @FXML
    private TextField adminNameField;

    @FXML
    private PasswordField adminPassField;
    @FXML
    private Button signup;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ScaleTransition scale = new ScaleTransition();
        scale.setNode(designImage);
        scale.setDuration(Duration.millis(3000));
        scale.setCycleCount(TranslateTransition.INDEFINITE);
        scale.setByX(0.1);
        scale.setByY(0.1);
        scale.setAutoReverse(true);
        scale.play();
        backtorolpage.setOnMouseClicked(MouseEvent->
        {
            try
            {
                backtorolpage();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        login.setOnMouseClicked(MouseEvent->
        {
            try
            {
                mngerLogin();
            } catch (Exception e) {
                    throw new RuntimeException(e);
            }
        });
        signup.setOnMouseClicked(MouseEvent->
        {
            try
            {
                mngrSignup();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

    }
    private void backtorolpage() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/loginRolePage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("MHIPharma");
        stage.setScene(scene);
        stage.setResizable(false);
        Stage currentStage = (Stage) backtorolpage.getScene().getWindow();
        currentStage.close();
        stage.show();
    }
    private void mngerLogin() throws IOException {
        File file=new File("src\\main\\resources\\textFiles\\AdminInfo.txt");
        String user= adminNameField.getText();
        String pass=adminPassField.getText();
        boolean p=false;
        Scanner sc = new Scanner(file);
        String Fname=null,Lname=null,gender=null,dob=null,phone=null;
        while(sc.hasNextLine())
        {
            String a=sc.nextLine();
            if(a.equals(user))
            {
                String b=sc.nextLine();
                if(b.equals(pass))
                {
                    Fname=sc.nextLine();
                    Lname=sc.nextLine();
                    gender=sc.nextLine();
                    phone=sc.nextLine();
                    dob=sc.nextLine();
                    sc.close();
                    p=true;
                    File file2=new File("src\\main\\resources\\textFiles\\AdminInfo.txt");
                    FileWriter cur=new FileWriter(file2);
                    cur.write(Fname+"\n");
                    cur.write(Lname+"\n");
                    cur.write(gender+"\n");
                    cur.write(phone+"\n");
                    cur.write(dob+"\n");
                    cur.close();
                    break;
                }
            }
        }
        if(p==false)
        {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/PassowrdMatch.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("MHIPharma");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        }
        if(p==true) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/adminDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("MHIPharma");
            stage.setScene(scene);
            stage.setResizable(false);
            Stage currentStage = (Stage) login.getScene().getWindow();
            currentStage.close();
            stage.show();
        }
    }
    private void mngrSignup() throws IOException {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/adminSignup.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("MHIPharma");
            stage.setScene(scene);
            stage.setResizable(false);
            Stage currentStage = (Stage) signup.getScene().getWindow();
            currentStage.close();
            stage.show();

    }
}