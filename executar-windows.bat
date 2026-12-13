@echo off
chcp 65001 >nul
echo ================================================
echo   CADERNETA DIGITAL DO COORDENADOR DE TURNO
echo ================================================
where mvn >nul 2>nul
if errorlevel 1 (
  echo ERRO: Maven nao foi encontrado. Instale Maven 3.8+ e JDK 17+.
  pause
  exit /b 1
)
echo A preparar e iniciar a aplicacao...
mvn clean compile exec:java -Dexec.mainClass="com.grupo.caderneta.Main"
pause
