# DCIT 201 Assignment 1 – Java OOP Principles

**Student:** Khadijatu Joanita Alhassan  
**Student ID:** 22450799  
**GitHub username:** Joanitaaa  
**Repository:** https://github.com/Joanitaaa/dcit201-assignment1-java-22450799

This repository contains the four questions for DCIT 201 Assignment 1. Each question is independent and has its own folder.

## How to run

Use Java 16 or later (Question 3 and Question 4 use pattern matching for `instanceof`).

From a terminal, change into the relevant question folder and run:

| Question | Commands |
|---|---|
| Q1 – Encapsulation | `javac *.java` then `java WalletTest` |
| Q2 – Inheritance | `javac *.java` then `java VehicleTest` |
| Q3 – Polymorphism | `javac *.java` then `java PayrollTest` |
| Q4 – Abstraction | `javac *.java` then `java NotificationTest` |

## Question 1 – Encapsulation

The `balance` and `pin` fields are private so outside code cannot read or change them directly. There is no `setBalance()` because changing the balance must pass through `deposit()`, `withdraw()` or `transfer()`, where the rules are checked. There is no `getPin()` because revealing a PIN would expose a security credential. If `balance` were public, any code could set it to a negative amount, create money, or change it without recording a transaction or enforcing the daily withdrawal limit.

## Question 2 – Inheritance

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so it cannot be overridden in `Taxi`. Attempting to add this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "Taxi registration";
}
```

produces a compiler error similar to:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

This protects the registration-number implementation from being changed by subclasses.

## Question 3 – Polymorphism

**Compile-time polymorphism:** The two overloaded `calculateBonus()` methods in `Payroll` have the same name but different parameter lists. The compiler selects the appropriate overload based on the arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` are overridden in subclasses. When an `Employee[]` reference points to a subclass object, Java selects the overridden method belonging to the actual object at run time. Therefore, each employee prints the correct role and pay.

`describe()` uses pattern matching with `instanceof` to access subclass-specific information safely.

## Question 4 – Abstraction

Trying to write `new Notification("person", "message")` in `main` causes a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because it represents the shared state and behaviour of all notification types, while leaving channel-specific methods for subclasses to implement. `Schedulable` is an interface because it describes an optional capability: SMS and email can be scheduled, while push notifications in this assignment cannot.

## Test outputs

The output below is produced by running each test program. Small differences in formatting may occur between Java versions.

### Question 1 – WalletTest

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdrawal above balance: false
Daily limit exceeded: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
\nFinal wallets:
Khadijatu Joanita Alhassan (024****567): GHS 2500.00
Ama Mensah (055****543): GHS 1000.00
```

### Question 2 – VehicleTest

Compilation failed:
```text
VehicleTest.java:6: error: constructor Taxi in class Taxi cannot be applied to given types;
            new Taxi("GW-5678-25", 4, 10.00, true),
            ^
  required: String,double,boolean
  found:    String,int,double,boolean
  reason: actual and formal argument lists differ in length
1 error

```

### Question 3 – PayrollTest

```text
ID: ST001 | Name: Kojo Mensah | Role: Salaried | Pay: GHS 5000.00
Kojo Mensah is on a fixed amount.
ID: ST002 | Name: Akosua Boateng | Role: Hourly | Pay: GHS 5250.00
Akosua Boateng worked 170.0 hours.
ID: ST003 | Name: Yaw Asare | Role: Commission | Pay: GHS 2500.00
Yaw Asare made sales of GHS 10000.00.
ID: ST004 | Name: Joanita Alhassan | Role: Intern | Pay: GHS 1200.00
Joanita Alhassan is on a fixed amount.
Total payroll: GHS 13950.00
10% bonus for first employee: GHS 500.00
15% bonus for first employee: GHS 750.00
```

### Question 4 – NotificationTest

```text
SMS to 0241234567: This is a long SMS message tha... | Cost: GHS 0.05
Email to joanita@example.com: Your registration is confirmed... | Cost: GHS 0.00
Push notification to tok_123456789: You have a new update. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS.
Total cost of valid notifications: GHS 0.05
\nScheduling valid schedulable notifications:
SMS scheduled for 2026-12-28 09:00 to 0241234567
Email scheduled for 2026-12-28 09:00 to joanita@example.com
```

## AI tool disclosure

AI assistance was used to help draft and review the Java implementation, test programs, and README explanations. The student should read, run, understand, and be prepared to explain every line before submission, and should make any changes needed to reflect their own understanding.

## GitHub and Sakai submission checklist

1. Create a **public** repository named `dcit201-assignment1-java-22450799` under the GitHub account `Joanitaaa`.
2. Copy the contents of this folder into that repository.
3. Make at least five meaningful commits as the work is added. Do not create fake or backdated commits.
4. Push the repository to GitHub and check it in a private/incognito browser window.
5. On GitHub, select **Code → Download ZIP**.
6. Check that the ZIP contains `README.md` and all four question folders, then upload that ZIP to Sakai.

Suggested commit sequence:
- `Initialise DCIT 201 assignment structure`
- `Q1: implement encapsulated MoMo wallet`
- `Q2: add vehicle inheritance and fare calculations`
- `Q3: implement polymorphic employee payroll`
- `Q4: add abstract notification service`
- `Add README explanations and test outputs`

## Important implementation notes

- The assignment gives exact class and method names but does not specify every subclass constructor signature. The constructor signatures used here are reasonable choices and are shown in each test program.
- Q1 transfer uses the wallet's `withdraw()` and the receiver's `deposit()` as required. Each wallet records the successful operation on its own transaction count.
- The Q4 email validation follows the assignment's stated minimum rule: an `@` and a dot somewhere after it.
