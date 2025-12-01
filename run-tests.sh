#!/bin/bash

# Setup script for running Selenium TestNG tests
# This script sets up Java 17 and runs Maven tests

# Navigate to project root
cd "$(dirname "$0")"

# Set Java 17
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"

# Check if Maven is available
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed or not in PATH"
    echo "Please install Maven: brew install maven"
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | sed '/^1\./s///' | cut -d'.' -f1)
if [ "$JAVA_VERSION" != "17" ]; then
    echo "Warning: Java version is $JAVA_VERSION, but Java 17 is recommended"
    echo "Setting Java 17..."
    export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
    export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
fi

# Run Maven command with all arguments passed to this script
echo "Running Maven from: $(pwd)"
echo "Java version: $(java -version 2>&1 | head -n 1)"
echo "Maven version: $(mvn -version | head -n 1)"
echo ""

# If no arguments provided, run all tests
if [ $# -eq 0 ]; then
    echo "Running all tests..."
    mvn clean test
else
    echo "Running: mvn $@"
    mvn "$@"
fi

