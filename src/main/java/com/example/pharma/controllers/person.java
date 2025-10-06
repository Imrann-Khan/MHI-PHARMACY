package com.example.pharma.controllers;

public abstract class person {

    abstract void see_drugs();

    abstract void see_drugs_branch();

    abstract void add_drugs(String name, String company, String production_date, String expire_date);

    abstract void remove_drugs();
}
