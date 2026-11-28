@echo off
REM Compile and run the integrated CityPulse project
cd /d "%~dp0src"
javac CityPulse.java
java CityPulse
pause
