# MHI Pharmacy Build Script for Java 21
# This script sets up the environment and builds the project

# Set environment variables
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:PATH += ";C:\tools\apache-maven-3.9.6\bin"

Write-Host "Java Version:" -ForegroundColor Green
java -version
Write-Host ""

Write-Host "Maven Version:" -ForegroundColor Green  
mvn --version
Write-Host ""

Write-Host "Building project..." -ForegroundColor Yellow
mvn clean compile

Write-Host ""
Write-Host "Build completed!" -ForegroundColor Green
Write-Host "To run the application, use: mvn javafx:run" -ForegroundColor Cyan