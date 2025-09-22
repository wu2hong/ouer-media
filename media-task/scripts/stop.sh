#!/bin/sh

PID_FILE=/ouer/data/run/media-task.pid

if [ -f ${PID_FILE} ]; then  
	kill -9 `cat ${PID_FILE}` 
	sleep 3s
	echo 'media-task service stop!'
	rm -f ${PID_FILE}
fi
