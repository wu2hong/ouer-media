rem set MAVEN_OPTS=-Dfile.encoding=UTF-8
call mvn -e -U -Dmaven.test.skip=true -DfailIfNoTests=false -Denv=prod -P prod clean package
pause