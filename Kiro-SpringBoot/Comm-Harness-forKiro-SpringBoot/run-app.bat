@echo off
echo 启动无人机管理系统...
echo.

REM 检查Java是否安装
java -version >nul 2>&1
if errorlevel 1 (
    echo 错误: Java未安装或未配置到PATH中
    pause
    exit /b 1
)

REM 进入项目目录
cd /d "%~dp0drone-management-system"

REM 检查是否已编译
if not exist "target\classes\com\example\drone\DroneManagementApplication.class" (
    echo 错误: 项目未编译，请先运行: mvn compile
    pause
    exit /b 1
)

echo 正在启动应用...
echo 应用地址: http://localhost:8080/drone
echo 默认用户: admin
echo 默认密码: admin123
echo.

REM 运行应用
java -cp "target\classes;%classpath%" com.example.drone.DroneManagementApplication

pause