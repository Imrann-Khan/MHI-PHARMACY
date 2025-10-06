package com.example.pharma.controllers;

import com.example.pharma.HelloApplication;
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

public class managerLogin implements Initializable {
    public ImageView designImage;
    public Button back;
    @FXML
    private Button login;
    @FXML
    private TextField managerNameField;

    @FXML
    private PasswordField managerPassField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        back.setOnMouseClicked(MouseEvent->
        {
            try
            {
                back();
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

        ScaleTransition scale = new ScaleTransition();
        scale.setNode(designImage);
        scale.setDuration(Duration.millis(3000));
        scale.setCycleCount(TranslateTransition.INDEFINITE);
        scale.setByX(0.1);
        scale.setByY(0.1);
        scale.setAutoReverse(true);
        scale.play();
    }

    private void back() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/loginRolePage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("MHIPharma");
        stage.setScene(scene);
        stage.setResizable(false);
        Stage currentStage = (Stage) back.getScene().getWindow();
        currentStage.close();
        stage.show();
    }
    private void mngerLogin() throws IOException {
        File file=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\ManagerBranchInfo.txt");
        String user= managerNameField.getText();
        String pass=managerPassField.getText();
        boolean p=false;
        Scanner sc = new Scanner(file);
        String ID=null,name=null,branch=null,loc=null;
        while(sc.hasNextLine())
        {
            ID=sc.nextLine();
            if(ID.equals(user))
            {
                String pas=sc.nextLine();
                if(pas.equals(pass))
                {
                    name=sc.nextLine();
                    branch=sc.nextLine();
                    loc=sc.nextLine();
                    sc.close();
                    p=true;
                    File file2=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\curMan.txt");
                    FileWriter cur=new FileWriter(file2);
                    cur.write(name+"\n");
                    cur.write(branch+"\n");
                    cur.write(loc+"\n");
                    cur.write(ID+"\n");
                    cur.close();
                    break;
                }
            }
        }
        if(p==true) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/managerDashboard.fxml"));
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

}
