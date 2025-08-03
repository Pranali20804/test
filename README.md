# CSV Upload & Date Validation Application

A Spring Boot web application that accepts CSV file uploads and validates the data for missing fields and invalid date formats.

## Features

- **CSV File Upload**: Accepts CSV files through a modern web interface
- **Data Validation**: Validates each row for:
  - Missing Name field
  - Missing DateOfBirth field
  - Invalid date format (must be yyyy-MM-dd)
- **Error Reporting**: Returns detailed row-wise error messages
- **Modern UI**: Responsive web interface with drag-and-drop functionality
- **Real-time Feedback**: Shows validation results immediately

## Technology Stack

### Backend
- **Spring Boot 3.2.0**: Main framework
- **Java 17**: Programming language
- **OpenCSV**: CSV parsing library
- **Spring Web**: REST API support
- **Spring Validation**: Input validation

### Frontend
- **HTML5**: Structure
- **CSS3**: Modern styling with gradients and animations
- **JavaScript**: Client-side functionality
- **Fetch API**: HTTP requests

## Project Structure

```
csv-upload-validator/
├── src/
│   ├── main/
│   │   ├── java/com/example/csvuploadvalidator/
│   │   │   ├── CsvUploadValidatorApplication.java
│   │   │   ├── controller/
│   │   │   │   └── CsvValidationController.java
│   │   │   ├── model/
│   │   │   │   ├── CsvRow.java
│   │   │   │   ├── ValidationError.java
│   │   │   │   └── ValidationResponse.java
│   │   │   └── service/
│   │   │       └── CsvValidationService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           └── index.html
├── sample_users.csv
├── pom.xml
└── README.md
```

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Installation & Running

1. **Clone or download the project**
   ```bash
   git clone <repository-url>
   cd csv-upload-validator
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open your browser and navigate to: `http://localhost:8080`
   - The application will be ready to accept CSV file uploads

### Alternative: Using JAR file
```bash
mvn clean package
java -jar target/csv-upload-validator-1.0.0.jar
```

## API Endpoints

### POST `/api/csv/validate`
Upload and validate a CSV file.

**Request:**
- Method: POST
- Content-Type: multipart/form-data
- Parameter: `file` (CSV file)

**Response:**
```json
{
  "status": "success|error",
  "errors": [
    {
      "row": 3,
      "message": "Invalid date format: '1994/03/30'. Expected format: yyyy-MM-dd (e.g., 1990-05-15)"
    }
  ]
}
```

### GET `/api/csv/health`
Health check endpoint.

**Response:**
```
CSV Validation Service is running!
```

## CSV Format Requirements

The application expects CSV files with the following format:

```csv
Name,DateOfBirth
John Doe,1990-05-15
Jane Smith,1985-07-20
```

### Validation Rules
1. **Name Field**: Must not be empty
2. **DateOfBirth Field**: Must not be empty
3. **Date Format**: Must be in `yyyy-MM-dd` format (e.g., 1990-05-15)

## Testing

### Sample Data
A sample CSV file (`sample_users.csv`) is included with various test cases:

```csv
Name,DateOfBirth
John Doe,1990-05-15          # Valid
Jane Smith,1985-07-20        # Valid
Alex Johnson,1994/03/30      # Invalid format
Chris Lee,30-04-1991         # Invalid format
Emily Clark,1995.11.22       # Invalid format
Tom Brown,22-Aug-1993        # Invalid format
Samantha Wright,19980817     # Invalid format
Peter Miles,1993-02-30       # Invalid date (Feb 30 doesn't exist)
Lucy Evans,not-a-date        # Invalid format
Mark Taylor,                 # Missing DateOfBirth
 ,1990-01-01                 # Missing Name
 ,                           # Missing both fields
```

### Expected Validation Results
When uploading the sample file, you should see errors for:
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

## Features in Detail

### Backend Features
- **File Upload Handling**: Supports multipart file uploads
- **CSV Parsing**: Uses OpenCSV for robust CSV parsing
- **Date Validation**: Strict yyyy-MM-dd format validation
- **Error Collection**: Collects all errors before returning response
- **CORS Support**: Enabled for cross-origin requests

### Frontend Features
- **Drag & Drop**: Modern file upload interface
- **Real-time Validation**: Immediate feedback on file upload
- **Responsive Design**: Works on desktop and mobile devices
- **Error Display**: Clear, organized error presentation
- **Loading States**: Visual feedback during processing

## Configuration

### Application Properties
- **Server Port**: 8080
- **File Upload Limit**: 10MB
- **Logging**: Debug level for development

### Customization
You can modify the following in `application.properties`:
- Server port
- File upload limits
- Logging levels

## Troubleshooting

### Common Issues

1. **Port Already in Use**
   - Change the port in `application.properties`
   - Or kill the process using the port

2. **File Upload Fails**
   - Check file size (max 10MB)
   - Ensure file is CSV format
   - Verify file is not corrupted

3. **Date Validation Issues**
   - Ensure dates are in yyyy-MM-dd format
   - Check for valid dates (e.g., Feb 30 is invalid)

### Logs
Check the console output for detailed error messages and validation results.

## Development

### Adding New Validation Rules
1. Modify `CsvValidationService.java`
2. Add new validation logic in `validateRow()` method
3. Update error messages as needed

### Extending the API
1. Add new endpoints in `CsvValidationController.java`
2. Create corresponding service methods
3. Update frontend if needed

## License

This project is created for educational purposes as part of an intern assignment.

## Contact

For questions or issues, please refer to the project documentation or contact the development team. 