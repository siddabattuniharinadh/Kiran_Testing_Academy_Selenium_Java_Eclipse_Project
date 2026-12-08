# 27. Java OOPS: A Beginner's Practical Guide

Object-oriented programming (OOP, also called OOPS in some course titles) is a way to organize a program around **objects**: small units that keep related information and actions together. This guide builds the ideas in dependency order, uses plain-text/Mermaid diagrams, and ends with practice solutions and a revision map.

The runnable companion program is [Java2_OOPS.java](../src/test/java/com/selenium/pack5/Java2_OOPS.java). It uses Java 8 syntax and demonstrates objects, encapsulation, inheritance, abstraction, interfaces, polymorphism, and object relationships together.

## Learning sequence

```mermaid
flowchart LR
    A[Class and object] --> B[Fields, methods, constructors]
    B --> C[Encapsulation and access]
    C --> D[Inheritance and relationships]
    D --> E[Overloading and overriding]
    E --> F[Abstract classes and interfaces]
    F --> G[Polymorphism and dynamic dispatch]
    G --> H[Composition and practical designs]
    H --> I[Object methods, static, final]
```

Start at the left. A later concept uses the earlier concepts: for instance, an object is made from a class, and runtime polymorphism requires objects, inheritance or interfaces, and overridden methods.

## 1. Class and object

### Definition and everyday picture

A **class** is a named design describing what data and actions a kind of thing has. An **object** is one actual instance made from that design.

```text
             class: House (plan)
              /             \
             v               v
     object: blue house   object: red house
       address = A          address = B
```

Think of a house plan: it describes rooms and doors, but it is not itself a house. Many houses can be built from one plan, with their own colors and addresses.

### Java example

```java
class Lamp {
    private boolean on;

    void switchOn() {
        on = true;
    }

    void showState() {
        System.out.println(on ? "Lamp is on" : "Lamp is off");
    }
}

class LampDemo {
    public static void main(String[] args) {
        Lamp deskLamp = new Lamp();
        Lamp bedLamp = new Lamp();
        deskLamp.switchOn();
        deskLamp.showState();
        bedLamp.showState();
    }
}
```

**Read and run it:** `class Lamp` declares a reusable type. `on` is state kept separately inside each lamp object. `switchOn` and `showState` are actions. Each `new Lamp()` creates a distinct object; only `deskLamp` is switched on. Output:

```text
Lamp is on
Lamp is off
```

**Use it:** Model repeated things such as users, products, browser pages, or test data. **Common mistake:** treating a class name as if it were an object. A declaration such as `Lamp deskLamp;` creates a reference variable, not a Lamp; `new Lamp()` creates the object. **Interview:** *Can one class create many objects?* Yes; every object has its own instance fields.

## 2. Fields, methods, and constructors

An object commonly has **state** (fields) and **behavior** (methods). A **constructor** runs as an object is created and establishes its initial state. It has the class name and no return type, not even `void`.

### Real-world picture and diagram

Ordering a new library card creates a card with an initial holder and number. A constructor is the setup step:

```text
new LibraryCard("Mina")
        |
        v
constructor sets holder = "Mina"
        |
        v
ready-to-use card object
```

### Java example and execution

```java
class LibraryCard {
    private String holder;
    private int borrowedBooks;

    LibraryCard() {                         // no-argument constructor
        this("Unassigned");                 // calls another constructor
    }

    LibraryCard(String holder) {            // parameterized constructor
        this.holder = holder;               // field = argument
        this.borrowedBooks = 0;
    }

    void borrowBook() {
        borrowedBooks++;
    }

    void printSummary() {
        System.out.println(holder + ": " + borrowedBooks);
    }
}

class CardDemo {
    public static void main(String[] args) {
        LibraryCard card = new LibraryCard("Mina");
        card.borrowBook();
        card.printSummary();
    }
}
```

`new LibraryCard("Mina")` selects the constructor whose parameter is a `String`. `this.holder` refers to this object's field; `holder` on the right is the argument. The book count starts at zero, then increases to one. Output: `Mina: 1`.

### Constructor types and rules

| Name | Meaning |
|---|---|
| Default constructor | Compiler-provided no-argument constructor, but only when you declare no constructor at all |
| No-argument constructor | A constructor you write with no parameters |
| Parameterized constructor | A constructor accepting values needed for initial state |
| Copy-style constructor | A user-written convention that copies values from another object; Java does not generate one automatically |

