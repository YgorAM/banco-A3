@echo off
cd /d "%~dp0"

echo Compilando os arquivos...
javac -cp lib/mysql-connector-j-8.4.0.jar -d bin src\*.java

echo Iniciando o programa...
java -cp "bin;lib/mysql-connector-j-8.4.0.jar" Main

pause
