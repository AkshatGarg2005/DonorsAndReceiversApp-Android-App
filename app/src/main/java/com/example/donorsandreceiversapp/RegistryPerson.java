package com.example.donorsandreceiversapp;

public class RegistryPerson {
    private String name;
    private String bloodGroup;
    private String type; // "Donor" or "Receiver"
    private String contactNumber;

    public RegistryPerson(String name, String bloodGroup, String type, String contactNumber) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.type = type;
        this.contactNumber = contactNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}