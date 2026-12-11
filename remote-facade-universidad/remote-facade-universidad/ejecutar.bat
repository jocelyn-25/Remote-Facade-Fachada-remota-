@echo off
chcp 65001 >nul
if exist out rmdir /s /q out
dir /s /b src\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt || exit /b 1
del fuentes.txt
java -Dstdout.encoding=UTF-8 -cp out universidad.PruebasFachada || exit /b 1
java -Dstdout.encoding=UTF-8 -cp out universidad.Main
