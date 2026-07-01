package com.example.java2lesson6;

import java.io.Serializable;

public class User implements Serializable {

    private String name;
    private String profession;

    private String avatarUrl;

    private String description;

    public User(String name, String profession, String avatarUrl, String description){
        this.name = name;
        this.profession=profession;
        this.avatarUrl=avatarUrl;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }
    public String getDescription(){
        return description;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", profession='" + profession + '\'' +
                '}';
    }
}
