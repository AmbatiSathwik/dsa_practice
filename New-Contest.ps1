$ErrorActionPreference = "Stop"

function Read-PlatformChoice {
    while ($true) {
        Write-Host "Choose contest space:"
        Write-Host "a) codeforces"
        Write-Host "b) atcoder"
        Write-Host "c) codechef"

        $choice = (Read-Host "Enter choice (a/b/c)").Trim().ToLower()
        switch ($choice) {
            "a" { return "codeforces" }
            "b" { return "atcoder" }
            "c" { return "codechef" }
            default { Write-Host "Please enter only a, b, or c." -ForegroundColor Yellow }
        }
    }
}

function Read-PositiveInt([string]$prompt) {
    while ($true) {
        $value = (Read-Host $prompt).Trim()
        $parsed = 0
        if ([int]::TryParse($value, [ref]$parsed) -and $parsed -gt 0) {
            return $parsed
        }
        Write-Host "Enter a positive integer." -ForegroundColor Yellow
    }
}

function Read-TestcaseChoice {
    while ($true) {
        $choice = (Read-Host "Include testcases? (y/n)").Trim().ToLower()
        switch ($choice) {
            "y" { return $true }
            "n" { return $false }
            default { Write-Host "Please enter only y or n." -ForegroundColor Yellow }
        }
    }
}

function Get-ProblemName([int]$index) {
    if ($index -lt 26) {
        return [char]([int][char]'A' + $index)
    }

    $name = ""
    $current = $index
    do {
        $name = [char]([int][char]'A' + ($current % 26)) + $name
        $current = [math]::Floor($current / 26) - 1
    } while ($current -ge 0)

    return $name
}

function Convert-ToJavaIdentifier([string]$value) {
    $sanitized = $value.Trim() -replace '[^A-Za-z0-9_]', '_'
    $sanitized = $sanitized -replace '_+', '_'
    $sanitized = $sanitized.Trim('_')

    if ([string]::IsNullOrWhiteSpace($sanitized)) {
        $sanitized = "contest"
    }

    return $sanitized
}

$rootDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$multiCaseTemplatePath = Join-Path $rootDir "Template.java"
$singleCaseTemplatePath = Join-Path $rootDir "TemplateSingle.java"

if (-not (Test-Path -LiteralPath $multiCaseTemplatePath)) {
    throw "Template.java not found at $multiCaseTemplatePath"
}

if (-not (Test-Path -LiteralPath $singleCaseTemplatePath)) {
    throw "TemplateSingle.java not found at $singleCaseTemplatePath"
}

$platform = Read-PlatformChoice
$contestName = (Read-Host "Enter contest name").Trim()
while ([string]::IsNullOrWhiteSpace($contestName)) {
    Write-Host "Contest name cannot be empty." -ForegroundColor Yellow
    $contestName = (Read-Host "Enter contest name").Trim()
}

$includeTestcases = Read-TestcaseChoice
$questionCount = Read-PositiveInt "Enter number of questions"

$platformDir = Join-Path $rootDir $platform
$contestDir = Join-Path $platformDir $contestName
$contestToken = Convert-ToJavaIdentifier $contestName

if (-not (Test-Path -LiteralPath $platformDir)) {
    New-Item -ItemType Directory -Path $platformDir | Out-Null
}

if (-not (Test-Path -LiteralPath $contestDir)) {
    New-Item -ItemType Directory -Path $contestDir | Out-Null
}

$selectedTemplatePath = if ($includeTestcases) { $multiCaseTemplatePath } else { $singleCaseTemplatePath }
$templateContent = Get-Content -LiteralPath $selectedTemplatePath -Raw
$utf8NoBom = New-Object System.Text.UTF8Encoding($false)

for ($i = 0; $i -lt $questionCount; $i++) {
    $problemName = Get-ProblemName $i
    $className = "{0}_{1}_{2}" -f $platform, $contestToken, $problemName
    $fileName = "$className.java"
    $filePath = Join-Path $contestDir $fileName
    $fileContent = $templateContent -replace '\bpublic class (Template|TemplateSingle)\b', "public class $className"
    [System.IO.File]::WriteAllText($filePath, $fileContent, $utf8NoBom)
}

Write-Host ""
Write-Host "Contest created at: $contestDir" -ForegroundColor Green
Write-Host "Generated files:" -ForegroundColor Green
for ($i = 0; $i -lt $questionCount; $i++) {
    $problemName = Get-ProblemName $i
    Write-Host ("- {0}_{1}_{2}.java" -f $platform, $contestToken, $problemName)
}
