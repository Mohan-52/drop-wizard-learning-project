package com.mohan.model;

public class Student {
    private Long id;
    private String name;
    private String favTech;

    public Student(Long id, String name, String favTech) {
        this.id = id;
        this.name = name;
        this.favTech = favTech;
    }

    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFavTech() {
        return favTech;
    }

    public void setFavTech(String favTech) {
        this.favTech = favTech;
    }
}
