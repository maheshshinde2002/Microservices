package com.example.RedisSpringBootApp.model;


import java.io.Serializable;

public class Country implements Serializable {

    private Integer no;
    private String name;
    private String countryCode;

    public Integer getNo() {
        return no;
    }

    public void setNo(Integer no) {
        this.no = no;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Country(Integer no, String countryCode, String name) {
        this.no = no;
        this.countryCode = countryCode;
        this.name = name;
    }

    public Country() {
        super();
    }

    @Override
    public String toString() {
        return "Country{" +
                "no=" + no +
                ", name='" + name + '\'' +
                ", countryCode='" + countryCode + '\'' +
                '}';
    }
}
