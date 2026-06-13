# 无人机管理系统启动脚本

Write-Host "======================================" -ForegroundColor Cyan
Write-Host "  无人机信息管理系统 - 启动脚本" -ForegroundColor Cyan
Write-Host "======================================" -ForegroundColor Cyan
Write-Host ""

# 检查Java环境
Write-Host "检查Java环境..." -ForegroundColor Yellow
$javaVersion = java -version 2>&1 | Select-String "version"
if ($javaVersion) {
    Write-Host "✓ Java环境已安装" -ForegroundColor Green
} else {
    Write-Host "✗ 未检测到Java环境，请先安装JDK 8+" -ForegroundColor Red
    exit 1
}

# 检查Node.js环境
Write-Host "检查Node.js环境..." -ForegroundColor Yellow
$nodeVersion = node --version 2>&1
if ($nodeVersion) {
    Write-Host "✓ Node.js环境已安装: $nodeVersion" -ForegroundColor Green
} else {
    Write-Host "✗ 未检测到Node.js环境，请先安装Node.js 14+" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "======================================" -ForegroundColor Cyan
Write-Host "  步骤 1: 启动后端服务" -ForegroundColor Cyan
Write-Host "======================================" -ForegroundColor Cyan
Write-Host ""

Set-Location baseplatform

Write-Host "正在编译后端项目..." -ForegroundColor Yellow
mvn clean package -DskipTests

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ 后端编译成功" -ForegroundColor Green
} else {
    Write-Host "✗ 后端编译失败" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "正在启动后端服务..." -ForegroundColor Yellow
Start-Process -FilePath "java" -ArgumentList "-jar", "target\basePlatform-0.0.1-SNAPSHOT.jar" -WindowStyle Normal

Write-Host "等待后端服务启动..." -ForegroundColor Yellow
Start-Sleep -Seconds 10

Set-Location ..

Write-Host ""
Write-Host "======================================" -ForegroundColor Cyan
Write-Host "  步骤 2: 启动前端服务" -ForegroundColor Cyan
Write-Host "======================================" -ForegroundColor Cyan
Write-Host ""

Set-Location frontend

if (-Not (Test-Path "node_modules")) {
    Write-Host "正在安装前端依赖..." -ForegroundColor Yellow
    npm install
}

Write-Host "正在启动前端开发服务器..." -ForegroundColor Yellow
Start-Process -FilePath "npm" -ArgumentList "run", "dev" -WindowStyle Normal

Set-Location ..

Write-Host ""
Write-Host "======================================" -ForegroundColor Green
Write-Host "  系统启动完成！" -ForegroundColor Green
Write-Host "======================================" -ForegroundColor Green
Write-Host ""
Write-Host "前端地址: http://localhost:3000" -ForegroundColor Cyan
Write-Host "后端地址: http://localhost:8080" -ForegroundColor Cyan
Write-Host ""
Write-Host "按任意键退出..." -ForegroundColor Yellow
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
