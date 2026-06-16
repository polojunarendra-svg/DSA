@echo off
:: Change this path to your actual project folder
set PROJECT_PATH=C:\Users\poloj\Desktop\Ml_projects\hous_price_prediction

:: Go to backend
cd "%PROJECT_PATH%\backend"

:: Run backend using python
start cmd /k "python app.py"

:: Open frontend index.html in default browser
start "" "%PROJECT_PATH%\frontend\index.html"

pause

