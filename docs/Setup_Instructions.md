# Setup Instructions

## Environment Used
- OS: Windows
- JDK version: `17.0.18`
- IDE: IntelliJ IDEA / JetBrains
- Shell used: PowerShell

## JDK Setup Steps
1. Install JDK 17 (or compatible JDK version).
2. Verify installation:
   ```powershell
   javac -version
   java -version
   ```
3. Ensure Java is available in `PATH`.

## Hello World Verification
Create a file `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

Compile and run:

```powershell
javac HelloWorld.java
java HelloWorld
```

Expected output:
```
Hello World
```

## LearnTrack Compile and Run
From project root:

```powershell
Set-Location "D:\JavaUpskilling\Projects\Assignment1\javaA1"
if (Test-Path "out") { Remove-Item -Recurse -Force "out" }
New-Item -ItemType Directory -Path "out" | Out-Null
$files = Get-ChildItem -Recurse -Path "src\main\java" -Filter "*.java" | ForEach-Object { $_.FullName }
javac -d "out" $files
java -cp "out" com.airtribe.learntrack.LtsApplication
```

## Note on Screenshot Requirement
If your rubric requires screenshots, add them under `docs/images/` and reference them here.

