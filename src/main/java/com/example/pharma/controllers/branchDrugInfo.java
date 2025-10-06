package com.example.pharma.controllers;

public class branchDrugInfo {
    private String no;
    private String drugName;
    private String productionDate;
    private String expireDate;

    public branchDrugInfo(String no, String drugName, String productionDate, String expireDate) {
        this.no = no;
        this.drugName = drugName;
        this.productionDate = productionDate;
        this.expireDate = expireDate;
    }

    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public String getDrugName() {
        return drugName;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public String getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(String productionDate) {
        this.productionDate = productionDate;
    }

    public String getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(String expireDate) {
        this.expireDate = expireDate;
    }
}
