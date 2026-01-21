# QA Automation Test Framework

Maven-based test automation framework with separate FE (UI) and BE (API) modules.

## Project Structure

```
JavaSelenium/
├── pom.xml                     # Parent POM
├── ui-tests/                   # UI Test Module (Selenium WebDriver)
│   ├── src/main/java/
│   │   └── com/automation/ui/
│   │       ├── core/           # Core framework components
│   │       │   ├── SeleniumWrapper.java    # Selenium wrapper methods
│   │       │   └── DriverFactory.java      # WebDriver factory
│   │       ├── pages/          # Page Object classes
│   │       │   ├── BasePage.java
│   │       │   └── LoginPage.java
│   │       └── utils/          # Utility classes
│   │           └── ConfigReader.java
│   └── src/test/java/
│       └── com/automation/ui/
│           ├── base/           # Test base classes
│           │   └── TestBase.java
│           └── tests/          # Test classes
│               └── LoginTest.java
│
└── api-tests/                  # API Test Module (REST Assured)
    ├── src/main/java/
    │   └── com/automation/api/
    │       ├── client/         # REST client
    │       │   └── RestClient.java
    │       ├── config/         # API configuration
    │       │   └── ApiConfig.java
    │       ├── models/         # POJO models
    │       │   └── User.java
    │       └── utils/          # Utility classes
    │           └── ApiHelper.java
    └── src/test/java/
        └── com/automation/api/
            ├── base/           # Test base classes
            │   └── ApiTestBase.java
            └── tests/          # Test classes
                └── UserApiTest.java
```

## Technologies

### UI Tests Module
- **Java 11**
- **Selenium WebDriver 4.16.1**
- **TestNG 7.8.0**
- **SLF4J + Logback** for logging

### API Tests Module
- **Java 11**
- **REST Assured 5.4.0**
- **TestNG 7.8.0**
- **Jackson** for JSON processing
- **SLF4J + Logback** for logging

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome/Firefox/Edge browser (for UI tests)

## Installation

1. Clone the repository
2. Navigate to project directory:
```bash
cd JavaSelenium
```

3. Install dependencies:
```bash
mvn clean install
```

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run UI Tests Only
```bash
mvn clean test -pl ui-tests
```

### Run API Tests Only
```bash
mvn clean test -pl api-tests
```

### Run with Specific Browser (UI Tests)
```bash
mvn clean test -pl ui-tests -Dbrowser=chrome
mvn clean test -pl ui-tests -Dbrowser=firefox
mvn clean test -pl ui-tests -Dbrowser=chrome-headless
```

### Run with Custom API URL
```bash
mvn clean test -pl api-tests -Dapi.base.uri=https://your-api.com
```

### Run Specific Test Suite
```bash
mvn clean test -pl ui-tests -DsuiteXmlFile=src/test/resources/testng.xml
```

## UI Test Framework Features

### SeleniumWrapper Class
Provides wrapper methods for common Selenium operations:
- `click(By locator)` - Click with explicit wait
- `type(By locator, String text)` - Type text with clear
- `getText(By locator)` - Get element text
- `isDisplayed(By locator)` - Check element visibility
- `isEnabled(By locator)` - Check if element is enabled
- `isSelected(By locator)` - Check if element is selected
- `waitForElementVisible(By locator)` - Wait for visibility
- `waitForElementToBeClickable(By locator)` - Wait for clickable
- `selectByVisibleText(By locator, String text)` - Dropdown selection
- `executeScript(String script)` - Execute JavaScript
- `switchToFrame(By locator)` - Switch to iframe
- `acceptAlert()` - Handle alerts
- And many more...

### DriverFactory
- Thread-safe WebDriver management
- Support for multiple browsers (Chrome, Firefox, Edge)
- Headless mode support
- Configurable via system properties

### Page Object Model
- BasePage class for common page operations
- Example implementation with LoginPage
- Clean separation of locators and actions

### Configuration
Edit `ui-tests/src/test/resources/config.properties`:
```properties
base.url=https://example.com
browser=chrome
timeout=10
```

## API Test Framework Features

### RestClient Class
Provides methods for all HTTP operations:
- `get(String endpoint)` - GET request
- `post(String endpoint, Object body)` - POST request
- `put(String endpoint, Object body)` - PUT request
- `delete(String endpoint)` - DELETE request
- `addHeader(String key, String value)` - Add headers
- `addQueryParam(String key, String value)` - Add query params
- `setAuthToken(String token)` - Bearer authentication
- `setBasicAuth(String username, String password)` - Basic auth

### ApiConfig
- Centralized base URI configuration
- Request/Response specifications
- Authentication management

### ApiHelper
Utility methods for validations:
- `validateStatusCode(Response, int)` - Status code validation
- `validateFieldExists(Response, String)` - Field presence check
- `validateFieldValue(Response, String, Object)` - Field value check
- `validateResponseTime(Response, long)` - Response time check
- `extractField(Response, String, Class)` - Extract field value
- And more...

### Configuration
Edit `api-tests/src/test/resources/api-config.properties`:
```properties
api.base.uri=https://jsonplaceholder.typicode.com
api.timeout=30
api.auth.token=
```

## Creating New Tests

### UI Test Example
```java
public class MyTest extends TestBase {
    
    @Test
    public void testSomething() {
        MyPage page = new MyPage(driver);
        driver.get("https://example.com");
        
        page.performAction();
        
        Assert.assertTrue(page.verifyResult());
    }
}
```

### API Test Example
```java
public class MyApiTest extends ApiTestBase {
    
    @Test
    public void testGetEndpoint() {
        Response response = restClient.get("/endpoint");
        
        ApiHelper.validateStatusCode(response, 200);
        ApiHelper.validateFieldExists(response, "data");
    }
}
```

## Best Practices

### UI Tests
1. Use Page Object Model for all page interactions
2. Use SeleniumWrapper methods instead of direct WebDriver calls
3. Add explicit waits using wrapper methods
4. Keep locators in Page Object classes
5. Use meaningful test descriptions

### API Tests
1. Use POJO models for request/response bodies
2. Validate status codes and response structure
3. Use ApiHelper for common validations
4. Keep API endpoints in configuration
5. Reset RestClient after tests with query params

## Logging

Both modules use SLF4J with Logback for logging. Configuration in `logback.xml`:
- Console output with timestamp, thread, level, and logger
- INFO level by default
- Change to DEBUG for detailed logs

## Reporting

TestNG generates HTML reports in:
- `ui-tests/target/surefire-reports/`
- `api-tests/target/surefire-reports/`

## Troubleshooting

### WebDriver Issues
- Ensure browser drivers are compatible with browser version
- Selenium 4.x includes WebDriver Manager
- Check browser path if using custom installation

### API Test Failures
- Verify API base URL is accessible
- Check authentication tokens if required
- Validate request/response payload formats

## Contributing

1. Follow existing code structure
2. Add JavaDoc comments for public methods
3. Write meaningful test descriptions
4. Update README for significant changes

## License

This project is created for QA automation demonstration purposes.
