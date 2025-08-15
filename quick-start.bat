@echo off
echo ===================================
echo RDF Project Quick Start Menu
echo ===================================
echo.
echo Please select a demo to run:
echo.
echo 1. Simple Serializer Demo
echo 2. Generic RDF Demo (Recommended)
echo 3. Multi-Type File Reader Demo
echo 4. RDF File Reader Demo
echo 5. Map Deserialization Demo (NEW)
echo 6. Compile Project Only
echo 7. Exit
echo.
set /p choice="Enter your choice (1-7): "

if "%choice%"=="1" (
    echo Running Simple Serializer Demo...
    call scripts\run-simple-serializer.bat
) else if "%choice%"=="2" (
    echo Running Generic RDF Demo...
    call scripts\run-generic-demo.bat
) else if "%choice%"=="3" (
    echo Running Multi-Type File Reader Demo...
    call scripts\run-multi-type-demo.bat
) else if "%choice%"=="4" (
    echo Running RDF File Reader Demo...
    call scripts\run-reader-demo.bat
) else if "%choice%"=="5" (
    echo Running Map Deserialization Demo...
    call scripts\run-map-demo.bat
) else if "%choice%"=="6" (
    echo Compiling project...
    mvn clean compile dependency:copy-dependencies
    pause
) else if "%choice%"=="7" (
    echo Goodbye!
    exit /b 0
) else (
    echo Invalid choice. Please try again.
    pause
    goto :eof
)