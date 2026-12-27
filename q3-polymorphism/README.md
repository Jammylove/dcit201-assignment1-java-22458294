# Q3 Polymorphism

Compile-time polymorphism is decided by the compiler, for example method overloading where methods have the same name but different parameters.

Run-time polymorphism is decided while the program is running, for example method overriding. In my code, HourlyEmployee, CommissionEmployee and InternEmployee override getRole(), and HourlyEmployee and CommissionEmployee override calculatePay().

In Payroll.process(), the loop variable is type Employee, but e.calculatePay() calls the correct subclass version at run time depending on the actual object in the array. This is run-time polymorphism (dynamic dispatch).