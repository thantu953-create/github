@echo off
REM Compile, package into jar, and run; keeps window open afterwards
cd /d "%~dp0"
javac Student.java StudentManager.java
if errorlevel 1 (
  echo Compilation failed.
  pause
  exit /b 1
)
if exist StudentManager.jar del /f StudentManager.jar
jar cfe StudentManager.jar StudentManager StudentManager.class Student.class
if errorlevel 1 (
  echo JAR creation failed.
  pause
  exit /b 1
)
java -jar StudentManager.jar
pause
