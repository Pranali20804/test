package com.example.csvuploadvalidator.model;

import java.time.LocalDate;

public class CsvRow {
    private String name;
    private String dateOfBirth;
    private LocalDate parsedDateOfBirth;

    public CsvRow() {}

    public CsvRow(String name, String dateOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate getParsedDateOfBirth() {
        return parsedDateOfBirth;
    }

    public void setParsedDateOfBirth(LocalDate parsedDateOfBirth) {
        this.parsedDateOfBirth = parsedDateOfBirth;
    }

    @Override
    public String toString() {
        return "CsvRow{" +
                "name='" + name + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                '}';
    }
} 