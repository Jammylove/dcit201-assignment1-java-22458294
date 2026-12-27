# DCIT 201 Assignment 1

Name: Jamila Ewusi
Index Number: 22458294
Repository:github.com/Jammylove/dcit201-assignment1-java-22458294 

## Questions
- q1-encapsulation: MoMoWallet
- q2-inheritance: Vehicle hierarchy
- q3-polymorphism: Payroll system
- q4-abstraction: Notification system

## How to Run
Open a terminal in each question folder, then compile and run the test file.

Q1:
javac *.java
java MoMoWalletTest

Q2:
javac *.java
java VehicleTest

Q3:
javac *.java
java PayrollTest

Q4:
javac *.java
java NotificationTest

## Output

### Q1 Output
Deposit successful. New balance: GHc 600.00
Withdrawal successful. New balance: GHc 450.00
Withdrawal failed: incorrect PIN.
Withdrawal failed: insufficient balance.
Balance enquiry failed: incorrect PIN.
Balance: GHc 450.00

### Q2 Output
Vehicle details are printed for Car, Motorbike, Bus and Taxi, including registration number, brand, model, year, number of doors or wheels, seating capacity, licence plate and fare where applicable.

### Q3 Output
Each employee prints their name, role and monthly pay. The FullTimeEmployee, PartTimeEmployee, CommissionEmployee and Intern each print their correct role and pay, and the total monthly payroll is printed.

### Q4 Output
Email, SMS and Push notifications are sent. The EmailNotification and PushNotification are scheduled for a later time, and the total notifications sent is printed.

## Q1: Encapsulation
There is no setBalance() because the balance should only change through deposit() and withdraw(), which check that the amount is positive, the PIN is correct and there is enough money. There is no getPin() because the PIN is secret and no outside code should be able to read it. If balance were public, any code could change it directly, for example wallet.balance = 1000000, or set it to a negative value, without any checks. That would break the rules of the wallet.

## Q2: Inheritance

Vehicle
|-- Car
|   |-- Taxi
|-- Motorbike
|-- Bus

When I added a getRegistrationNumber() method to Taxi and tried to compile, I got this error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle; overridden method is final. This happens because getRegistrationNumber() is marked final in Vehicle, and a final method cannot be overridden by a subclass. I removed the method from Taxi after recording the error.

## Q3: Polymorphism
Compile-time polymorphism is method overloading. In my code, calculatePay() is overloaded in PartTimeEmployee: one version takes no argument and one takes overtimeHours, and Java chooses which one to call at compile time based on the arguments. Run-time polymorphism is method overriding. Each subclass overrides calculatePay() and getRole(), and Java decides at run time which version to call based on the actual object. Each employee prints the correct role even though the array is Employee[] because the objects in the array are really FullTimeEmployee, PartTimeEmployee, CommissionEmployee and Intern objects, so their own overridden getRole() methods are called. This is dynamic method dispatch.

## Q4: Abstraction
When I tried to write new Notification("Hello"), I got this error: Notification is abstract; cannot be instantiated. This happens because Notification is an abstract class with an abstract send() method, so it is incomplete and cannot be used to create an object directly. Only a subclass like EmailNotification that implements send() can be created. Notification is an abstract class because Email, SMS and Push notifications share common fields and code, like message, recipient and getSummary(), which they inherit. Schedulable is an interface because scheduling is a capability that only some notifications have, and a class can implement an interface in addition to extending a class. Java does not allow extending two classes, but it allows implementing interfaces.

## AI Use
I used Meta AI to help me understand the concepts, debug errors, and format this README. I read through the code and explanations to make sure I understood them.
