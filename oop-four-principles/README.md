# Four Principles of OOP - Bank Mini Project (Java)

One small banking theme, with **each OOP principle in its own file**:

| # | Principle | File | Main idea shown |
|---|-----------|------|-----------------|
| 1 | Encapsulation | `EncapsulationDemo.java` | private balance, changed only through validated `deposit()` / `withdraw()` |
| 2 | Inheritance | `InheritanceDemo.java` | `Account` -> `SavingsAccount` / `CurrentAccount` -> `StudentSavingsAccount` (`extends`, `super`) |
| 3 | Polymorphism | `PolymorphismDemo.java` | overloading (compile time) and overriding (run time) |
| 4 | Abstraction | `AbstractionDemo.java` | abstract class + interface: `PaymentMethod`, `Refundable` |

`Main.java` runs all four. Every demo file also has its own `main`, so you can run any one alone.
The files have no dependencies, only the JDK.

## Requirements

- JDK 17 or newer (check with `java -version`)
- IntelliJ IDEA and/or VS Code with the "Extension Pack for Java"

## Run in IntelliJ IDEA

1. File > Open > select `pom.xml` > Open as Project (or open the folder and let it detect Maven).
2. Open `src/main/java/oop/Main.java` and click the green Run arrow.
3. To run one principle, open its file and click the Run arrow next to its `main`.

## Run in VS Code

1. File > Open Folder > this folder (accept the Java extension prompt).
2. Open `Main.java` and click **Run** above `main`, or use Run and Debug and pick a configuration
   (Run ALL, 1 Encapsulation, 2 Inheritance, ...).

## Run from a terminal (no IDE)

Linux / macOS:
```bash
mkdir -p out && javac -d out src/main/java/oop/*.java
java -cp out oop.Main
java -cp out oop.InheritanceDemo     # a single principle
```
Windows (Command Prompt):
```
mkdir out
javac -d out src\main\java\oop\*.java
java -cp out oop.Main
```

## Quick revision notes

- **Encapsulation** - data hiding. `private` fields + public methods that check the rules. Keeps objects in a valid state.
- **Inheritance** - reuse. `class Child extends Parent`; "is-a" relationship; `super` calls the parent.
- **Polymorphism** - one name, many forms. Overloading = same name, different parameters (compile time).
  Overriding = child replaces parent method, chosen at run time.
- **Abstraction** - hide the "how", expose the "what". Abstract classes (partial implementation) and
  interfaces (pure contract). You cannot create an object of an abstract class.

## Ideas to practise

- Add a `FixedDepositAccount` and watch it work with the existing array in `PolymorphismDemo`.
- Add a new payment type (for example `WalletPayment`) without touching `checkout()`.
- Try `acc.balance = 100;` in `EncapsulationDemo` and read the compiler error.
