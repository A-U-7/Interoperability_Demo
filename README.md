# Kotlin-Java Interoperability Demo

![Kotlin](https://img.shields.io/badge/kotlin-2.2.0-blueviolet?logo=kotlin)
![Java](https://img.shields.io/badge/Java-21-orange?logo=java)
![Gradle](https://img.shields.io/badge/Gradle-8.4-green?logo=gradle)

A simple demonstration project showcasing seamless interoperability between Kotlin and Java code.

## Overview

This project demonstrates how Kotlin and Java can work together in the same project, highlighting the following aspects:
- Calling Java code from Kotlin
- Using Java classes in Kotlin
- Project structure for mixed Kotlin/Java projects

## Project Structure

```
Interoperability-Demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       └── JavaGreat.java    # Java class with business logic
│   │   └── kotlin/
│   │       └── com/kotlin_learning/
│   │           └── Main.kt          # Kotlin main application
│   └── test/                        # Test directory (not implemented yet)
├── build.gradle.kts                 # Gradle build configuration
└── settings.gradle.kts              # Gradle settings
```

## Prerequisites

- JDK 21 or higher
- Gradle 8.4 or higher
- Kotlin 2.2.0

## Getting Started

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Interoperability-Demo
   ```

2. **Build the project**
   ```bash
   ./gradlew build
   ```

3. **Run the application**
   ```bash
   ./gradlew run
   ```
   This will execute the Kotlin main function that calls the Java method.

## Code Example

### Java Class
```java
package com.example;

public class JavaGreat {
    public String sayHello() {
        return "Hello World";
    }
}
```

### Kotlin Main Function
```kotlin
package com.kotlin_learning

import com.example.JavaGreat

fun main() {
    val javaCode = JavaGreat()
    val output = javaCode.sayHello()
    println(output)  // Outputs: Hello World
}
```

## Key Features

- **Seamless Integration**: Demonstrates how Kotlin can easily call Java code
- **Modern Build System**: Uses Gradle with Kotlin DSL for build configuration
- **Clean Architecture**: Clear separation between Kotlin and Java code

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## Acknowledgments

- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Gradle Documentation](https://docs.gradle.org/current/userguide/userguide.html)