Once any constructor is declared, Java does **not** also generate the default constructor. Constructor overloading means multiple constructors with different parameter lists. `this(...)` calls another constructor in the same class and must be its first statement. Constructors are not inherited and cannot be overridden.

**Use it:** Validate required data and ensure objects start usable. **Mistakes:** declaring a constructor with a return type (that makes it a method); forgetting that Java's default constructor disappears when any constructor is added; assigning `holder = holder` instead of `this.holder = holder`. **Interview:** *Can constructors be overloaded?* Yes. *Can they be overridden?* No.

## 3. `this` and `super`

`this` means the current object. It can distinguish a field from a same-named parameter, call another constructor, or pass/return the current object. `super` refers to the parent-class portion of the current object; it can call a parent constructor or an accessible parent implementation.

### Picture and example

```text
current object: PremiumCard
  PremiumCard fields/actions
  LibraryCard fields/actions  <-- super refers to this parent part
```

```java
class LibraryCard {
    private final String holder;

    LibraryCard(String holder) {
        this.holder = holder;
    }

    String description() {
        return "Card for " + holder;
    }
}

class PremiumCard extends LibraryCard {
    PremiumCard(String holder) {
        super(holder);                 // initialize the parent part first
    }

    @Override
    String description() {
        return super.description() + " (premium)";
    }
}
```

Creating `new PremiumCard("Mina")` calls the parent constructor with `Mina`, then the child object is ready. `super.description()` reuses the parent behavior; output from printing it is `Card for Mina (premium)`.

**Use it:** `this` for clear field assignment/chained construction; `super` to initialize or deliberately reuse parent behavior. **Mistakes:** using `this` in a static method (there is no current object); putting `super(...)` after another constructor statement; assuming `super` makes a separate parent object. It does not. **Interview:** *Can a constructor use both `this(...)` and `super(...)`?* Not directly: either call must be first, so constructor chaining eventually reaches a parent constructor.

## 4. Encapsulation and access modifiers

**Encapsulation** keeps an object's data and the rules for changing it together. Often fields are `private`, and public methods allow only valid operations. It is like an ATM: a customer uses deposit/withdraw controls rather than reaching inside the machine and editing its cash counter.

```text
caller --> deposit(50) --> [validate amount; update private balance]
caller <-- getBalance() <-- [read-only result]
                    no direct access to balance
```

```java
class SafeAccount {
    private double balance;

    SafeAccount(double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative");
        }
        balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

The `private` field prevents callers from setting an arbitrary value. The constructor guards initial state. `deposit` checks each requested change before updating it. `getBalance` offers read-only access. Starting with 10 and depositing 5 gives output `15.0`.

### Access modifier table

| Modifier | Same class | Same package | Subclass in another package | Other code |
|---|---:|---:|---:|---:|
| `private` | Yes | No | No | No |
| package-private (no keyword) | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes, subject to subclass access rules | No |
| `public` | Yes | Yes | Yes | Yes |

**Use it:** Protect invariants, such as nonnegative balances or valid account states. **Mistakes:** making every field public; assuming getters/setters automatically provide good encapsulation; adding setters that allow invalid values. **Interview:** *Does encapsulation mean private fields only?* No; it means controlling access to state and behavior. Private fields are a common technique.

## 5. Inheritance and IS-A

**Inheritance** lets a more specific class reuse and specialize a more general class. It represents an **IS-A** relationship: a salaried employee *is an* employee. Java classes use `extends` for one direct superclass.

```text
              Employee
             /        \
    SalariedEmployee  HourlyEmployee
