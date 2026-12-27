package com.example.deodashcrash;
public enum Category { COMBAT("Combat"), MOVEMENT("Movement"), RENDER("Render"), PLAYER("Player"), UTIL("Util"); private final String name; Category(String name){this.name=name;} public String getName(){return name;} }
