# OpenCart UI Automation (Selenium + TestNG + Java)

## Requirements
- Java 17+
- Maven 3.9+
- ChromeDriver/GeckoDriver (managed by WebDriverManager)
- Git

## Run Tests

### Run all tests
```bash
mvn clean test
```

### Run with specific browser
```bash
mvn clean test -Dbrowser=firefox
```

### Run with TestNG XML suite
```bash
mvn clean test -DsuiteXmlFile=config/testng.xml
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/framework/
│   │   ├── base/          -> BaseTest, BasePage
│   │   ├── config/        -> ConfigManager
│   │   ├── drivers/       -> DriverFactory, DriverManager
│   │   ├── listeners/     -> TestListener
│   │   ├── pages/         -> Page Object Model classes
│   │   └── utils/         -> WaitUtils, ScreenshotUtil, LoggerUtil, etc.
│   └── resources/
│       └── config.properties -> Configuration file
└── test/
    ├── java/com/example/tests/  -> TestNG test classes
    └── resources/
        └── testdata/            -> Test data files (JSON)
config/
├── framework.properties  -> Framework configuration
└── testng.xml           -> TestNG suite definition
```

## Test Cases

The framework includes 10 UI test cases for OpenCart demo site:

1. **SearchTest** - Verify user can search for a product
2. **AddToCartTest** - Add item to cart
3. **RemoveFromCartTest** - Remove item from cart
4. **GuestCheckoutTest** - Checkout as guest
5. **NavigationTest** - Validate navigation menu
6. **InvalidLoginTest** - Login with invalid credentials
7. **RegistrationPageTest** - Registration page validation
8. **ProductDetailsTest** - Product details page loads correctly
9. **SortingTest** - Sorting or filtering validation
10. **EmptyFormValidationTest** - UI error validation for an empty form

## Page Object Model (POM)

All page classes extend `BasePage` and follow the Page Navigation pattern where methods return page objects:

- `HomePage` - Home page actions
- `SearchResultsPage` - Search results and sorting
- `ProductPage` - Product details and add to cart
- `CartPage` - Shopping cart management
- `CheckoutPage` - Checkout process
- `LoginPage` - User login
- `RegistrationPage` - User registration
- `AccountPage` - Account page after login/registration

## Configuration

Edit `config/framework.properties` or `src/main/resources/config.properties`:

```properties
base.url=https://demo.opencart.com
browser=chrome
headless=false
implicit.wait=5
explicit.wait=15
screenshots.on.failure=true
retry.count=1
```

## Framework Features

- **Page Object Model** - Clean separation of page logic and tests
- **Thread-safe WebDriver** - ThreadLocal for parallel execution
- **Explicit Waits** - WaitUtils for reliable element interactions
- **Screenshot on Failure** - Automatic screenshots via TestListener
- **Configurable** - Environment-based configuration
- **Retry Logic** - RetryAnalyzer for flaky tests
- **CI/CD Ready** - GitHub Actions and Jenkins support

## Notes

- All UI actions are in Page classes, not in tests
- All assertions are in Test classes
- Test classes extend `BaseTest`
- Page classes extend `BasePage`
- Screenshots are saved to `target/screenshots/` on test failure
- Test reports are generated in `target/surefire-reports/`

## Next Steps

- Integrate Allure/Extent for advanced reporting
- Add more test data files for data-driven testing
- Extend test coverage for additional scenarios
- Configure Selenium Grid for distributed execution
