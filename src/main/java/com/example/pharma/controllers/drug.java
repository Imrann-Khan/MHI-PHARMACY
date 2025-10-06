package com.example.pharma.controllers;

public class drug {
    private String drugname1;
    private String item;
    private String expire;

    public drug(String drugname1, String item, String expire) {
        this.drugname1 = drugname1;
        this.item = item;
        this.expire = expire;
    }

    public String getDrugname1() {
        return drugname1;
    }

    public void setDrugname1(String drugname1) {
        this.drugname1 = drugname1;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getExpire() {
        return expire;
    }

    public void setExpire(String expire) {
        this.expire = expire;
    }
}
