# AnimeFlix: user registration with TDD

Registration rules for a made-up anime streaming service, written test first. It was the TDD exercise of the Software Testing and Validation course (May 2026).

Each rule started as a failing JUnit test, then got the least code that made it pass, then a cleanup. The service accepts a valid user and rejects:

- a null user
- anyone under 18
- ages over 120
- users on the blocked list
- an email that is already registered

`AnimeFlixRegistry` holds the rules and returns a `RegistrationResult`; `AnimeFlixRegistryTest` has one test per rule, each written as arrange, act, assert. Defects found during the exercise are logged in [`defectos.md`](defectos.md), and [`wiki/Home.md`](wiki/Home.md) has the short notes I kept on the domain and the BDD scenarios (both in Spanish).

## Running it

```bash
mvn clean test
mvn jacoco:report    # coverage report in target/site/jacoco/index.html
```

Requires Java 8 or later and Maven.
