<div align="center">

# ⚗️ JUnit Demo

> *Because untested code is just a rumor.*

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![JUnit4](https://img.shields.io/badge/JUnit-4.13.2-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![JUnit5](https://img.shields.io/badge/JUnit-5.10.2-25A162?style=for-the-badge&logo=junit5&logoColor=white)

A hands-on demo project comparing **JUnit 4** and **JUnit 5 (Jupiter)** — built around a simple `Calculator` class that gets tested to death. Perfect for beginners learning unit testing in Java.

</div>

---

## ✨ What's Inside

```
📦 junit-demo
├── 🧮  Calc.java          — The class under test
├── 🧪  CalculatorTestJUnit4.java — Old-school JUnit 4 style
└── 🚀  CalculatorTestJUnit5.java — Modern JUnit 5 (Jupiter) style
```

---

## 🗂️ Full Project Structure

```
junit-demo/
├── pom.xml
└── src/
    ├── main/
    │   └── java/com/example/
    │       └── Calculator.java
    └── test/
        └── java/com/example/
            ├── CalculatorTestJUnit4.java
            └── CalculatorTestJUnit5.java
```

---

## ⚔️ JUnit 4 vs JUnit 5 — Side by Side

| Feature | JUnit 4 | JUnit 5 (Jupiter) |
|---|---|---|
| 📦 Package | `org.junit` | `org.junit.jupiter.api` |
| 🏷️ Test Annotation | `@Test` | `@Test` |
| 🔧 Setup | `@Before` / `@After` | `@BeforeEach` / `@AfterEach` |
| 🏗️ Class Setup | `@BeforeClass` | `@BeforeAll` |
| ✅ Assertions | `Assert.assertEquals(...)` | `Assertions.assertEquals(...)` |
| 💥 Exception Testing | `@Test(expected = ...)` | `assertThrows(() -> ...)` |
| 🧩 Architecture | Monolithic | Modular (Launcher + Engine) |
| 🔌 Extensibility | `@RunWith` | `@ExtendWith` |
| 🐢 Display Names | ❌ Not supported | `@DisplayName("...")` ✅ |

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/your-username/junit-demo.git
cd junit-demo
```

### 2. Run all tests

```bash
mvn test
```

### 3. Run a specific test class

```bash
mvn test -Dtest=CalculatorTestJUnit5
```

---

## 🧩 Maven Dependencies

Drop these into your `pom.xml`:

```xml
<!-- JUnit 4 -->
<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.13.2</version>
    <scope>test</scope>
</dependency>

<!-- JUnit 5 -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.2</version>
    <scope>test</scope>
</dependency>
```

> 💡 **Pro tip:** Add the `maven-surefire-plugin` (v3+) to your `pom.xml` to make sure Maven picks up JUnit 5 tests automatically.

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <version>3.2.5</version>
</plugin>
```

---

## 🧠 Concepts Covered

- [x] Writing your first unit test
- [x] `@BeforeEach` / `@AfterEach` lifecycle hooks
- [x] Assertion methods (`assertEquals`, `assertTrue`, `assertNull`, etc.)
- [x] Exception testing with `assertThrows`
- [x] Comparing JUnit 4 and JUnit 5 syntax
- [x] Maven project setup for testing

---

## 📖 Quick Code Peek

<details>
<summary><b>JUnit 5 Example</b> (click to expand)</summary>

```java
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests — JUnit 5")
class CalculatorTestJUnit5 {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Should add two numbers correctly")
    void testAdd() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    @DisplayName("Should throw on divide by zero")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }
}
```

</details>

<details>
<summary><b>JUnit 4 Example</b> (click to expand)</summary>

```java
import org.junit.*;
import static org.junit.Assert.*;

public class CalculatorTestJUnit4 {

    private Calculator calculator;

    @Before
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAdd() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        calculator.divide(10, 0);
    }
}
```

</details>

---

## 🛠️ Tech Stack

| Tool | Version |
|---|---|
| Java | 17 |
| Maven | 3.x |
| JUnit 4 | 4.13.2 |
| JUnit 5 | 5.10.2 |

---

## 🤝 Contributing

Contributions, issues and feature requests are welcome!
Feel free to open a pull request or file an issue.

---

<div align="center">

Made with ☕ and a healthy obsession with green test results.

*Write tests. Break things safely.*

</div>
