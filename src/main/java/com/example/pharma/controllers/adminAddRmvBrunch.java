package com.example.pharma.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class adminAddRmvBrunch implements Initializable {
    @FXML
    private TextField bName;

    @FXML
    private TextField lc;

    @FXML
    private TextField mID;

    @FXML
    private TextField mName;

    @FXML
    private TextField mNum;

    @FXML
    private TextField mPass;
    @FXML
    private Button save;
    @FXML
    private Button cancel;
    @FXML
    private TableView<managerBranchInfo> managerTable;
    @FXML
    private TableColumn<managerBranchInfo, String> brName;
    @FXML
    private TableColumn<managerBranchInfo, String> location;
    @FXML
    public TableColumn<managerBranchInfo, String> manager;


    ObservableList<managerBranchInfo> list=FXCollections.observableArrayList();

    public void initialize(URL url, ResourceBundle resourceBundle) {

        brName.setCellValueFactory(new PropertyValueFactory<managerBranchInfo,String>("branch"));
        location.setCellValueFactory(new PropertyValueFactory<managerBranchInfo,String>("location"));
        manager.setCellValueFactory(new PropertyValueFactory<managerBranchInfo,String>("manager"));
        managerTable.setItems(list);
        try {
            set();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        save.setOnMouseClicked(MouseEvent->
        {
            try
            {
                save();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        });
        cancel.setOnMouseClicked(MouseEvent->
        {
            try
            {
                cancel();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        });
    }

    private void cancel() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(startPage.class.getResource("/adminDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setTitle("MHIPharmacy");
        stage.setScene(scene);
        Stage currentStage = (Stage) cancel.getScene().getWindow();
        currentStage.close();
        stage.show();
    }

    private void save() throws IOException {
        String branch=bName.getText();
        String mannName=mName.getText();
        String loc=lc.getText();
        String manNum=mNum.getText();
        String manID=mID.getText();
        String manPass=mPass.getText();
        File file=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\ManagerBranchInfo.txt");
        Scanner sc=new Scanner(file);
        boolean p=false;
        while(sc.hasNextLine())
        {
            if(branch.equals(sc.nextLine()))
            {
                p=true;
                break;
            }
        }
        sc.close();
        if(p==false) {
            FileWriter hehe = new FileWriter(file, true);
            hehe.write(manID + "\n");
            hehe.write(manPass + "\n");
            hehe.write(mannName + "\n");
            hehe.write(branch + "\n");
            hehe.write(loc + "\n");
            hehe.write(manNum + "\n");
            hehe.close();
            File file2=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\ManagerInfo.txt");
            FileWriter hehe1=new FileWriter(file2,true);
            hehe1.write(branch+'\n');
            hehe1.write(loc+'\n');
            hehe1.write(mannName+'\n');
            hehe1.close();
        }
    }
    public void set() throws FileNotFoundException {
        File file=new File("C:\\Users\\DCL\\Downloads\\project\\MHI-Pharmacy-main (2)\\MHI-Pharmacy-main\\src\\main\\resources\\textFiles\\ManagerInfo.txt");
        Scanner sc=new Scanner(file);
        while(sc.hasNextLine()) {
            String branch = sc.nextLine();
            String loc = sc.nextLine();
            String manager = sc.nextLine();
            list.add(new managerBranchInfo(branch,loc,manager));
        }
        sc.close();
        managerTable.setItems(list);
    }
}
