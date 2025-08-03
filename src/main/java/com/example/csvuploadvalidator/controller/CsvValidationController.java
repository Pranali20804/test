package com.example.csvuploadvalidator.controller;

import com.example.csvuploadvalidator.model.ValidationResponse;
import com.example.csvuploadvalidator.service.CsvValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/csv")
@CrossOrigin(origins = "*")
public class CsvValidationController {

    @Autowired
    private CsvValidationService csvValidationService;

    @PostMapping("/validate")
    public ResponseEntity<ValidationResponse> validateCsvFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            ValidationResponse errorResponse = new ValidationResponse("error", 
                java.util.List.of(new com.example.csvuploadvalidator.model.ValidationError(0, "Please select a file to upload")));
            return ResponseEntity.badRequest().body(errorResponse);
        }

        if (!file.getOriginalFilename().toLowerCase().endsWith(".csv")) {
            ValidationResponse errorResponse = new ValidationResponse("error", 
                java.util.List.of(new com.example.csvuploadvalidator.model.ValidationError(0, "Please upload a CSV file")));
            return ResponseEntity.badRequest().body(errorResponse);
        }

        ValidationResponse response = csvValidationService.validateCsvFile(file);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("CSV Validation Service is running!");
    }
} 