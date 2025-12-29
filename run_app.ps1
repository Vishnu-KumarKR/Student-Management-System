$baseUrl = "https://repo1.maven.org/maven2/org/mongodb"
$version = "4.11.1"

$jars = @(
    "mongodb-driver-sync/$version/mongodb-driver-sync-$version.jar",
    "mongodb-driver-core/$version/mongodb-driver-core-$version.jar",
    "bson/$version/bson-$version.jar"
)

$libDir = ".\lib"
if (!(Test-Path -Path $libDir)) {
    New-Item -ItemType Directory -Force -Path $libDir
}

foreach ($jar in $jars) {
    $filename = $jar.Split("/")[-1]
    $output = Join-Path $libDir $filename
    $url = "$baseUrl/$jar"
    
    if (!(Test-Path $output)) {
        Write-Host "Downloading $filename..."
        Invoke-WebRequest -Uri $url -OutFile $output
    }
    else {
        Write-Host "$filename already exists."
    }
}

Write-Host "Compiling..."
javac -cp ".;lib/*" src/*.java

if ($?) {
    Write-Host "Running Student Management System..."
    java -cp "src;lib/*" Main
}
else {
    Write-Host "Compilation Failed!"
}
