# Builds and runs the TUS Court Booking demo. Requires JDK 27 on PATH.
# Primitive patterns (JEP 530 / 532) are a preview feature, so --enable-preview is needed twice.
Set-Location $PSScriptRoot

javac -version
if (Test-Path out) { Remove-Item out -Recurse -Force }

javac --enable-preview --release 27 -d out src\club\*.java
if ($LASTEXITCODE -ne 0) {
    Write-Host "Compile failed. Check that 'javac -version' above reports 27."
    exit 1
}

java --enable-preview -cp out club.Main