```

```java
class Employee {
    private final String name;

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class SalariedEmployee extends Employee {
    private final double monthlyPay;

    SalariedEmployee(String name, double monthlyPay) {
        super(name);
        this.monthlyPay = monthlyPay;
    }

    double calculatePay() {
        return monthlyPay;
    }
}
```

`extends Employee` makes `SalariedEmployee` a subtype. `super(name)` initializes the inherited portion. The child adds its own monthly-pay state and calculation. A `SalariedEmployee` can be used where an `Employee` is expected.

**Use it:** Share genuinely common behavior across a type hierarchy. **Mistakes:** inheriting only to reuse a few lines; creating deep, fragile hierarchies; treating “has a” as “is a.” Prefer composition when the relationship is ownership/use rather than type. **Interview:** *How many classes can a Java class extend?* One direct class. It may implement multiple interfaces.

## 6. Overloading, overriding, and polymorphism

**Polymorphism** means “one common operation, different suitable behavior.” Think of one person acting as a student in class and a customer in a shop: the context determines the role. In Java, a common parent/interface reference can point to different implementing objects.

### Overloading versus overriding

| | Overloading | Overriding |
|---|---|---|
| What changes? | Same method name, different parameter list | Child supplies a new implementation of inherited instance method |
| Decision is mainly based on | Argument types/count at compile time | Actual object type at runtime |
| Inheritance required? | No | Yes (class or interface implementation) |
| Return type alone enough to distinguish? | No | Must be compatible with parent return type |
| Typical purpose | Convenient variants | Specialized behavior |

```java
class MessagePrinter {
    void print(String message) {
        System.out.println(message);
    }

    void print(String message, int copies) {   // overloaded
        for (int i = 0; i < copies; i++) {
            System.out.println(message);
        }
    }
}

class Shape {
    void draw() {
        System.out.println("Generic shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {                              // overridden
        System.out.println("Circle");
    }
}
```

`print("Hi")` selects the one-argument overload; `print("Hi", 2)` selects the two-argument overload. `@Override` asks the compiler to check that `Circle.draw` really overrides a parent method.

### Compile-time and runtime polymorphism

| | Compile-time (static binding) | Runtime (dynamic binding) |
|---|---|---|
| Common example | Overloading | Overriding |
| Selection | Compiler uses declared method signatures and arguments | JVM chooses overridden instance method from actual object |
| Small example | `print("Hi", 2)` | `Shape s = new Circle(); s.draw();` |
| Output in example | Prints `Hi` twice | Prints `Circle` |

```java
Shape shape = new Circle();  // declared/reference type: Shape; actual object: Circle
shape.draw();                // runtime dispatch calls Circle.draw()
```

This lookup is **dynamic method dispatch**. The compiler first checks that `Shape` declares `draw`, so the call is allowed. At runtime, the object is a `Circle`, so its override runs. Fields and static methods are not dynamically overridden in the same way: field access and static method selection depend on the reference/class context.

**Use it:** Choose behavior through a shared contract, such as many payment methods implementing `pay`. **Mistakes:** overloading by return type only; changing parameter types and expecting an override; confusing a reference's declared type with its object's runtime type; calling a child-only method through a parent reference without casting. **Interview:** *What is dynamic dispatch?* Runtime selection of an overridden instance method using the actual object's class.

## 7. Abstraction, abstract classes, and interfaces

**Abstraction** shows the useful “what” and hides unnecessary “how.” When driving, you use steering and pedals without needing to know the engine's internal cycle.

```text
Driver --> start(), accelerate() --> [Car hides engine details]
```

An **abstract class** is a partially defined parent that cannot be instantiated directly. It can contain fields, constructors, concrete methods, and abstract methods. An **interface** is a contract a class agrees to implement; a class can implement multiple interfaces. Interfaces can also have `default`, `static`, and (since Java 9) private methods, but fields declared in interfaces are constants (`public static final`).

```java
abstract class Payment {
    private final String reference;

    Payment(String reference) {
        this.reference = reference;
    }

    String getReference() {
        return reference;
    }

    abstract void pay(double amount);
}

interface Refundable {
    void refund(double amount);
}

class CardPayment extends Payment implements Refundable {
    CardPayment(String reference) {
        super(reference);
    }

