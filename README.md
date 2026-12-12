# CS5800 Final — Part 1: Food Ordering Monolith

## Initial implementation (before refactoring)
A Java command-line food ordering system packaged as a single Maven application. Customers select one food item, add optional toppings, select a simulated card or cash payment, and receive a confirmation. Orders are held in memory for the current session. No real payments or personal data are collected.

### Requirements and use cases
- Browse the menu and select an item.
- Customize a food item with optional toppings and calculate the total.
- Select a payment method and receive an order confirmation.
- Reject invalid food, toppings, and payment options without saving an order.

### Setup and run
Requires Java 17 or newer and Maven 3.9+ recommended.

```sh
mvn clean test
java -cp target/classes edu.cpp.foodordering.FoodOrderingApp --demo
java -cp target/classes edu.cpp.foodordering.FoodOrderingApp
```

### Initial design
The CLI delegates to `OrderService`, which performs pricing, payment selection, notification formatting, and in-memory order storage. Its conditional branches and mixed responsibilities are concrete targets for refactoring. This baseline is intentionally not the final seven-pattern implementation.

Unit tests check pricing and invalid inputs. The acceptance test invokes the application entry point and checks the resulting receipts.
