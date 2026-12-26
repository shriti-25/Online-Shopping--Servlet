@echo off
REM OnlineShopping folder ke andar chalaiye
set path=C:\Oracle\Middleware\jdk160_29\bin;%path%
if not exist WEB-INF\classes mkdir WEB-INF\classes
javac -d WEB-INF\classes -cp "C:\Oracle\Middleware\wlserver_12.1\server\lib\weblogic.jar;WEB-INF\lib\ojdbc14.jar" *.java
if %errorlevel% neq 0 (
  echo.
  echo COMPILE ERROR - upar ka error dekhiye
) else (
  echo.
  echo Compile successful. Ab app redeploy kijiye.
)
pause