    @Override
    void pay(double amount) {
        System.out.println("Card charged " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Card refunded " + amount);
    }
}
```

`Payment` stores shared reference data and demands a `pay` implementation. `Refundable` declares another capability. `CardPayment` supplies both behaviors. Calling `pay(25)` prints `Card charged 25.0`.

| Abstract class | Interface |
|---|---|
| Can keep per-object instance state and constructors | No ordinary per-object instance fields or constructors |
| A class extends one class | A class can implement multiple interfaces |
| Good for closely related types sharing implementation/state | Good for a capability/contract across possibly unrelated types |
| Can mix abstract and concrete methods | Primarily a contract; may include default/static methods |

**Use it:** Abstract classes model a shared family; interfaces define capabilities such as `Runnable`, `Comparable`, or application-specific `Payable`. **Mistakes:** trying `new Payment(...)`; forgetting to implement required methods; choosing an interface vs abstract class by habit instead of shared state/contract needs. **Interview:** *Can an interface extend another interface?* Yes, including multiple interfaces. *Can an abstract class implement an interface without implementing every method?* Yes, if it remains abstract.

## 8. HAS-A: association, aggregation, composition

These are object relationships. **Association** means two objects know about or use each other. **Aggregation** is a weak whole-part relationship: the part can exist independently of the whole. **Composition** is stronger ownership: the whole creates/controls a part whose lifecycle belongs to it.

```text
Association:  Mentor ------> Employee
Aggregation:  Department o---- Employee (employee can exist elsewhere/independently)
Composition:  Car *---- Engine (engine belongs to the car in this model)
```

```java
class Engine {
    void start() {
        System.out.println("Engine started");
    }
}

class Car {
    private final Engine engine;

    Car() {
        engine = new Engine();       // car creates and owns its engine
    }

    void start() {
        engine.start();
    }
}
```

The `Car` contains an `Engine` (HAS-A) and constructs it internally, an example of composition in this simplified model. For aggregation, a `Department` might accept an `Employee` created elsewhere and keep a reference to it. Association can be as simple as a `Mentor` method receiving an `Employee`.

| Aggregation | Composition |
|---|---|
| Weak ownership; parts can be shared or survive the container | Strong ownership; part is created/managed as part of the whole |
| Example: team refers to existing employees | Example: order owns its line-item objects |
| Often passed in from outside | Often constructed inside, though lifecycle is the key idea |

**Use it:** Model how objects collaborate. Composition is often more flexible than inheritance because behavior can be assembled from collaborators. **Mistakes:** assuming Java keywords encode aggregation/composition (they do not); claiming every field is composition; ignoring actual lifecycle/ownership. These are design descriptions, not special Java syntax. **Interview:** *What is HAS-A?* One object contains or uses another object; *How does it differ from IS-A?* IS-A is subtype inheritance, HAS-A is a relationship to a collaborator.

## 9. `static`, `final`, and `Object`

`static` means a member belongs to the class itself, not separately to every object. `final` restricts reassignment/extension/overriding depending on where it is used. Every Java class ultimately inherits from `Object` unless it already extends another class.

```text
Employee class: employeeCount (one shared counter)
  employee A: name, id
  employee B: name, id
```

```java
class Employee {
    private static int count = 0;
    private final int id;

    Employee(int id) {
        this.id = id;
        count++;
    }

    static int getCount() {
        return count;
    }

