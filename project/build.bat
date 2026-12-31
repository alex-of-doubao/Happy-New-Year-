@echo off
cd /d "%~dp0"
set "JAVA_HOME=D:\mc\OPENJDK(JAVA)\JDK17\jdk-17.0.20.1"
if not exist "%JAVA_HOME%\bin\java.exe" (
  echo [WARN] JAVA_HOME not found, falling back to system java
  set "JAVA_HOME="
)
echo ==== Happy New Year! / Forge 1.20.1 / offline build ====
call gradlew.bat --offline clean build
if errorlevel 1 goto fail
echo.
echo Done. Jar files in ..\dist :
dir /b "..\dist\*.jar"
goto end
:fail
echo.
echo BUILD FAILED. See the log above.
goto end
:end
pause
