# CS5800 Final — Part 1: Food Ordering Monolith

## Context and scope
A Java command-line application for a small restaurant. A customer selects one food item, customizes it with optional toppings, selects simulated card or cash payment, and receives confirmation. The system is one deployable Maven JAR, running within one JVM. Orders, notification history and audit history are stored in memory for the current session. No actual payments or personal information are collected.

## Requirements and use cases
| ID | Actor | Use case | Acceptance condition |
|---|---|---|---|
| UC1 | Customer | Browse menu | Burger, pizza and salad and their prices are shown |
| UC2 | Customer | Customize food | Optional toppings add their correct prices |
| UC3 | Customer | Place order | Valid payment produces a confirmed order, receipt and notification |
| UC4 | Customer | Reject invalid input | Unknown food, topping or payment is rejected; no order is saved |
| UC5 | Customer | Repeat or exit | Multiple orders receive sequential IDs; exit ends the session |

## Setup and run
Requires JDK 17 and Maven 3.9+ recommended. From this repository:

```sh
mvn clean test
mvn package
java -cp target/classes edu.cpp.foodordering.FoodOrderingApp --demo
java -cp target/classes edu.cpp.foodordering.FoodOrderingApp
```

The packaged JAR can also be run with `java -cp target/food-ordering-1.0-SNAPSHOT.jar edu.cpp.foodordering.FoodOrderingApp --demo`.

## Architecture
The CLI, order facade, menu/pricing/payment components, event listeners and in-memory storage all run in one process. No network communication is needed. A monolith is appropriate for a small application with straightforward deployment, a single user session and synchronous business operations. The design separates responsibilities inside the process without adding service infrastructure.

See [UML and architecture diagrams](docs/DESIGN.md) and [AI-assisted development log](PROMPTS.md).

## Seven design patterns
| Pattern | Code location | Rationale |
|---|---|---|
| Singleton | `MenuRepository.getInstance()` | Share one immutable catalog without making session orders global. |
| Factory Method | `FoodCreator.createFood()`; `BurgerCreator`, `PizzaCreator`, `SaladCreator` | Each subclass supplies its own food creation behavior. |
| Decorator | `ToppingDecorator`, `CheeseDecorator`, `BaconDecorator`, `AvocadoDecorator` | Stack toppings dynamically through the same Food interface. |
| Builder | `OrderBuilder` | Construct the immutable order incrementally with optional toppings. |
| Strategy | `PaymentStrategy`, `CardPayment`, `CashPayment`, `PaymentService` | Select interchangeable payment behavior at runtime. |
| Observer | `OrderEvents`, `OrderObserver`, `NotificationObserver`, `AuditObserver` | Notify independent subscribers when an order is confirmed. |
| Facade | `OrderService.placeOrder()` | Give the CLI one operation instead of requiring it to coordinate subsystems. |

## Refactoring summary: before and after
Before: the baseline `OrderService` mixed food pricing, topping conditionals, payment decisions, order creation, storage and notification formatting. The CLI used a single service API.

After: preserve the existing public `placeOrder` contract and CLI demo output while splitting creation, pricing, payment, storage, order construction and event delivery. The facade orchestrates these components. A small topping-selection switch remains to choose decorators; pricing itself lives in each decorator. Payment selection uses a map of strategies. Notification and audit subscribers receive confirmation only after successful storage.

Benefits: localized changes, independently testable behavior, reduced responsibility per class, and backward-compatible CLI behavior. Costs: more classes and indirection; the singleton is limited to immutable menu data, not mutable order state. The application remains synchronous, single-user and in-memory, with simulated payments and no external notification delivery. See the initial Git commit for the actual before version.

## Request-to-response flow
1. `FoodOrderingApp` passes customer input to `OrderService.placeOrder`.
2. `MenuRepository` selects a concrete `FoodCreator`; the factory method creates a base `Food`.
3. Each topping wraps the food with a decorator and is added to `OrderBuilder`.
4. The facade calculates the composed price and invokes the selected `PaymentStrategy`.
5. The builder creates a confirmed immutable order; `OrderRepository` stores it.
6. `OrderEvents` publishes the order to notification and audit observers; the facade returns the order for receipt printing.

## Testing
Run `mvn clean test`. The original four unit tests and CLI acceptance test are retained. Seven additional tests check singleton identity, factory products, decorator composition, builder immutability, strategy selection, observer delivery, and facade/session behavior. The expected total is 12 tests. The acceptance test calls the actual application entry point with `--demo` and checks the two resulting receipts. This is a simulated workflow, not a real payment integration test.