    final int getId() {
        return id;
    }
}
```

Each constructor increments the shared `count`; `id` is assigned once and cannot be reassigned. `Employee.getCount()` is called on the class. A final method cannot be overridden; a final class cannot be extended. A `final` reference cannot point to a different object, but that does **not** make the referenced object's contents immutable.

`Object` supplies methods such as `toString()`, `equals(Object)`, and `hashCode()`. Override `toString` for readable output. Override `equals` and `hashCode` together when objects should compare by value, especially when used in hash-based collections. The default `equals` compares identity (whether it is the same object).

**Use it:** Static for class-wide constants/counters/factory helpers; final for values that must not be reassigned and behavior/classes that must not be extended; Object methods for consistent object representation and value semantics. **Mistakes:** using static for ordinary per-object data; assuming `final` makes an object immutable; overriding `equals` but not `hashCode`; comparing strings with `==` instead of `.equals`. **Interview:** *Can static methods be overridden?* No; they can be hidden by a static method in a child, but selection is not runtime dispatch.

## 10. Comparison: abstraction vs encapsulation

| Abstraction | Encapsulation |
|---|---|
| Focuses on which operations/details users need to see | Focuses on protecting an object's state and allowed changes |
| Example: `Vehicle.move()` contract | Example: private `balance` changed only by validated methods |
| Common tools: interfaces and abstract classes | Common tools: access modifiers and methods |
| Hides implementation complexity | Prevents uncontrolled access to data |

They work together: an interface may expose only `deposit`, while the implementation encapsulates and protects `balance`.

## 11. Practical programs: concepts working together

The following are design sketches; the companion Java file is the directly executable combined example.

### Employee management

```text
Employee (abstract)
  |-- SalariedEmployee
  |-- HourlyEmployee
Department o---- Employee
```

Use an abstract `Employee` for common identity and a `calculatePay()` contract. Salary and hourly subclasses override the calculation. A `Department` aggregates employee references. A list of `Employee` objects can call `calculatePay()` polymorphically. Encapsulation protects pay and identity fields.

### Banking

```text
BankAccount [private balance]
   | deposit(amount) -- validate positive -- update
   | withdraw(amount) -- validate funds -- update
```

Use a private balance, a constructor for initial state, and validated deposit/withdraw methods. In a larger application, separate account types may implement a common account interface; avoid allowing callers to assign balance directly. Real financial systems also require decimal-safe money types such as `BigDecimal`, transaction auditing, concurrency control, and persistence; a `double` is used only for the beginner demo.

### Vehicle management

```text
Vehicle interface: move()
    /            \
   Car          Bicycle
   *-- Engine
```

`Vehicle` lets clients request `move()` without knowing the concrete type. `Car` and `Bicycle` implement different movement behavior. `Car` composes an `Engine`. A `Vehicle[]` can contain both and invoke `move()` through runtime polymorphism.

## 12. Practice exercises

Try each exercise before looking at the solutions. The solutions are in the next section.

### Class, objects, constructors (beginner)

1. Create a `Book` class with a title and a method that prints it.
2. Create two `Book` objects with different titles and print both.
3. Add a no-argument constructor and a parameterized constructor to a `Student` class.

### Encapsulation and inheritance (beginner)

1. Create a `Temperature` class that stores Celsius privately and provides a getter.
2. Create `Person` and `Student extends Person`; initialize the parent name with `super`.
3. Add validation so a `BankAccount` rejects a negative deposit.

### Polymorphism and abstraction (beginner)

1. Overload `area` for a square and a rectangle.
2. Override `sound()` in `Dog` and `Cat` subclasses of `Animal`.
3. Create a `Payable` interface and implement it in `Invoice`.

### Intermediate coding

1. Create `Shape`, `Circle`, and `Rectangle`; store multiple shapes in a list and print each area using overriding.
2. Model a `Team` that aggregates existing `Player` objects, and a `House` that composes `Room` objects. Explain the lifecycle difference.

### Concept questions

1. Why should a field usually be private?
2. What is the difference between overloading and overriding?
3. When would you choose composition rather than inheritance?

## 13. Practice solutions with explanations

These compact solutions show the central idea; place each public class in its matching `.java` file if compiling separately.

### Beginner solutions

**1–2. Book and two objects**

```java
class Book {
    private final String title;
    Book(String title) { this.title = title; }
    void printTitle() { System.out.println(title); }
}

Book first = new Book("Java");
Book second = new Book("OOP");
first.printTitle();
second.printTitle();
```

Each `new Book(...)` creates independent state; output is `Java` then `OOP`.

**3. Constructor overload**

```java
class Student {
    private final String name;
    Student() { this("Unknown"); }
    Student(String name) { this.name = name; }
}
```

The no-argument constructor delegates to the parameterized one, keeping initialization in one place.

**4. Encapsulated temperature**

```java
class Temperature {
    private final double celsius;
    Temperature(double celsius) { this.celsius = celsius; }
    double getCelsius() { return celsius; }
}
```

Callers read the value through a method rather than accessing the field directly.

**5. Inheritance**

```java
class Person {
    private final String name;
    Person(String name) { this.name = name; }
    String getName() { return name; }
}
class Student extends Person {
    Student(String name) { super(name); }
}
```

`Student` is a `Person`; `super(name)` initializes the inherited part.

**6. Deposit validation**

```java
void deposit(double amount) {
    if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
    balance += amount;
}
```

Reject invalid input before modifying the balance.

**7. Overloaded area**

```java
double area(double side) { return side * side; }
double area(double width, double height) { return width * height; }
```

The compiler selects the method based on the number of arguments.

**8. Overridden sound**

```java
class Animal { void sound() { System.out.println("Some sound"); } }
class Dog extends Animal {
    @Override void sound() { System.out.println("Woof"); }
}
class Cat extends Animal {
    @Override void sound() { System.out.println("Meow"); }
}
```

Calling `sound()` through an `Animal` reference invokes the actual object's implementation.

**9. Interface**

```java
interface Payable { double amountDue(); }
class Invoice implements Payable {
    private final double total;
    Invoice(double total) { this.total = total; }
    @Override public double amountDue() { return total; }
}
```

`Invoice` promises to implement the interface method and can be used anywhere a `Payable` is expected.

### Intermediate solutions (outline)

**1. Polymorphic shapes:** declare `abstract class Shape { abstract double area(); }`, then override `area()` in `Circle` (`Math.PI * radius * radius`) and `Rectangle` (`width * height`). Iterate over `List<Shape>` and call `area()`. The runtime object's class selects the implementation.

**2. Relationships:** let `Team` accept a `Player` in `addPlayer(Player p)`; players can exist independently, so this models aggregation. Let `House` create and keep its own room objects in its constructor; in this model rooms are owned by the house, so this models composition. Java does not enforce these lifecycle rules; the design and ownership policy do.

### Concept answers

1. Private fields prevent arbitrary external changes; methods can validate changes and preserve valid object state.
2. Overloading uses the same method name with different parameter lists; overriding replaces inherited instance-method behavior in a subtype.
3. Prefer composition when one type uses another collaborator, when behavior should be replaceable, or when inheritance would claim a false IS-A relationship.

## 14. Common beginner mistakes: quick checklist

- A reference variable and its object are different things; `null` means a reference points to no object.
- Constructors have no return type, are not inherited, and are not overridden.
- Adding a constructor removes the compiler-generated default constructor.
- `private` members are not directly accessible in subclasses; use a suitable protected/public method when appropriate.
- Overloads need different parameter lists, not just different return types.
- Use `@Override` to catch accidental signature mistakes.
- A parent reference can point to a child object, but only methods available through the reference's declared type can be called without a cast.
- Do not use inheritance merely to share code; confirm the IS-A relationship.
- `==` compares object identity for references; `.equals()` can compare values.
- `final` references cannot be reassigned, but the referenced object may still be mutable.
- Keep examples small; introduce interfaces and composition when they solve an actual design need.

## 15. Interview quick revision

| Question | Short answer |
|---|---|
| What are the four commonly named OOP pillars? | Abstraction, encapsulation, inheritance, polymorphism |
| Class vs object? | Type/blueprint vs a particular instance |
| What does `new` do? | Creates an object and invokes a constructor |
| What is a default constructor? | Compiler-provided no-argument constructor only when none is declared |
| `this` vs `super`? | Current object vs parent-class part |
| Can Java extend multiple classes? | No; a class has one direct superclass |
| Can Java implement multiple interfaces? | Yes |
| What is method overloading? | Same method name, different parameter lists |
| What is method overriding? | A subtype provides a compatible implementation of an inherited instance method |
| Compile-time vs runtime polymorphism? | Overload selection at compile time vs override selection at runtime |
| Abstract class vs interface? | Shared state/implementation base vs implementable contract/capability |
| IS-A vs HAS-A? | Subtype relationship vs uses/contains relationship |
| Aggregation vs composition? | Weaker independent part vs strongly owned part |
| Why override `equals` and `hashCode` together? | Equal objects must produce compatible hash codes for hash collections |

## 16. Mind map and roadmap

```text
Java OOPS
├── Class -> blueprint
│   ├── fields (state)
│   ├── methods (behavior)
│   └── constructors -> initialize object
├── Object -> instance; reference points to it
├── Encapsulation -> protect state with access rules
├── Abstraction -> expose essential contract
│   ├── abstract class
│   └── interface
├── Inheritance -> IS-A; extends one class
│   └── super / overriding
├── Polymorphism -> one contract, different behavior
│   ├── overloading (compile time)
│   └── overriding + dynamic dispatch (runtime)
└── Relationships
    ├── association
    ├── aggregation (independent part)
    └── composition (owned part)
```

**Suggested study path:** (1) write classes and create several objects; (2) add constructors and trace `this`; (3) make fields private and validate state; (4) practice IS-A and `super`; (5) overload then override methods; (6) use abstract classes and interfaces; (7) test runtime dispatch using parent/interface references; (8) model HAS-A with composition; (9) practice the employee, banking, and vehicle examples; (10) explain tradeoffs aloud and solve exercises without looking.

To run the companion demonstration from a terminal in the project root:

```text
mvn -DskipTests test-compile
java -cp target/test-classes com.selenium.pack5.Java2_OOPS
```

It prints labeled examples of object state, a bank account, employee pay implementations, vehicle polymorphism/composition, aggregation, and association.
