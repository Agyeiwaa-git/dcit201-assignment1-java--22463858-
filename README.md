# dcit201-assignment1-java--22463858-

This repository will contain the files and folders from the DCIT201 assignments 1 and 2, given on sakai.

https://github.com/Agyeiwaa-git/dcit201-assignment1-java--22463858-

NAME: OSEI LUKEISHIA AGYEIWAA ID: 22463858.

Q1-Encapsulation.MomoWallet

/Q1/Why there is no setBalance()
The balance should only change for a real reason: a deposit, a withdrawal or a transfer. Those methods check the rules and count the transaction. A setBalance() would let any code set any amount, skipping the PIN check, the daily limit and the transaction count.

//Why there is no getPin()
The PIN is a secret. Outside code never needs to read it. It only needs to pass in a PIN, and the wallet checks whether it matches. A getPin() would let any part of the program read the PIN and use it to withdraw money.

//What could go wrong if balance were public
Any code could write wallet.balance = 1000000; or wallet.balance = -200;. That could create money from nothing, leave a negative balance, or bypass the PIN and daily limit. The records would no longer match the money, and it would be hard to find which code made the change.

//Limitations
withdrawnToday never resets, because the task gives no rule for starting a new day.
double is used as the task's method signatures require. A real money system would use BigDecimal or whole pesewas.

OUTPUT
Valid deposit:
Deposit successful. Balance: GHS 4000.0

Invalid deposit:
Deposit failed: Amount must be greater than 0

Wrong PIN withdrawal:
Withdrawal failed: Incorrect pin

Successful withdrawal:
Withdrawal successful. Balance: GHS 3000.0

Transfer:
Transfer successful.
Sender balance: GHS 2500.0
Receiver balance: GHS 500.0

Withdrawal above balance:
Withdrawal failed: Insufficient balance

Daily limit test:
Withdrawal failed: Daily withdrawal limit exceeded

PIN change:
PIN changed successfully.
Withdrawal using new PIN successful.

Invalid phone number test:
Wallet creation failed: Phone number must be 10 digits starting with 0 and pin must be 4 characters.

Final wallet details:
Ama Mensah (024\***\*567): GHS 6000.00
Kojo Mensah (020\*\***321): GHS 500.00

//Q2-inheritance

Diagram
Vehicle
|

---

| | | |
Taxi Trotro IntercityBus VipBus
Error Message :
Cannot override the final method from Vehicle.
The `getRegistrationNumber()` method cannot be overridden in the `Taxi` class because it is declared as `final` in the parent `Vehicle` class. In Java, a final method can be inherited by subclasses, but it cannot be overridden. This ensures that all vehicle subclasses use the original implementation of the method from the `Vehicle` class.
OUTPUT

Reg: GT-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: AM-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: AJ-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 82.50

//Q3-polymorphism

Compile-time polymorphism is shown in the `Payroll` class through method overloading. The two `calculateBonus()` methods have the same name but different parameters. One calculates 10% of an employee's pay, while the other calculates a bonus based on a percentage provided. Java determines which method to call based on the arguments passed.

Run-time polymorphism is shown through method overriding in the employee subclasses. `HourlyEmployee`, `CommissionEmployee`, and `Intern` override methods inherited from the `Employee` class, such as `calculatePay()` and `getRole()`.

Each employee prints the correct role even though the array type is `Employee[]` because of run-time polymorphism. Java checks the actual object type at runtime and calls the overridden `getRole()` method belonging to that object. For example, an `HourlyEmployee` returns "Hourly", while an `Intern` returns "Intern". This allows different employee objects to be stored in one array while maintaining their individual behaviours.

OUTPUT

========== EMPLOYEE DETAILS ==========
ID: EMP001 | Name: Luke | Role: Salaried | Pay: GHS 3000.00
ID: EMP002 | Name: Agyeiwaa | Role: Hourly | Pay: GHS 3800.00
ID: EMP003 | Name: David | Role: Commission | Pay: GHS 2500.00
ID: EMP004 | Name: Eugenia | Role: Intern | Pay: GHS 1200.00

========== TOTAL PAYROLL ==========
Total Payroll: GHS 10500.00

========== EMPLOYEE BONUSES ==========
Luke Bonus (10%): GHS 300.00
Luke Bonus (20%): GHS 600.00
Agyeiwaa Bonus (10%): GHS 380.00
Agyeiwaa Bonus (20%): GHS 760.00
David Bonus (10%): GHS 250.00
David Bonus (20%): GHS 500.00
Eugenia Bonus (10%): GHS 120.00
Eugenia Bonus (20%): GHS 240.00

========== EMPLOYEE DESCRIPTIONS ==========
Salaried employee receives a fixed monthly salary.
Hourly employee worked 180.0 hours.
Commission employee made sales of GHS 10000.0.
Intern receives a fixed stipend of GHS 1200.

//Q4-abstraction

1. What happens when I try `new Notification(...)` in main?

When I try to create an object directly from the `Notification` class using `new Notification(...)`, the compiler produces an error because `Notification` is an abstract class.

The compiler reports that an abstract class cannot be instantiated.

This happens because the `Notification` class contains abstract methods that must be implemented by its subclasses. Therefore, I cannot create a direct object of `Notification`. Instead, I create objects of its subclasses, such as `SmsNotification`, `EmailNotification` and `PushNotification`.

2. Why is Notification an abstract class?

`Notification` is an abstract class because it represents the general idea of a notification rather than a specific notification type.

It contains common attributes such as `recipient` and `message`, a constructor, getters and the `send()` method. It also declares abstract methods such as `getChannel()`, `isValidRecipient()` and `getCost()`.

The subclasses provide their own implementations of these methods depending on the type of notification.

3. Why is Schedulable an interface?

`Schedulable` is an interface because it defines a capability that certain notification types can have.

It declares the `schedule(String dateTime)` method, which is implemented by `SmsNotification` and `EmailNotification`.

`PushNotification` does not implement this interface because it is not required to support scheduling.

Using an interface allows different classes to share the scheduling capability without forcing every notification type to have it.

OUTPUT

SENDING NOTIFICATIONS
SMS notification sent to 0246180643: Your registration was successf... | Cost: GHS 0.10
Email notification sent to agyeiwaalukeishia@gmail.com: Your examination timetable is ... | Cost: GHS 0.00
Push notification sent to tok_123456789: You have a new notification. | Cost: GHS 0.00
Notification failed: Invalid recipient.

Total notification cost: GHS 0.10

SCHEDULING NOTIFICATIONS
SMS scheduled for 2026-12-28 09:00
Email scheduled for 2026-12-28 09:00

//How to Run Each Question

Open the folder for the question you want to run in the terminal.

Compile the Java files using:

`javac *.java`

Then run the appropriate main class:

- Question 1: `java WalletTest`
- Question 2: `java VehicleTest`
- Question 3: `java PayrollTest`
- Question 4: `java NotificationTest`

//AI Usage Statement

I used ChatGPT to assist me while working on this assignment, mainly to understand concepts I found challenging, clarify how certain parts of the code worked, and help me identify and fix errors. I also used it as a learning guide when I was unsure how to approach certain tasks. I made sure to go through the code, understand what it does, and test the programs myself.
