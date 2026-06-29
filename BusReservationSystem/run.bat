@echo off
if not exist "bin" mkdir bin
echo Compiling...
dir /s /b src\*.java > sources.txt
javac -d bin -cp "resources" @sources.txt
if %errorlevel% neq 0 (
    echo Compilation Failed!
    pause
    exit /b
)
echo Running...
java -cp "bin;resources" com.srm.busconnect.Launch
pause
