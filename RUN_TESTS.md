# Complete Setup and Test Execution Guide

## Prerequisites Installation

### 1. Install Homebrew (if not already installed)
```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

### 2. Install Maven
```bash
brew install maven
```

### 3. Install Java 17
```bash
brew install openjdk@17
```

### 4. Set Java 17 as Default (for current session)
```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
```

### 5. Make Java 17 Permanent (add to ~/.zshrc)
```bash
echo 'export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home' >> ~/.zshrc
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
```

## Navigate to Project Directory
**IMPORTANT: Always run Maven commands from the project root directory!**

```bash
cd /Users/dev/Downloads/Slenium_TestNG
```

**Quick Tip:** Use the provided script to automatically set up environment and run tests:
```bash
./run-tests.sh
```

## Verify Installation
```bash
# Check Maven version
mvn -version

# Check Java version (should show 17)
java -version
```

## Run Tests

### Option 1: Run All Tests
```bash
mvn clean test
```

### Option 2: Run Specific Test Class
```bash
# Run NavigationTest only
mvn test -Dtest=NavigationTest

# Run SearchTest only
mvn test -Dtest=SearchTest

# Run InvalidLoginTest only
mvn test -Dtest=InvalidLoginTest
```

### Option 3: Run Tests with Specific Browser
```bash
# Run with Chrome (default)
mvn clean test -Dbrowser=chrome

# Run with Firefox
mvn clean test -Dbrowser=firefox
```

### Option 4: Run Tests Using TestNG XML
```bash
mvn clean test -DsuiteXmlFile=config/testng.xml
```

## View Test Results

After running tests, view the results:
```bash
# Open TestNG HTML report
open target/surefire-reports/index.html

# Or view in terminal
cat target/surefire-reports/testng-results.xml
```

## View Screenshots (on test failures)
```bash
# Screenshots are saved to:
open target/screenshots/
```

## Common Commands

### Clean and Compile (without running tests)
```bash
mvn clean compile
```

### Clean, Compile, and Run Tests
```bash
mvn clean test
```

### Skip Tests (only compile)
```bash
mvn clean install -DskipTests
```

### Run with Headless Mode
Edit `config/framework.properties` and set:
```properties
headless=true
```

## Troubleshooting

### If Maven command not found:
```bash
# Add Maven to PATH
export PATH="/opt/homebrew/bin:$PATH"
```

### If Java version is wrong:
```bash
# Set Java 17 for current session
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
```

### If tests fail due to locators:
- The locators may need adjustment based on the actual OpenCart demo site
- Inspect the site in browser and update locators in page classes
- Check `target/screenshots/` for failure screenshots

## Quick Start (All-in-One)

### Option 1: Using the Helper Script (Easiest)
```bash
# Navigate to project root
cd /Users/dev/Downloads/Slenium_TestNG

# Run all tests
./run-tests.sh

# Run specific test
./run-tests.sh test -Dtest=NavigationTest

# Run with specific browser
./run-tests.sh test -Dbrowser=firefox
```

### Option 2: Manual Setup
For a fresh terminal session, run these commands:

```bash
# Set Java 17
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"

# Navigate to project root (IMPORTANT!)
cd /Users/dev/Downloads/Slenium_TestNG

# Run a simple test first
mvn test -Dtest=NavigationTest

# If successful, run all tests
mvn clean test
```

