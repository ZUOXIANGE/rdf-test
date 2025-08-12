@echo off
echo ===================================
echo Generic RDF Serialization Demo
echo ===================================
echo.

echo Compiling project...
call mvn clean compile dependency:copy-dependencies -q
if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Running generic demo...
echo.
java -cp "target/classes;target/dependency/*" org.eclipse.lyo.example.demo.GenericRdfDemo

echo.
echo Demo completed!
echo Generated files:
if exist "generic-demo-serviceprovider.rdf" echo   - generic-demo-serviceprovider.rdf
if exist "generic-demo-requirement.rdf" echo   - generic-demo-requirement.rdf  
if exist "generic-demo-testcase.rdf" echo   - generic-demo-testcase.rdf

echo.
pause