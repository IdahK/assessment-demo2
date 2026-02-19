# Bank Masking Spring Boot Starter

A Spring Boot starter library that provides automatic masking of sensitive data in application logs using AOP (Aspect-Oriented Programming) and the Strategy design pattern.


## Quick Start

### 1. Adding the library Dependency

Add the following starter to the bank-books-api-demo Spring Boot application:

```xml
<dependency>
    <groupId>org.example</groupId>
    <artifactId>bank-masking-spring-boot-starter</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

### 2. Configure Masking

Add the following configuration to your `application.yml`:

```yaml
p11:
  masking:
    enabled: true
    fields:
      - accountNumber
      - creditCard
      - ssn
      - password
    mask-character: '*'
    mask-style: PARTIAL
```

### 3. Use Logging

Your existing logging calls will automatically mask sensitive fields:

```java
@Slf4j
@Service
public class BankService {
    
    public void processTransaction(Transaction transaction) {
        // This will automatically mask the accountNumber field
        log.info("Processing transaction: {}", transaction);
    }
}
```

## Configuration Options

| Property | Type | Default | Description |
|----------|------|---------|-------------|
| `p11.masking.enabled` | boolean | `false` | Enable/disable masking functionality |
| `p11.masking.fields` | List<String> | `[]` | List of field names to mask |
| `p11.masking.mask-character` | char | `'*'` | Character used for masking |
| `p11.masking.mask-style` | enum | `PARTIAL` | Masking strategy (FULL, PARTIAL, LAST4) |

## Masking Strategies

### FULL Strategy
Masks the entire string value with the mask character.

**Example**: `1234567890` → `**********`

### PARTIAL Strategy
Applies partial masking based on string length:
- Length < 4: No masking due to short length
- Length = 4: Shows first character only
- Length 5-8: Shows first 2 characters then masks the rest
- Length > 8: Shows the first 2 and last 2 characters and masks the middle

**Examples**:
- `CARD` → `C***`
- `COMPANY` → `CO*****`
- `ACCOUNT123` → `AC******23`

### LAST4 Strategy
Shows only the last 4 characters, masks everything else.

**Example**: `1234567890123456` → `************3456`

## Architecture & Design Decisions

1. ### Strategy Design Pattern

The library uses the **Strategy pattern** to implement different masking algorithms:

```java
public interface MaskingStrategy {
    String mask(String value, char maskCharacter);
}
```

This was chosen because:
- It follows the **Open/Closed Principle** making it easy to add new masking strategies without modifying existing code.
- It also follows the **Single Responsibility Principle** where each strategy handles one specific masking format.
- It also provides **runtime flexibility** as each strategy can be changed via configuration without code changes.


2. ### Aspect-Oriented Programming (AOP)

The library uses Spring AOP to intercept logging calls:

```java
// Apply masking to log arguments
@Around("execution(* org.slf4j.Logger.*(..))")
public Object maskLogs(ProceedingJoinPoint pjp) throws Throwable {
    
}
```

The Use of AOP makes the logging:
- **Non-Intrusive** as no changes are required to existing logging code.
- **Centralized** as all masking logic in one place.
- **Transparent** as one can continue using standard SLF4J logging.

3. ### Configuration-Driven Activation

The library uses `@ConditionalOnProperty` to enable/disable functionality:

```java
@Configuration
@ConditionalOnProperty(prefix = "p11.masking", name = "enabled", havingValue = "true")
public class MaskingConfiguration {
    // Bean definitions only created when masking is enabled
}
```

4. ### Reflection-Based Field Masking

The `MaskingService` uses reflection to identify and mask fields:

```java
for (Field field : obj.getClass().getDeclaredFields()) {
    if (maskedProperties.getFields().contains(field.getName())) {
        // Apply masking to the field value
    }
}
```

This works with any object type, has no specific interfaces or data types required
 and can mask any field by name.

### Conditional Masking

To enable/disable masking per environment:

```yaml
# application-dev.yml
p11:
  masking:
    enabled: false

# application-prod.yml
p11:
  masking:
    enabled: true
    fields:
      - accountNumber
      - creditCard
```

### Multiple Field Types

The library works with any object type:

```java
public class Customer {
    private String accountNumber;    // Will be masked
    private String creditCard;       // Will be masked
    private String name;             // Will not be masked
    private Address address;         // Will not be masked
}
```

## Limitations

- It only masks `String` field values
- Requires field names to be explicitly configured
- It will only intercepts SLF4J logging calls


