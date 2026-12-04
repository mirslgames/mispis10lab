@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist build mkdir build
dir /b "Laboratory10\UniversitySystemJ\*.java" > build\names.txt
(for /f "usebackq delims=" %%F in ("build\names.txt") do @echo Laboratory10/UniversitySystemJ/%%F) > build\sources.txt
javac -encoding UTF-8 -d build @build/sources.txt
if errorlevel 1 exit /b 1
java -Dfile.encoding=UTF-8 -cp build Main
