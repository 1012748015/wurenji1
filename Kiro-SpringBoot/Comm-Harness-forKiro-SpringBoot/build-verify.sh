#!/bin/bash

echo "=== 无人机管理系统构建验证脚本 ==="
echo "开始时间: $(date)"
echo ""

# 检查Maven版本
echo "1. 检查Maven版本..."
mvn --version
if [ $? -ne 0 ]; then
    echo "错误: Maven未安装或配置不正确"
    exit 1
fi
echo ""

# 检查Java版本
echo "2. 检查Java版本..."
java -version
if [ $? -ne 0 ]; then
    echo "错误: Java未安装或配置不正确"
    exit 1
fi
echo ""

# 清理项目
echo "3. 清理项目..."
mvn clean
if [ $? -ne 0 ]; then
    echo "警告: 清理过程出现警告"
fi
echo ""

# 编译项目
echo "4. 编译项目..."
mvn compile -DskipTests
if [ $? -ne 0 ]; then
    echo "错误: 编译失败"
    exit 1
fi
echo "编译成功!"
echo ""

# 打包项目
echo "5. 打包项目..."
mvn package -DskipTests
if [ $? -ne 0 ]; then
    echo "错误: 打包失败"
    exit 1
fi
echo "打包成功!"
echo ""

# 检查生成的文件
echo "6. 检查生成的文件..."
if [ -f "drone-management-system/target/drone-management-system-1.0.0-SNAPSHOT.jar" ]; then
    echo "✓ JAR文件已生成"
    ls -lh drone-management-system/target/drone-management-system-1.0.0-SNAPSHOT.jar
else
    echo "✗ JAR文件未找到"
fi
echo ""

# 检查依赖
echo "7. 检查依赖..."
mvn dependency:tree -DoutputFile=dependency-tree.txt
if [ $? -eq 0 ]; then
    echo "✓ 依赖树已生成到 dependency-tree.txt"
    echo "主要依赖:"
    grep -E "(spring-boot|shiro|mybatis|druid|thymeleaf)" dependency-tree.txt | head -20
else
    echo "✗ 依赖检查失败"
fi
echo ""

echo "=== 构建验证完成 ==="
echo "完成时间: $(date)"
echo ""
echo "项目结构摘要:"
echo "- Java源文件: $(find . -name "*.java" | wc -l) 个"
echo "- 配置文件: $(find . -name "*.yml" -o -name "*.xml" | wc -l) 个"
echo "- 模板文件: $(find . -name "*.html" | wc -l) 个"
echo "- 静态资源: $(find . -name "*.css" -o -name "*.js" | wc -l) 个"
echo "- SQL文件: $(find . -name "*.sql" | wc -l) 个"
echo ""
echo "下一步:"
echo "1. 运行项目: mvn spring-boot:run"
echo "2. 访问应用: http://localhost:8080/drone"
echo "3. 默认用户: admin / admin123"
echo ""
echo "数据库配置:"
echo "- 默认使用SQLite: drone.db"
echo "- 切换MySQL: mvn spring-boot:run -Pmysql"
echo ""
echo "验证完成!"