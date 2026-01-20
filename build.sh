#!/bin/bash
./gradlew clean shadowJar

# Check JAR size (keep under 50MB for Lambda)
JAR_SIZE=$(stat -f%z build/libs/*-all.jar 2>/dev/null || stat -c%s build/libs/*-all.jar)
echo "JAR size: $((JAR_SIZE/1024/1024))MB"

# If too large, consider using Lambda Layers
if [ $JAR_SIZE -gt 50000000 ]; then
    echo "Warning: JAR > 50MB, consider using layers"
fi