@echo off
echo ========================================
echo Running SimpleServiceProviderSerializer
echo ========================================

REM Check if target directory exists
if not exist "target\classes" (
    echo Compiling project...
    call mvn clean compile
    if errorlevel 1 (
        echo Compilation failed!
        pause
        exit /b 1
    )
)

REM Check if dependencies exist
if not exist "target\dependency" (
    echo Downloading dependencies...
    call mvn dependency:copy-dependencies
    if errorlevel 1 (
        echo Dependency download failed!
        pause
        exit /b 1
    )
)

echo.
echo Running program...
echo ========================================

REM Run the program
java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.serializer.SimpleServiceProviderSerializer

echo.
echo ========================================
echo Program completed
echo ========================================
pause