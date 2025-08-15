#!/bin/bash
if [ -f app.pid ]; then
    PID=$(cat app.pid)
    echo "Deteniendo aplicación con PID $PID..."
    kill -15 $PID
    rm -f app.pid
    echo "Aplicación detenida"
else
    echo "No se encontró archivo app.pid. ¿La aplicación está corriendo?"
fi

chmod +x bin/start.sh bin/stop.sh