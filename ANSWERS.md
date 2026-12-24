# Day 8 Test: Aishwarya Bura
## Q1. Same word, same object?
**Prediction:** `true, false, true`
**Reason:** Java stores string literals in the String Constant Pool. Identical string literals can refer to the same object. However, `new String()` creates a separate object.
**Actual output:**
```text
true
false
true
```

**Right/Wrong, because:** The `==` operator compares references, whereas `equals()` compares string contents.

---

## Q2. The missing half

**Prediction:** `3.0`

**Reason:** Both operands are integers, so Java performs integer division. The decimal portion is discarded.

**Actual output:**
```text
3.0
```

**Right/Wrong, because:** Integer division happens before assigning the result to a double variable.

**Correct approach:**
```java
double average = (double) total / count;
```
Output: `3.5`

---

## Q3. Two labels, one object

**Prediction:** Both references show the updated balance.

**Reason:** Two reference variables can point to the same object. Changing the object through one reference affects what the other reference observes.

**Actual output:**
```text
500
500
```

**Right/Wrong, because:** Both references point to the same Account object. This is called aliasing.

---

## Q4. Who speaks last?

**Prediction:** Finally executes before the method returns.

**Reason:** The `finally` block executes after the try/catch block, including when a return statement is encountered in normal execution.

**Actual output:**
```text
A
C
1
```

**Right/Wrong, because:** The finally block executes before control returns to the calling method.

---

## Q5. The exception climbs

**Prediction:** The exception propagates to main.

**Reason:** If a method cannot handle an exception, Java passes it to its calling method. This is called exception propagation.

**Actual output:**
```text
L2 start
L3 start
Caught in main
Done
```

**Right/Wrong, because:** The exception travels through the call stack until a matching catch block handles it.

---

## Q6. Checked or unchecked?

**a. Checked exception**

**Reason:** Checked exceptions must be handled using try-catch or declared using throws.

**b. Unchecked exception**

**Reason:** Unchecked exceptions do not need to be handled or declared at compile time.

**c. Checked exception**

**Reason:** The compiler requires checked exceptions to be handled or declared.

**d. Unchecked exception**

**Reason:** Unchecked exceptions are generally subclasses of RuntimeException.

**Examples:**
- Checked: IOException, SQLException.
- Unchecked: ArithmeticException, NullPointerException.

---

## Q7. The label decides

**Prediction:** Compilation error when calling a method that exists only in Dog through an Animal reference.

**Reason:** The reference type determines which methods can be accessed at compile time. The actual object type determines which overridden method executes at runtime.

**Actual output:**
```text
Compilation error
```

**Right/Wrong, because:** An Animal reference cannot directly access a method defined only in Dog. However, overridden methods use runtime polymorphism.

**Example:**
```java
Animal a = new Dog();
a.sound();
```

Output (if Dog overrides sound):
```text
Woof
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