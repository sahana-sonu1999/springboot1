package com.example.demo.Pojo;

import lombok.*;

public class Userpojo {

    private long id;
    private   String username;
    private String msisdn;

    private String location;


    public long getId() {
        return id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
    //    private String location;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public Userpojo(String username, String msisdn, String location) {
        this.username = username;
        this.msisdn = msisdn;
        this.location=location;
    }

    public Userpojo() {
    }

    @Override
    public String toString() {
        return "Userpojo{" +
                "username='" + username + '\'' +
                ", msisdn='" + msisdn + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}
