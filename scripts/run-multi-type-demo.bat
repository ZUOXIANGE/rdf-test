@echo off
echo Multi-Type RDF File Reading Demo
echo ================================

echo Compiling project...
call mvn clean compile dependency:copy-dependencies
if %ERRORLEVEL% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo.
echo Testing ServiceProvider auto-detection...
java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.demo.RdfFileReaderDemo examples\sample-serviceprovider.rdf auto

echo.
echo Testing Requirement reading...
java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.demo.RdfFileReaderDemo examples\sample-requirement.rdf requirement

echo.
echo Testing TestCase reading...
java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.demo.RdfFileReaderDemo examples\sample-testcase.rdf testcase

echo.
echo Testing Requirement auto-detection...
java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.demo.RdfFileReaderDemo examples\sample-requirement.rdf auto

echo.
echo All demos completed successfully!
pause