#!/bin/bash

echo "========================================"
echo "运行 SimpleServiceProviderSerializer"
echo "========================================"

# 检查是否存在target目录
if [ ! -d "target/classes" ]; then
    echo "正在编译项目..."
    mvn clean compile
    if [ $? -ne 0 ]; then
        echo "编译失败！"
        exit 1
    fi
fi

# 检查是否存在依赖
if [ ! -d "target/dependency" ]; then
    echo "正在下载依赖..."
    mvn dependency:copy-dependencies
    if [ $? -ne 0 ]; then
        echo "下载依赖失败！"
        exit 1
    fi
fi

echo ""
echo "正在运行程序..."
echo "========================================"

# 运行程序
java -cp "target/classes:target/dependency/*" org.eclipse.lyo.example.serializer.SimpleServiceProviderSerializer

echo ""
echo "========================================"
echo "程序运行完成"
echo "========================================"