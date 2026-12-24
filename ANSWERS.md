# Day 8 Test – Answers

**Name:** Aishwarya Bura

## Part 1 – Predict the Output

### Q1. Same word, same object?

**Prediction:** `true, false, true`

**Reason:** Java stores string literals in the String Constant Pool. Identical string literals can refer to the same object. However, `new String()` creates a separate object.

**Actual output:**
```text
true
false
true
```

**Right/Wrong, because:** The `==` operator compares object references, whereas `equals()` compares string contents.

---

### Q2. The missing half

**Prediction:** `3.0`

**Reason:** Both operands are integers, so Java performs integer division. The decimal portion is discarded before assigning the result to a double variable.

**Actual output:**
```text
3.0
```

**Right/Wrong, because:** Integer division happens before assignment. To obtain the decimal result, at least one operand must be converted to double.

**Correct approach:**
```java
double average = (double) total / count;
```

**Corrected output:**
```text
3.5
```

---

### Q3. Two labels, one object

**Prediction:** `500` and `500`

**Reason:** Two reference variables can point to the same object. Updating the object's balance through one reference is visible through the other reference. If one reference is later assigned a new object, it no longer points to the original object.

**Actual output:**
```text
500
500
```

**Right/Wrong, because:** The output demonstrates object references and aliasing. Both variables initially refer to the same Account object. The second output reflects the original object's balance after the reassignment in the given code.

---

### Q4. Who speaks last?

**Prediction:** The `finally` block executes before the method returns.

**Reason:** The `finally` block executes after the try/catch block, including when a return statement is encountered during normal execution.

**Actual output:**
```text
A
C
1
```

**Right/Wrong, because:** The `finally` block executes before control returns to the calling method.

---

### Q5. The exception climbs

**Prediction:** The exception propagates to `main`.

**Reason:** If a method cannot handle an exception, Java passes it to its calling method. This is called exception propagation.

**Actual output:**
```text
L2 start
L3 start
Caught in main
Done
```

**Right/Wrong, because:** The exception travels through the call stack until a matching catch block handles it. Statements after the exception in the affected methods are skipped.

---

### Q6. Checked or unchecked?

**a. Server does not respond**

A checked exception is appropriate when the application must explicitly handle a failure while communicating with an external server. The program can catch the exception and retry or display an error.

**b. Programmer passes null**

An unchecked exception such as `NullPointerException` is appropriate when code attempts to use a null reference unexpectedly. The programmer should validate the reference to prevent this problem.

**c. Train is full**

A checked exception can be used to represent an expected booking failure when the application requires the caller to handle the situation, such as informing the customer that no seats are available.

**d. Seat index 120 in a 100-seat array**

An unchecked exception such as `ArrayIndexOutOfBoundsException` occurs when the program accesses an invalid array index. Validate the index before accessing the array.

**Key difference:** Checked exceptions must be caught or declared using `throws`. Unchecked exceptions are subclasses of `RuntimeException` and do not require mandatory compile-time handling.

---

### Q7. The label decides

**Prediction:** The call `a.fetch()` causes a compilation error because `fetch()` is available in `Dog`, but not declared in `Animal`.

**Reason:** The reference type determines which methods can be accessed at compile time. The actual object type determines which overridden method executes at runtime.

**Original problematic statement:**
```java
Animal a = new Dog();
System.out.println(a.sound());
a.fetch();
```

The statement `a.fetch()` does not compile because the reference type is `Animal`.

**After commenting out `a.fetch()`, actual output:**
```text
Woof
```

**Safe way to call the Dog-specific method:**
```java
if (a instanceof Dog) {
    ((Dog) a).fetch();
}
```

**Additional output from the safe call:**
```text
Fetching!
```

**Right/Wrong, because:** Runtime polymorphism allows the overridden `Dog` implementation of `sound()` to execute. However, a method specific to `Dog` requires a suitable `Dog` reference or a safe cast.

---

## Part 2 – Programming Questions

### A1. Electricity Bill Calculation

The electricity bill is calculated using slab-wise rates:

- First 100 units: Free
- Next 100 units: Rs 2.25 per unit
- Next 200 units: Rs 4.50 per unit
- Above 400 units: Rs 6.00 per unit

**Expected output:**
```text
80 units -> Rs 0.0
150 units -> Rs 112.5
350 units -> Rs 900.0
500 units -> Rs 1725.0
-20 units -> Invalid reading
```

### A2. Marks Array Analysis

The program performs the following operations:

- Finds the highest mark.
- Finds the lowest mark.
- Calculates the average.
- Counts marks above the average.
- Finds the second-highest distinct mark.
- Reverses the array.

**Expected output:**
```text
Highest: 91
Lowest: 35
Average: 66.86
Above average: 4
Second highest: 88
Reversed: [77, 35, 88, 60, 91, 45, 72]
```

---

## Part 3 – Movie Ticket Booking System

The movie ticket booking system demonstrates object-oriented programming concepts.

### Concepts Used

1. Encapsulation – Private fields and public getter methods.
2. Inheritance – Ticket subclasses inherit from the abstract Ticket class.
3. Abstraction – Ticket defines abstract methods for price and type.
4. Polymorphism – Different ticket types provide their own implementations.
5. Interface – Discountable provides discount functionality.
6. Exception Handling – Checked and unchecked exceptions handle booking errors.
7. Arrays – A Ticket array stores booked seats.

### Ticket Prices

| Ticket Type | Price |
|---|---:|
| Regular | Rs 150 |
| Premium | Rs 250 |
| Recliner | Rs 400 |
| Student | Rs 120 |

Student tickets receive a 20% discount on the regular ticket price.

### Expected Output

```text
asha == ashaAgain: false
asha.equals(ashaAgain): true
Booked: Seat 1 | Regular | Rs 150.0 | Ravi
Seats left: 9
Booked: Seat 2 | Premium | Rs 250.0 | Asha
Seats left: 8
Booked: Seat 3 | Recliner | Rs 400.0 | Asha
Seats left: 7
Booked: Seat 4 | Student | Rs 120.0 | Meena
Seats left: 6
Booking failed: Seat 2 is already booked
Seats left: 6
Booking failed: Seat 15 does not exist
Seats left: 6
Total collection: Rs 920.0
Asha's tickets: 2
Invalid customer: Phone must have 10 digits
```

---

## Part 4 – Git and Version Control

### 1. Why use a separate branch?

A separate branch allows developers to work on new features or changes without directly affecting the main branch. It supports independent development, testing, reviewing, and merging of changes.

### 2. Git commit history

Command:
```powershell
git log --oneline
```

This command displays the commit history in a short format, showing commit IDs and commit messages.

### 3. Number of commits and commits shared with main

The number of commits can be checked using:

```powershell
git rev-list --count HEAD
```

To check commits on the current branch that are not yet in main:

```powershell
git log --oneline main..HEAD
```

---

## Key Concepts Learned

1. String Constant Pool and string comparison.
2. Integer division and type casting.
3. Object references and aliasing.
4. Try, catch and finally execution.
5. Exception propagation.
6. Checked and unchecked exceptions.
7. Runtime polymorphism and reference types.
8. Arrays and conditional statements.
9. Object-oriented programming principles.
10. Git branching, commits and version control.