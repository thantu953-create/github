@echo off
REM Compile and run StudentManager, keep window open on finish
cd /d "%~dp0"
javac Student.java StudentManager.java
if errorlevel 1 (
  echo Compilation failed.
  pause
  exit /b 1
)
java StudentManager
pause
