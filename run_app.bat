@echo off
echo Compiling Bus Booking System...
javac BusReservationSystem/swing_full/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo Starting Application...
java BusReservationSystem.swing_full.BusBookingSwingApp
pause
