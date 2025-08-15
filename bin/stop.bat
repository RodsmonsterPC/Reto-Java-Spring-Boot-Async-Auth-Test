@echo off
setlocal

set PID_FILE=%~dp0app.pid

if exist "%PID_FILE%" (
    set /p PID=<%PID_FILE%
    echo Deteniendo aplicacion con PID %PID%...
    taskkill /PID %PID% /F
    del "%PID_FILE%"
    echo Aplicacion detenida
) else (
    echo No se encontró archivo app.pid. ¿La aplicacion está corriendo?
)
pause