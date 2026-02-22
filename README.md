# Seasonal Message Generator (JavaBasics_Task_157_V0.1)

## 📖 Description
This project demonstrates the synergy between Java `enum` types and the `switch` statement. By using an enum as the switch selector, we create a highly readable and type-safe branching logic that delivers personalized messages based on the current season.

## 📋 Requirements Compliance
- **Task**: Define a `Season` enum and process it via `switch`.
- **Enums**: `WINTER`, `SPRING`, `SUMMER`, `AUTUMN`.
- **Logic**:
    - WINTER --> "Skiing time!"
    - SPRING --> "Flowers are blooming!"
    - SUMMER --> "Vacation time!"
    - AUTUMN --> "Beautiful golden leaves!"
- **Goal**: Implement clean, constant-driven conditional logic.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
- **Switch on Enum**: When switching on an enum, we don't need to use the class name (e.g., `case WINTER`, not `case Season.WINTER`), which makes the code more compact.
- **Type Safety**: The compiler ensures that only valid `Season` values are passed to the switch, eliminating the need for a complex `default` block in some contexts, though it's still good practice to include one.

## 📋 Expected result
```text
Current Season: SUMMER
Message: Vacation time! Enjoy the sun!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── Season.java
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public enum Season {
    WINTER,
    SPRING,
    SUMMER,
    AUTUMN
}
```
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        Season currentSeason = Season.SUMMER;

        System.out.println("Current Season: " + currentSeason);

        switch (currentSeason) {
            case WINTER:
                System.out.println("Message: Skiing time! Watch out for the snow!");
                break;
            case SPRING:
                System.out.println("Message: Flowers are blooming! Nature is waking up!");
                break;
            case SUMMER:
                System.out.println("Message: Vacation time! Enjoy the sun!");
                break;
            case AUTUMN:
                System.out.println("Message: Beautiful golden leaves! Time for a cozy tea.");
                break;
            default:
                System.out.println("Message: Have a great day!");
                break;
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
