# AI-assisted development log

## Initial design and implementation
User instructions in the ChatGPT conversation included the uploaded CS5800 final project specification, agreement to build a food ordering monolith and a separate distributed weather alert system ("seems good idea brutha"), and the request "alright hit it brutha we gotta setup some repo for this too right ? let's get started".

AI-assisted implementation instructions (summarized): create a Java/Maven CLI food ordering monolith, with menu choices, optional toppings, simulated card/cash payment, in-memory orders, and confirmations. Generate a straightforward working baseline before refactoring, along with JUnit unit and acceptance tests. Preserve observable behavior during the later design-pattern refactoring.

The implementation was generated with ChatGPT. Review and local verification by the student are required.

## Refactoring iteration
User reported that all five baseline tests passed and both demo receipts matched the expected output, then asked whether to commit and continue. AI-assisted implementation instructions (summarized): preserve the baseline CLI and order API; refactor into Singleton, Factory Method, Decorator, Builder, Strategy, Observer and Facade; keep order storage session-local; preserve baseline tests and add tests for each pattern; document the architecture, use cases, UML diagrams and genuine before/after changes. Compile production source and compare demo output against the baseline. The student must run the Maven suite locally and commit the refactoring separately.
