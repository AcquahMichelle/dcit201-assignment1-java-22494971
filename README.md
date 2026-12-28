# dcit201-assignment1-java-22494971
# DCIT 201 Assignment 1 (Java)

Name: Michelle Acquah Oforiwa
Student ID: 22494971
Repository: PAhttps://github.com/AcquahMichelle/dcit201-assignment1-java-22494971STE_LINK_HERE

## Question 1

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Ama breaks daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

### Answer
There is no setBalance() because anyone could then set any balance and skip the rules. There is no getPin() because the PIN is secret; the class only needs to check a PIN that is typed in. If balance were public, other code could write `wallet.balance = 1000000;` or make it negative, with no checks and no transaction counted.

## Question 2

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared final in Vehicle, so no subclass may replace it.

## Question 3

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akua Owusu | Salaried | GHS 4000.00
S002 | Yaw Darko | Hourly | GHS 4375.00
S003 | Efua Asante | Commission | GHS 2750.00
S004 | Kojo Appiah | Intern | GHS 1200.00
Total payroll: GHS 12325.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 15000.00
Kojo Appiah is on a fixed amount
```

### Answer
Compile-time polymorphism: the two overloaded calculateBonus methods. The compiler picks one from the arguments.

Run-time polymorphism: calculatePay(), getRole() and toString() on the Employee[] array. Java picks the overridden method while the program runs.

Each employee prints the correct role because the array type is only the reference type. Each object is still its real class (for example Intern), so Java calls that class's method (dynamic binding).

## Question 4

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start Monday. (GHS 0.05)
Email to student@st.ug.edu.gh: Your results are ready to view... (GHS 0.00)
Push to tok_abc12345: Assignment due soon. (GHS 0.00)
FAILED: invalid SMS recipient 12345
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-10 09:00
SMS to 0209876543 scheduled for 2027-01-10 09:00
```

### new Notification(...) in main

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

Notification is abstract: some of its methods have no bodies, so an object of it would be incomplete.

### Abstract class and interface
Notification is an abstract class because all channels share fields, a constructor and send(). Schedulable is an interface because only SMS and email have that ability. A class can extend only one class but can also implement interfaces.


