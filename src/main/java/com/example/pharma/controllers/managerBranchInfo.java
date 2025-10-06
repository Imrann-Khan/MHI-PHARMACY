package com.example.pharma.controllers;

import javafx.beans.property.SimpleStringProperty;

public class managerBranchInfo {
    public String branch;
    public String location;
    public String manager;

    public managerBranchInfo(String branch, String location, String manager) {
        this.branch = branch;
        this.location = location;
        this.manager = manager;
    }

    public String getBranch() {
        return branch;
    }

    public String getLocation() {
        return location;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public String getManager() {
        return manager;
    }

}
