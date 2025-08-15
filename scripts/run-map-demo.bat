@echo off
echo ===================================
echo RDF Map Deserialization Demo
echo ===================================
echo.

REM Check if compiled
if not exist "target\classes" (
    echo Compiling project...
    call mvn compile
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

echo Running Map Deserialization Demo...
echo.

REM 运行演示程序
java -cp "target/classes;target/dependency/*" org.eclipse.lyo.example.demo.MapDeserializationDemo

echo.
echo Demo completed!
pause