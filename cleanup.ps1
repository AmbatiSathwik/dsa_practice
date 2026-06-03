$ErrorActionPreference = "Stop"

$rootDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$classFiles = Get-ChildItem -Path $rootDir -Recurse -Filter *.class -File

if ($classFiles.Count -eq 0) {
    Write-Host "No .class files found under $rootDir" -ForegroundColor Yellow
    exit 0
}

foreach ($classFile in $classFiles) {
    Remove-Item -LiteralPath $classFile.FullName
}

Write-Host "Deleted $($classFiles.Count) .class file(s) under $rootDir" -ForegroundColor Green
