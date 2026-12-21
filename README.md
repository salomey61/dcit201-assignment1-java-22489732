# DCIT201-assignment1-java-22489732

- **Full name:** SALOMEY APPIAH
- **Student ID:** 22489732
  https://github.com/salomey61/dcit201-assignment1-java-22489732

## How to run

Each question compiles and runs on its own:

```
cd q1-encapsulation
javac *.java
java WalletTest

cd q2-inheritance
javac *.java
java VehicleTest

cd q3-polymorphism
javac *.java
java PayrollTest

cd q4-abstraction
javac *.java
java NotificationTest
```

Q3 uses pattern matching with `instanceof`, so it needs Java 16 or later.

## Output

### Q1: WalletTest

```
1. Valid deposit of 3000: true
2. Invalid deposit of -50: false
3. Withdraw 100 with wrong PIN: false
4. Withdraw 200 with correct PIN: true
5. Transfer 500 from Ama to Kofi: true
6. Withdraw 10000 (more than balance): false
7. Kofi withdraws 4000: true
   Kofi withdraws 1500 (over daily limit): false
8. Change PIN with wrong old PIN: false
   Change PIN correctly: true
   Withdraw with new PIN: true
9. Transfer to null: false
   Transfer to self: false
10. Invalid phone caught: Phone number must be 10 digits starting with 0
    Invalid PIN caught: PIN must be exactly 4 digits

Final wallets:
Ama Mensah (024****567): GHS 2200.00
Kofi Boateng (020****543): GHS 6500.00
```

### Q2: VehicleTest

```
Reg: GR-0001-24 | Capacity: 10
  Fare for 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 18.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 43.20
Reg: AS-4321-22 | Capacity: 60 | Company: STC
  Fare for 20 km: GHS 50.00
Reg: GW-9999-24 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 90.00
```

### Q3: PayrollTest

```
S001 | Ama Mensah | Salaried | GHS 4000.00
S002 | Kofi Boateng | Hourly | GHS 3500.00
S003 | Esi Owusu | Commission | GHS 2500.00
S004 | Yaw Darko | Intern | GHS 1200.00

Total payroll: GHS 11200.00
Default bonus (10%) for Ama Mensah: GHS 400.00
Bonus at 15% for Ama Mensah: GHS 600.00

Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 10000.00
Yaw Darko is on a fixed amount
```

### Q4: NotificationTest

```
[SMS] To: 0241234567 | Lectures resume on Monday. | Cost: GHS 0.05
[SMS] To: 0241234567 | Dear student, the end of semes... | Cost: GHS 0.10
FAILED: invalid recipient '12345' for SMS
[EMAIL] To: ama@ug.edu.gh | Your results are ready. | Cost: GHS 0.00
FAILED: invalid recipient 'not-an-email' for EMAIL
[PUSH] To: tok_abcdef123456 | New notice on the portal. | Cost: GHS 0.00
FAILED: invalid recipient 'tok_1' for PUSH

Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2026-01-15 09:00
SMS to 0241234567 scheduled for 2026-01-15 09:00
Email to ama@ug.edu.gh scheduled for 2026-01-15 09:00
```

## Answers

### Q1: Why no `setBalance()` and no `getPin()`?

There is no `setBalance()` because anyone could then give themselves any amount of money and skip the rules in `deposit()`, `withdraw()` and `transfer()`. There is no `getPin()` because the PIN is a secret. If other code could read it, it could be copied or leaked.

If `balance` were public, any class could write `wallet.balance = 1000000;` with no PIN check. It could also set a negative balance, ignore the daily limit, or change the balance without the transaction count going up. Keeping the fields private means every change goes through a method that checks the rules.

### Q2: Class hierarchy and the `final` method

```
Vehicle
 |-- Trotro
 |-- Taxi
 `-- IntercityBus
      `-- VipBus
```

I tried to override `getRegistrationNumber()` in a subclass of `Vehicle`. The compiler gave this error:

```
Taxi2.java:4: error: getRegistrationNumber() in Taxi2 cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```

(I used a test class called `Taxi2` so the real `Taxi` stays correct. The error is the same for `Taxi`.) The method is marked `final` in `Vehicle`, and a `final` method cannot be overridden. This makes sure the registration number is read the same way for every type of vehicle and no subclass can change it.

### Q3: Compile-time and run-time polymorphism

- **Compile-time polymorphism (overloading):** the two `calculateBonus` methods in `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler picks one by looking at the number of arguments.
- **Run-time polymorphism (overriding):** `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`. They are called through `Employee` references, for example in `toString()` and `totalPayroll()`. Java picks the version to run while the program is running.

Each employee prints the correct role because Java chooses the method from the actual object in memory, not from the type of the variable. The array is `Employee[]`, but each slot holds an `HourlyEmployee`, `Intern` and so on. When `getRole()` is called, Java runs the version that belongs to that real object. This is called dynamic method dispatch.

### Q4: Abstract class and interface

I tried to create a `Notification` object directly. The compiler gave this error:

```
Bad.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract and incomplete. `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies, so Java does not let us create an object from it. Only a subclass that fills in those methods can be created.

`Notification` is an abstract class because SMS, email and push are all kinds of notification. They share data (recipient and message) and shared code (`send()`), so a base class is the right place for them. `Schedulable` is an interface because it only describes an ability. Some notifications can be scheduled (SMS and email) and some cannot (push), and the ability could be given to classes that are not notifications at all. A class can implement many interfaces but extend only one class.

## AI statement

I used Zed's coding agent get guidance on structuring my Python programs for the four questions. I then reviewed, modified, and expanded the code to ensure it met the requirements and was written in a simple, beginner-friendly style. I created the files, ran the programs, and captured the output and any compiler errors myself. Throughout the process, I made sure to read and understand every line of code so I could accurately explain how it works in the lab.
