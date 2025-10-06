package com.example.pharma.controllers;

public class req {
    private String drugName;
    private String item;
    private String brName;

    public req(String drugName, String item, String brName) {
        this.drugName = drugName;
        this.item = item;
        this.brName = brName;
    }

    public String getDrugName() {
        return drugName;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getBrName() {
        return brName;
    }

    public void setBrName(String brName) {
        this.brName = brName;
    }
}
