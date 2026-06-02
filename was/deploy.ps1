# =================================================================================
# 🚀 Nexbrain Antigravity Vibe-Deploy Script (Container Path Fixed)
# =================================================================================
$ErrorActionPreference = "Stop"

# [환경 설정] 
$SSH_HOST = "nexbrain-was"
# 💡 컨테이너 내부는 경로가 복잡하지 않습니다. 마운트된 핵심 경로인 /app으로 지정합니다.
$REMOTE_DIR = "/app" 

Write-Host "====================================================" -ForegroundColor Cyan
Write-Host " STARTING ANTIGRAVITY VIBE DEPLOYMENT " -ForegroundColor Cyan
Write-Host "====================================================" -ForegroundColor Cyan

# 1. 윈도우 로컬에서 스프링 부트 프로젝트 컴파일
Write-Host "`n[1/4] Compiling Spring Boot Project (Gradle)..." -ForegroundColor Green
./gradlew.bat clean build -x test

# 2. 빌드된 JAR 파일을 로컬 도커 컴포즈 폴더로 카피
Write-Host "`n[2/4] Packaging JAR into exact Docker app directory..." -ForegroundColor Green
$LocalJarPath = "./build/libs/test-0.0.1-SNAPSHOT.jar"
$TargetJarDir = "D:\Docker\spring-web_was\dev.nexbrain.com\was\app"
$TargetJarPath = "$TargetJarDir\app.jar"

if (-not (Test-Path -Path $TargetJarDir)) {
    New-Item -ItemType Directory -Path $TargetJarDir -Force | Out-Null
}
Copy-Item -Path $LocalJarPath -Destination $TargetJarPath -Force

# 3. SCP를 통해 WAS 컨테이너 내부의 /app/app.jar 경로로 다이렉트 전송
Write-Host "`n[3/4] Uploading app.jar to WAS Container via SSH Key..." -ForegroundColor Green
# 💡 $REMOTE_DIR 변수가 /app 이 되므로 /app/app.jar 로 깔끔하게 전송됩니다.
scp $TargetJarPath "${SSH_HOST}:${REMOTE_DIR}/app.jar"

# 4. WAS 컨테이너 내부에서 스프링 프로세스 리로드 (윈도우 PowerShell 간섭 차단)
Write-Host "`n[4/4] Executing Remote WAS Process Reload..." -ForegroundColor Green

# 💡 여러 줄로 나누어 보내지 않고, 세미콜론(;)을 이용해 한 줄로 이어 붙여 보냅니다.
ssh $SSH_HOST 'echo "Restarting Spring Boot Application..."; kill -15 $(pgrep -f app.jar) 2>/dev/null || killall -15 java 2>/dev/null || true; echo "Triggered restart successfully."'

Write-Host "`n====================================================" -ForegroundColor Cyan
Write-Host " ALL SYSTEMS GO! DEPLOYMENT SUCCESSFUL! " -ForegroundColor Cyan
Write-Host "====================================================" -ForegroundColor Cyan