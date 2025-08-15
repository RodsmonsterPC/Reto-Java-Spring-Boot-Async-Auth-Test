@echo off
setlocal

REM Nombre del JAR
set JAR_NAME=facturacion-0.0.1-SNAPSHOT.jar

REM Rutas absolutas basadas en la ubicación del script
set SCRIPT_DIR=%~dp0
set TARGET_DIR=%SCRIPT_DIR%..\target
set LOG_DIR=%SCRIPT_DIR%..\logs
set LOG_FILE=%LOG_DIR%\app.log
set PID_FILE=%SCRIPT_DIR%\app.pid

REM Crear carpeta logs si no existe
if not exist "%LOG_DIR%" mkdir "%LOG_DIR%"

REM Ejecutar la app en segundo plano con salida a log
echo Iniciando aplicación...
start "SpringBootApp" cmd /c "java -jar "%TARGET_DIR%\%JAR_NAME%" > "%LOG_FILE%" 2>&1"
REM Guardamos PID del último proceso lanzado
for /f "tokens=2" %%i in ('tasklist ^| find "java.exe"') do echo %%i > "%PID_FILE%"

echo Aplicación iniciada
pause