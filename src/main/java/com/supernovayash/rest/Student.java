package com.supernovayash.rest;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Student {
    private String name;
    private int score;
    private int id;

    // Required by JAXB


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
