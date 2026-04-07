package com.example.myapplication;

public class Country {
    private String name;      // Tên quốc gia
    private int population;   // Dân số
    private int flagResId;    // Resource ID của hình cờ/biểu tượng

    public Country(String name, int population, int flagResId) {
        this.name = name;
        this.population = population;
        this.flagResId = flagResId;
    }

    // --- Getters & Setters ---
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPopulation() { return population; }
    public void setPopulation(int population) { this.population = population; }

    public int getFlagResId() { return flagResId; }
    public void setFlagResId(int flagResId) { this.flagResId = flagResId; }
}
