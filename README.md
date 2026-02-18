# P11 Masking Starter & Books API Demo

## 1. Architecture Explanation

This solution contains **two modules**:

### 1) p11-masking-spring-boot-starter
A reusable Spring Boot starter that masks sensitive fields during logging/serialization.

**Key Components**
- `MaskingProperties` → Loads masking config.
- `MaskingAutoConfiguration` → Registers beans automatically.
- `MaskingService` → Applies masking logic.
- `MaskingStrategies`
    - FULL
    - PARTIAL
    - LAST4
- `MaskingJacksonModule` → Intercepts JSON serialization.
- `MaskingJson` → Utility for safe logging.

Masking happens only at **serialization time** — original objects remain unchanged.

---

### 2) books-api-demo
Consumer Spring Boot app demonstrating starter usage.

**Layers**
- Controller → REST endpoints
- Service → Business logic
- Repository → JPA
- DTO + Mapper → API isolation
- H2 → In-memory DB

Sensitive fields:
- email
- phoneNumber

**Behavior**
- Logs → Masked
- Database → Unmasked

---

## 2. Design Decisions

- Used **Jackson customization** to avoid mutating objects.
- Implemented **Strategy Pattern** for masking styles.
- Masking enabled via configuration → reusable.
- Used `MaskingJson.toJson()` for guaranteed masked logs.
- Followed SOLID principles:
    - SRP → Strategies handle masking.
    - OCP → Add styles without modifying code.
    - DIP → Services depend on abstractions.

---

## 3. Assumptions Made

- Sensitive fields configured via properties.
- Matching done by field/property name.
- Masking applies mainly to string fields.
- Nested objects & lists supported via Jackson traversal.
- Demo uses simple RuntimeException handling.

---

## 4. How to Run Locally

### Step 1 — Build Starter

```bash
cd p11-masking-spring-boot-starter
mvn clean install
```

### Step 2 — Run Demo App
```bash
cd books-api-demo
mvn spring-boot:run
```

Application runs on:
```bash
http://localhost:8080
```

Swagger UI:
```bash
http://localhost:8080/swagger-ui/index.html
```

H2 Console:
```bash
http://localhost:8080/h2
```

## 5. Configuration Example
```bash
application.properties

p11.masking.enabled=true
p11.masking.fields[0]=email
p11.masking.fields[1]=phoneNumber
p11.masking.mask-style=PARTIAL
p11.masking.mask-character=*
```

## 6. How to Run Tests
Run unit tests:
```bash
mvn test
```

Run tests with coverage:
```bash
mvn clean verify
```

## 7. Coverage Proof
JaCoCo configured to cover only:

- Controllers

- Services

Excludes:

 - DTOs

 - Entities

- Mappers

- Config

- Starter classes

Coverage report path:
![JaCoCo Coverage](books-api-demo/coverage.png)

