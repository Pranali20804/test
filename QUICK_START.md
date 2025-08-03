# Quick Start Guide

## Prerequisites
- Java 17 or higher (✅ You have Java 17.0.12)
- Maven (will be downloaded automatically via wrapper)

## Running the Application

### Option 1: Using Maven Wrapper (Recommended)
```bash
# Build and run the application
.\mvnw.cmd spring-boot:run
```

### Option 2: Using the provided batch file
```bash
# Double-click run.bat or run from command line
run.bat
```

### Option 3: Using an IDE
1. Open the project in IntelliJ IDEA, Eclipse, or VS Code
2. Import as Maven project
3. Run `CsvUploadValidatorApplication.java`

## Testing the Application

1. **Start the application** using one of the methods above
2. **Open your browser** and go to: `http://localhost:8080`
3. **Upload the sample file**: `sample_users.csv` (included in the project)
4. **View validation results** - you should see errors for invalid date formats

## Expected Results

When you upload `sample_users.csv`, you should see validation errors for:
- Row 3: Invalid date format (1994/03/30)
- Row 4: Invalid date format (30-04-1991)
- Row 5: Invalid date format (1995.11.22)
- Row 6: Invalid date format (22-Aug-1993)
- Row 7: Invalid date format (19980817)
- Row 8: Invalid date (1993-02-30)
- Row 9: Invalid date format (not-a-date)
- Row 10: Missing DateOfBirth
- Row 11: Missing Name
- Row 12: Missing both fields

## API Testing

Test the REST API directly:
```bash
# Health check
curl http://localhost:8080/api/csv/health

# Upload CSV file (using curl)
curl -X POST -F "file=@sample_users.csv" http://localhost:8080/api/csv/validate
```

## Troubleshooting

### Port 8080 already in use
- Change the port in `src/main/resources/application.properties`
- Or kill the process using port 8080

### Maven wrapper issues
- Delete `.mvn` folder and try again
- Or install Maven globally and use `mvn` commands

### Java version issues
- Ensure JAVA_HOME is set to Java 17
- Run `java -version` to verify

## Features Implemented

✅ **Backend Requirements:**
- REST API for CSV file upload
- Validation for missing Name and DateOfBirth fields
- Validation for date format (yyyy-MM-dd)
- JSON response with status and row-wise errors

✅ **Frontend Requirements:**
- Modern HTML interface with drag-and-drop
- Real-time validation feedback
- Error display with row numbers
- Responsive design

✅ **Additional Features:**
- Sample CSV file for testing
- Comprehensive documentation
- Maven wrapper for easy setup
- Health check endpoint
- CORS support for cross-origin requests 