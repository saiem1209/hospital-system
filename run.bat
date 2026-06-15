@echo off
title Hospital Management System - Safe Builder & Runner
cls

echo ===================================================
echo [1/2] Cleaning ONLY compiled .class files...
echo ===================================================
:: এই কমান্ডটি শুধু ব্যাকগ্রাউন্ডের বাইটকোড (.class) সাফ করবে, কোনো .java ফাইলে হাত দেবে না
del /s /q *.class 2>nul

echo.
echo ===================================================
echo [2/2] Compiling Fresh Java Source Files...
echo ===================================================
javac -cp .;mysql-connector-j-9.7.0.jar -d . src\frames\*.java src\entity\*.java src\interfaces\*.java src\repository\*.java Start.java

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed! Please check your code or file names.
    pause
    exit /b %errorlevel%
)

echo.
echo ===================================================
echo Launching Hospital Management System (CareSync)...
echo ===================================================
java -cp .;mysql-connector-j-9.7.0.jar Start

echo.
echo Application closed.
pause