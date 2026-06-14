# 无人机管理系统构建验证脚本 - PowerShell版本

Write-Host "=== 无人机管理系统构建验证脚本 ===" -ForegroundColor Cyan
Write-Host "开始时间: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
Write-Host ""

# 检查Maven版本
Write-Host "1. 检查Maven版本..." -ForegroundColor Yellow
try {
    $mvnVersion = mvn --version 2>&1
    Write-Host $mvnVersion -ForegroundColor Green
} catch {
    Write-Host "错误: Maven未安装或配置不正确" -ForegroundColor Red
    exit 1
}
Write-Host ""

# 检查Java版本
Write-Host "2. 检查Java版本..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1
    Write-Host $javaVersion -ForegroundColor Green
} catch {
    Write-Host "错误: Java未安装或配置不正确" -ForegroundColor Red
    exit 1
}
Write-Host ""

# 清理项目
Write-Host "3. 清理项目..." -ForegroundColor Yellow
try {
    mvn clean
    Write-Host "清理成功!" -ForegroundColor Green
} catch {
    Write-Host "警告: 清理过程出现警告" -ForegroundColor Yellow
}
Write-Host ""

# 编译项目
Write-Host "4. 编译项目..." -ForegroundColor Yellow
try {
    mvn compile -DskipTests
    Write-Host "编译成功!" -ForegroundColor Green
} catch {
    Write-Host "错误: 编译失败" -ForegroundColor Red
    exit 1
}
Write-Host ""

# 打包项目
Write-Host "5. 打包项目..." -ForegroundColor Yellow
try {
    mvn package -DskipTests
    Write-Host "打包成功!" -ForegroundColor Green
} catch {
    Write-Host "错误: 打包失败" -ForegroundColor Red
    exit 1
}
Write-Host ""

# 检查生成的文件
Write-Host "6. 检查生成的文件..." -ForegroundColor Yellow
$jarPath = "drone-management-system\target\drone-management-system-1.0.0-SNAPSHOT.jar"
if (Test-Path $jarPath) {
    Write-Host "✓ JAR文件已生成" -ForegroundColor Green
    $jarFile = Get-Item $jarPath
    Write-Host "文件大小: $([math]::Round($jarFile.Length/1MB, 2)) MB" -ForegroundColor Gray
} else {
    Write-Host "✗ JAR文件未找到" -ForegroundColor Red
}
Write-Host ""

# 检查依赖
Write-Host "7. 检查依赖..." -ForegroundColor Yellow
try {
    mvn dependency:tree -DoutputFile=dependency-tree.txt
    Write-Host "✓ 依赖树已生成到 dependency-tree.txt" -ForegroundColor Green
    
    if (Test-Path "dependency-tree.txt") {
        Write-Host "主要依赖:" -ForegroundColor Gray
        Get-Content "dependency-tree.txt" | Select-String -Pattern "(spring-boot|shiro|mybatis|druid|thymeleaf)" | Select-Object -First 20
    }
} catch {
    Write-Host "✗ 依赖检查失败" -ForegroundColor Red
}
Write-Host ""

Write-Host "=== 构建验证完成 ===" -ForegroundColor Cyan
Write-Host "完成时间: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
Write-Host ""

Write-Host "项目结构摘要:" -ForegroundColor Yellow
$javaFiles = Get-ChildItem -Recurse -Filter "*.java" | Measure-Object | Select-Object -ExpandProperty Count
$configFiles = Get-ChildItem -Recurse -Filter "*.yml", "*.xml" | Measure-Object | Select-Object -ExpandProperty Count
$templateFiles = Get-ChildItem -Recurse -Filter "*.html" | Measure-Object | Select-Object -ExpandProperty Count
$staticFiles = Get-ChildItem -Recurse -Filter "*.css", "*.js" | Measure-Object | Select-Object -ExpandProperty Count
$sqlFiles = Get-ChildItem -Recurse -Filter "*.sql" | Measure-Object | Select-Object -ExpandProperty Count

Write-Host "- Java源文件: $javaFiles 个"
Write-Host "- 配置文件: $configFiles 个"
Write-Host "- 模板文件: $templateFiles 个"
Write-Host "- 静态资源: $staticFiles 个"
Write-Host "- SQL文件: $sqlFiles 个"
Write-Host ""

Write-Host "下一步:" -ForegroundColor Green
Write-Host "1. 运行项目: mvn spring-boot:run"
Write-Host "2. 访问应用: http://localhost:8080/drone"
Write-Host "3. 默认用户: admin / admin123"
Write-Host ""

Write-Host "数据库配置:" -ForegroundColor Gray
Write-Host "- 默认使用SQLite: drone.db"
Write-Host "- 切换MySQL: mvn spring-boot:run -Pmysql"
Write-Host ""

Write-Host "验证完成!" -ForegroundColor Green