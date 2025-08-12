@echo off
echo ========================================
echo Running with Maven exec plugin
echo ========================================

echo Compiling and running...
mvn clean compile exec:java

echo.
echo ========================================
echo Program completed
echo ========================================
pause