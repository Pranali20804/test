@echo off
echo CSV Upload & Validation Application
echo ===================================
echo.

REM Check if Maven is available
mvn -version >nul 2>&1
if %errorlevel% equ 0 (
    echo Maven found! Building and running the application...
    echo.
    mvn clean install
    if %errorlevel% equ 0 (
        echo.
        echo Starting the application...
        mvn spring-boot:run
    ) else (
        echo Build failed! Please check the error messages above.
    )
) else (
    echo Maven not found in PATH.
    echo.
    echo To run this application, you need to:
    echo 1. Install Maven from https://maven.apache.org/download.cgi
    echo 2. Add Maven to your PATH environment variable
    echo 3. Run this batch file again
    echo.
    echo Alternative: Use an IDE like IntelliJ IDEA or Eclipse
    echo - Import as Maven project
    echo - Run CsvUploadValidatorApplication.java
    echo.
    pause
) 