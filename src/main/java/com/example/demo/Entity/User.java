package com.example.demo.Entity;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;



@Entity
public class User {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
     private long userid;
    @NotNull
     private   String username;
    @NotNull
     private String msisdn;
    @NotNull
    private String location;

    public String getLocation() {
        return this.location;
    }

    public long getUserid() {
        return userid;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getUsername() {
        return username;
    }

    public String getMsisdn() {
        return msisdn;
    }


    public void setUsername(String username) {
        this.username = username;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }


    public User(String username, String msisdn,String location) {
        this.username = username;
        this.msisdn = msisdn;
        this.location=location;
    }

    public User() {
    }


    @Override
    public String toString() {
        return "User{" +
                "userid=" + userid +
                ", username='" + username + '\'' +
                ", msisdn='" + msisdn + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}
