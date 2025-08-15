#!/bin/bash
JAR_NAME="facturacion-0.0.1-SNAPSHOT.jar"
LOG_DIR="../logs"
LOG_FILE="$LOG_DIR/app.log"

mkdir -p $LOG_DIR

echo "Iniciando aplicación..."
nohup java -jar ../target/$JAR_NAME > $LOG_FILE 2>&1 &
echo $! > app.pid
echo "Aplicación iniciada con PID $(cat app.pid)"

chmod +x bin/start.sh bin/stop.sh