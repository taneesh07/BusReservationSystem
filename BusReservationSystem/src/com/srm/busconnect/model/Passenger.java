package com.srm.busconnect.model;

import java.io.Serializable;

public class Passenger implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    private String gender;
    private String idType;
    private String idNumber;

    public Passenger(String name, int age, String gender, String idType, String idNumber) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.idType = idType;
        this.idNumber = idNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getIdType() {
        return idType;
    }

    public String getIdNumber() {
        return idNumber;
    }
}
