# PowerShell script to compile and run StudentManager; double-clicking may require execution policy
Set-Location -Path $PSScriptRoot
javac Student.java StudentManager.java
if ($LASTEXITCODE -ne 0) {
    Write-Host "Compilation failed."
    Read-Host -Prompt "Press Enter to exit"
    exit $LASTEXITCODE
}
java StudentManager
Read-Host -Prompt "Press Enter to exit"
