@echo off
REM ============================================================
REM Batch file to compile and run TestNG tests
REM Configured to suppress INFO logs (only WARN/ERROR will show)
REM ============================================================

set projectLocation=C:\Users\aksha\Projects\SeleniumGitJenkinsProject
REM Store the project path in a variable

cd %projectLocation%
REM Move into the project folder

set classpath=%projectLocation%\bin;%projectLocation%\lib\*;
REM Define classpath: compiled classes + all JARs in lib

REM Run TestNG with suite file
REM Added JVM argument to set SLF4J SimpleLogger level to WARN
java -Dorg.slf4j.simpleLogger.defaultLogLevel=warn -cp "%classpath%" org.testng.TestNG testng.xml

pause
REM Keep the window open until a key is pressed
