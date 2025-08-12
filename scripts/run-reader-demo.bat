@echo off
echo ===================================
echo RDF File Reader Demo
echo ===================================

echo Compiling project...
mvn clean compile

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Downloading dependencies...
mvn dependency:copy-dependencies

if %ERRORLEVEL% neq 0 (
    echo Dependency download failed!
    pause
    exit /b 1
)

echo.
echo Running RDF file reader demo...
echo.

java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.demo.RdfFileReaderDemo %*

echo.
echo Demo completed!
pause