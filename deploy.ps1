# ================================
# Jakarta EE App Deployment Script
# ================================

# Configuration
$projectPath   = "C:\Users\aubre\IdeaProjects\Jakarta-Projects\StudentMarkApp"
$glassfishHome = "C:\glassfish\glassfish8\glassfish"
$domainName    = "domain1"
$appName       = "StudentMarkApp"
$warFile       = "$projectPath\target\StudentMarkApp.war"

# Ensure asadmin path
$asadmin = Join-Path $glassfishHome "bin\asadmin.bat"

# Function to run asadmin commands
function Invoke-AsAdmin {
    param([string[]]$commandArgs)
    $cmd = "$asadmin " + ($commandArgs -join " ")
    Write-Host "Executing: $cmd"
    cmd /c $cmd
    if ($LASTEXITCODE -ne 0) {
        Write-Error "Command failed: $cmd"
        exit $LASTEXITCODE
    }
}

# Step 0: Build WAR with Maven
Write-Host "Building project with Maven..."
Set-Location $projectPath
& mvn clean package
if ($LASTEXITCODE -ne 0) {
    Write-Error "Maven build failed. Aborting deployment."
    exit $LASTEXITCODE
}

# Step 1: Check WAR file
if (-Not (Test-Path $warFile)) {
    Write-Error "WAR file not found at $warFile"
    exit 1
}

# Step 2: Ensure domain is running
Write-Host "Checking GlassFish domain status..."
$domainStatus = cmd /c "$asadmin list-domains" | Select-String $domainName
if ($domainStatus -match "running") {
    Write-Host "Domain $domainName is already running."
} else {
    Write-Host "Starting GlassFish domain..."
    Invoke-AsAdmin @("start-domain", $domainName)
}

# Step 3: Undeploy if already deployed
Write-Host "Checking if $appName is currently deployed..."
$appList = cmd /c "$asadmin list-applications"
if ($appList -match $appName) {
    Write-Host "$appName is deployed. Undeploying..."
    Invoke-AsAdmin @("undeploy", $appName)
}

# Step 4: Deploy new WAR (force redeploy if needed)
Write-Host "Deploying new application..."
Invoke-AsAdmin @("deploy", "--force", "--name", $appName, $warFile)

# Step 5: Verify deployment
Write-Host "Listing deployed applications..."
Invoke-AsAdmin @("list-applications")

Write-Host "$(Get-Date -Format 'yyyy-MM-dd HH:mm:ss') - Deployment completed successfully!"
Write-Host "GlassFish Admin Dashboard: http://localhost:4848/"
Write-Host "Web Application: http://localhost:8080/$appName/"
