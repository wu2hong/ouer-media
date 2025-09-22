#!/bin/sh

PID_FILE=/ouer/data/run/media-task.pid
LOG_FILE=/ouer/logs/media-task/start.log

#nohup java -server -Xmx${jvm.Xmx} -Xms${jvm.Xms} -XX:+UseG1GC -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/ouer/logs/dump/dump.hprof -verbose:gc -Xloggc:/ouer/logs/gc/gc.log -XX:+PrintGCDetails -XX:+PrintGCDateStamps -Duser.timezone=Asia/Shanghai -cp "../lib/*" -jar ../media-task.jar --spring.profiles.active=${profiles.active} > ${LOG_FILE} &
nohup java -server -Xmx${jvm.Xmx} -Xms${jvm.Xms} -XX:+UseG1GC -Duser.timezone=Asia/Shanghai -cp "../lib/*" -jar ../media-task.jar --spring.profiles.active=${profiles.active} > ${LOG_FILE} &
sleep 3s
echo 'media-task service start!'
ps -ef | grep media-task | grep -v grep | awk '{print $2}' > ${PID_FILE}
