@echo off

set SCRIPT_DIR=%~dp0

if not exist "%SCRIPT_DIR%yan.jar" (
  echo Error: yan.jar was not found in this directory.
  echo Please download the latest release from GitHub.
  exit /b 1
)

java -version >nul 2>nul
if %errorlevel% neq 0 (
  echo Error: Java is not installed or not available in PATH.
  exit /b 1
)

java -jar "%SCRIPT_DIR%yan.jar" %*

exit /b %errorlevel%