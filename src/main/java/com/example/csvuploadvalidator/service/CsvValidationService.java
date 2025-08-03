package com.example.csvuploadvalidator.service;

import com.example.csvuploadvalidator.model.CsvRow;
import com.example.csvuploadvalidator.model.ValidationError;
import com.example.csvuploadvalidator.model.ValidationResponse;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvValidationService {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public ValidationResponse validateCsvFile(MultipartFile file) {
        List<ValidationError> errors = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream()))) {
            String[] header = reader.readNext(); // Skip header row
            
            if (header == null || header.length < 2) {
                errors.add(new ValidationError(1, "Invalid CSV format: Expected Name and DateOfBirth columns"));
                return new ValidationResponse("error", errors);
            }
            
            String[] row;
            int rowNumber = 2; // Start from row 2 (after header)
            
            while ((row = reader.readNext()) != null) {
                validateRow(row, rowNumber, errors);
                rowNumber++;
            }
            
        } catch (IOException | CsvValidationException e) {
            errors.add(new ValidationError(0, "Error reading CSV file: " + e.getMessage()));
        }
        
        String status = errors.isEmpty() ? "success" : "error";
        return new ValidationResponse(status, errors);
    }
    
    private void validateRow(String[] row, int rowNumber, List<ValidationError> errors) {
        // Check if row has enough columns
        if (row.length < 2) {
            errors.add(new ValidationError(rowNumber, "Row has insufficient columns. Expected Name and DateOfBirth"));
            return;
        }
        
        String name = row[0];
        String dateOfBirth = row[1];
        
        // Validate name
        if (name == null || name.trim().isEmpty()) {
            errors.add(new ValidationError(rowNumber, "Name field is empty"));
        }
        
        // Validate date of birth
        if (dateOfBirth == null || dateOfBirth.trim().isEmpty()) {
            errors.add(new ValidationError(rowNumber, "DateOfBirth field is empty"));
        } else {
            validateDateFormat(dateOfBirth.trim(), rowNumber, errors);
        }
    }
    
    private void validateDateFormat(String dateString, int rowNumber, List<ValidationError> errors) {
        try {
            LocalDate.parse(dateString, DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            errors.add(new ValidationError(rowNumber, 
                "Invalid date format: '" + dateString + "'. Expected format: yyyy-MM-dd (e.g., 1990-05-15)"));
        }
    }
} 