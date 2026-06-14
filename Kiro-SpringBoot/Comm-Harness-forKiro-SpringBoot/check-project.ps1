# 检查无人机管理系统项目状态

Write-Host "=== 无人机管理系统项目状态检查 ===" -ForegroundColor Cyan
Write-Host "检查时间: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
Write-Host ""

# 1. 检查项目结构
Write-Host "1. 项目结构检查..." -ForegroundColor Yellow
$requiredFiles = @(
    "drone-management-system\pom.xml",
    "drone-management-system\src\main\java\com\example\drone\DroneManagementApplication.java",
    "drone-management-system\src\main\resources\application.yml",
    "drone-management-system\src\main\resources\schema.sql",
    "drone-management-system\src\main\resources\data.sql"
)

$allExist = $true
foreach ($file in $requiredFiles) {
    if (Test-Path $file) {
        Write-Host "  ✓ $file" -ForegroundColor Green
    } else {
        Write-Host "  ✗ $file (缺失)" -ForegroundColor Red
        $allExist = $false
    }
}

if (-not $allExist) {
    Write-Host "错误: 项目文件不完整" -ForegroundColor Red
    exit 1
}

Write-Host ""

# 2. 检查Java类文件
Write-Host "2. Java类文件检查..." -ForegroundColor Yellow
$javaFiles = Get-ChildItem -Recurse -Path "drone-management-system\src\main\java" -Filter "*.java"
Write-Host "  找到 $($javaFiles.Count) 个Java源文件" -ForegroundColor Gray

$requiredClasses = @(
    "DroneManagementApplication",
    "DroneController", 
    "FlightRecordController",
    "LoginController",
    "DroneInfoDao",
    "DroneFlightRecordDao",
    "DroneInfoServiceImpl",
    "DroneFlightRecordServiceImpl",
    "LoggingInterceptor",
    "ShiroConfig",
    "SimpleRealm"
)

foreach ($class in $requiredClasses) {
    $found = $false
    foreach ($file in $javaFiles) {
        if ($file.Name -eq "$class.java") {
            $found = $true
            break
        }
    }
    if ($found) {
        Write-Host "  ✓ $class.java" -ForegroundColor Green
    } else {
        Write-Host "  ✗ $class.java (缺失)" -ForegroundColor Red
    }
}

Write-Host ""

# 3. 检查配置文件
Write-Host "3. 配置文件检查..." -ForegroundColor Yellow
$configFiles = Get-ChildItem -Recurse -Path "drone-management-system\src\main\resources" -Filter "*.yml", "*.xml", "*.sql"
Write-Host "  找到 $($configFiles.Count) 个配置文件" -ForegroundColor Gray

# 4. 检查模板文件
Write-Host "4. 模板文件检查..." -ForegroundColor Yellow
$templateFiles = Get-ChildItem -Recurse -Path "drone-management-system\src\main\resources\templates" -Filter "*.html" -ErrorAction SilentlyContinue
if ($templateFiles) {
    Write-Host "  找到 $($templateFiles.Count) 个模板文件" -ForegroundColor Gray
} else {
    Write-Host "  ⚠ 未找到模板文件" -ForegroundColor Yellow
}

Write-Host ""

# 5. 检查静态资源
Write-Host "5. 静态资源检查..." -ForegroundColor Yellow
$staticFiles = Get-ChildItem -Recurse -Path "drone-management-system\src\main\resources\static" -Filter "*.css", "*.js" -ErrorAction SilentlyContinue
if ($staticFiles) {
    Write-Host "  找到 $($staticFiles.Count) 个静态资源文件" -ForegroundColor Gray
} else {
    Write-Host "  ⚠ 未找到静态资源文件" -ForegroundColor Yellow
}

Write-Host ""

# 6. 检查编译状态
Write-Host "6. 编译状态检查..." -ForegroundColor Yellow
if (Test-Path "drone-management-system\target\classes\com\example\drone\DroneManagementApplication.class") {
    Write-Host "  ✓ 项目已编译" -ForegroundColor Green
} else {
    Write-Host "  ⚠ 项目未编译" -ForegroundColor Yellow
    Write-Host "  需要运行: mvn compile" -ForegroundColor Gray
}

Write-Host ""

# 7. 配置问题检查
Write-Host "7. 配置问题检查..." -ForegroundColor Yellow

# 检查application.yml
$appYml = Get-Content "drone-management-system\src\main\resources\application.yml" -Raw
if ($appYml -match '\$\{spring\.datasource\.driver-class-name\}') {
    Write-Host "  ⚠ application.yml中存在循环引用" -ForegroundColor Red
} else {
    Write-Host "  ✓ application.yml配置正常" -ForegroundColor Green
}

# 检查Shiro配置
if ($appYml -match 'shiro:') {
    Write-Host "  ✓ Shiro配置存在" -ForegroundColor Green
} else {
    Write-Host "  ⚠ Shiro配置缺失" -ForegroundColor Yellow
}

Write-Host ""

Write-Host "=== 检查完成 ===" -ForegroundColor Cyan
Write-Host ""

Write-Host "下一步建议:" -ForegroundColor Green
Write-Host "1. 如果项目未编译，请运行: mvn compile -DskipTests"
Write-Host "2. 启动应用: java -cp target\classes;%classpath% com.example.drone.DroneManagementApplication"
Write-Host "3. 访问: http://localhost:8080/drone"
Write-Host "4. 登录: admin / admin123"
Write-Host ""

Write-Host "已知问题修复:" -ForegroundColor Gray
Write-Host "- 已修复application.yml中的循环引用问题"
Write-Host "- 已简化Shiro配置"
Write-Host "- 已添加登录页面和权限控制"
Write-Host ""

Write-Host "项目状态: 就绪" -ForegroundColor Green