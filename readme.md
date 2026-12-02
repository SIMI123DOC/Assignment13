# Set1 : Customer Master De-duplication

## Overview

A Java project demonstrating customer de-duplication using `HashSet`, along with Java Records, String API, Interfaces, and Lambda Expressions.

## Concepts Used

1. **Customer De-duplication:** Overridden `equals()`, `hashCode()`, and `toString()` to remove duplicate customers based on normalized email.

2. **Java Records:** Compared generated methods with handwritten methods.

3. **String API:** Used `trim()`, `toLowerCase()`, `split()`, and phone masking. Demonstrated immutability and String Constant Pool.

4. **Notifier Interface:** Implemented abstract, default, and static methods using Email and SMS notifiers.

5. **Marker & Functional Interfaces:** Demonstrated `Auditable` and `CustomerAction` with a lambda expression.

## Technologies

- Java (JDK 16+)
- Collections Framework
- Records and Interfaces
- Lambda Expressions


## Output
- 3 customer records reduced to 2 unique customers.
- Record comparison returns `false` for different names.
- String operations and phone masking work correctly.
- Email and SMS notifications execute successfully.
- Marker and functional interfaces work as expected.

## Conclusion
This assignment demonstrates practical Java concepts for handling duplicate customer records and implementing reusable object-oriented functionality.