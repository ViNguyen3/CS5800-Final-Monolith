# Part 1 design diagrams

## Deployment / architecture
```mermaid
flowchart TD
    C[Customer] --> CLI
    subgraph JVM[One JVM / one deployable application]
        CLI[FoodOrderingApp CLI] --> F[OrderService facade]
        F --> M[MenuRepository singleton]
        M --> FC[FoodCreator subclasses]
        F --> D[Food and topping decorators]
        F --> P[PaymentService and strategies]
        F --> B[OrderBuilder]
        F --> R[OrderRepository: in-memory]
        F --> E[OrderEvents publisher]
        E --> N[NotificationObserver]
        E --> A[AuditObserver]
    end
```

## UML class diagram: creation, pricing and checkout
```mermaid
classDiagram
    class Food {
        <<interface>>
        +name() String
        +price() BigDecimal
    }
    class BasicFood
    class FoodCreator {
        <<abstract>>
        +create() Food
        #createFood() Food
    }
    class BurgerCreator
    class PizzaCreator
    class SaladCreator
    class MenuRepository {
        -MenuRepository()
        +getInstance() MenuRepository
        ~createFood(name) Food
    }
    class ToppingDecorator {
        <<abstract>>
        -Food wrapped
        #extraPrice() BigDecimal
    }
    class CheeseDecorator
    class BaconDecorator
    class AvocadoDecorator
    class OrderService {
        +placeOrder(food,toppings,payment) Order
        +getOrders() List
    }
    class OrderBuilder {
        ~addTopping(topping) OrderBuilder
        ~build() Order
    }
    class Order
    class PaymentService
    class PaymentStrategy {
        <<interface>>
        +pay(total) String
    }
    class CardPayment
    class CashPayment
    Food <|.. BasicFood
    FoodCreator <|-- BurgerCreator
    FoodCreator <|-- PizzaCreator
    FoodCreator <|-- SaladCreator
    FoodCreator ..> Food : creates
    MenuRepository o-- FoodCreator
    Food <|.. ToppingDecorator
    ToppingDecorator --> Food : wraps
    ToppingDecorator <|-- CheeseDecorator
    ToppingDecorator <|-- BaconDecorator
    ToppingDecorator <|-- AvocadoDecorator
    OrderService --> MenuRepository
    OrderService ..> ToppingDecorator
    OrderService ..> OrderBuilder
    OrderBuilder ..> Order : builds
    OrderService --> PaymentService
    PaymentService o-- PaymentStrategy
    PaymentStrategy <|.. CardPayment
    PaymentStrategy <|.. CashPayment
```

## UML class diagram: persistence and observers
```mermaid
classDiagram
    class FoodOrderingApp
    class OrderService
    class OrderRepository
    class Order
    class OrderEvents {
        ~subscribe(observer)
        ~publish(order)
    }
    class OrderObserver {
        <<interface>>
        +onConfirmed(order)
    }
    class NotificationObserver
    class AuditObserver
    FoodOrderingApp ..> OrderService : invokes
    OrderService *-- OrderRepository
    OrderRepository o-- Order : stores
    OrderService *-- OrderEvents
    OrderEvents o-- OrderObserver : subscribes
    OrderObserver <|.. NotificationObserver
    OrderObserver <|.. AuditObserver
    OrderEvents ..> Order : publishes
```

## UML sequence diagram: successful order
```mermaid
sequenceDiagram
    actor Customer
    participant CLI as FoodOrderingApp
    participant Facade as OrderService
    participant Menu as MenuRepository
    participant Creator as FoodCreator
    participant Decorator as ToppingDecorator
    participant Payment as PaymentService
    participant Strategy as PaymentStrategy
    participant Builder as OrderBuilder
    participant Repo as OrderRepository
    participant Events as OrderEvents
    participant N as NotificationObserver
    participant A as AuditObserver
    Customer->>CLI: Select food, toppings, payment
    CLI->>Facade: placeOrder(...)
    Facade->>Menu: createFood(name)
    Menu->>Creator: create()
    Creator-->>Menu: Food
    Menu-->>Facade: Food
    Facade->>Repo: nextId()
    Repo-->>Facade: id
    Facade->>Builder: new builder(id, food)
    loop Each topping
        Facade->>Decorator: apply(food, topping)
        Decorator-->>Facade: Wrapped Food
        Facade->>Builder: addTopping(topping)
    end
    Facade->>Payment: pay(method, total)
    Payment->>Strategy: pay(total)
    Strategy-->>Payment: Payment receipt
    Payment-->>Facade: Payment receipt
    Facade->>Builder: payment, total, notification, build()
    Builder-->>Facade: Order
    Facade->>Repo: save(order)
    Facade->>Events: publish(order)
    Events->>N: onConfirmed(order)
    Events->>A: onConfirmed(order)
    Facade-->>CLI: Order
    CLI-->>Customer: Receipt and confirmation
```

Invalid input throws an exception before saving an order or publishing a confirmation. Diagrams describe the refactored implementation; the first commit preserves the original architecture.
