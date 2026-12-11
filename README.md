# OOP-Java-classwork
Projects and classwork

DISCUSSION QUESTIONS

1. Why should the account balance be private?

The balance should be private so that other classes cannot change it directly. This helps prevent mistakes or unauthorized changes. Instead, the balance can only be changed through methods such as `deposit()` and `withdraw()`.

2. Why should we not provide a `setBalance()` method?

A `setBalance()` method would allow someone to change the balance to any value they want. This could lead to incorrect account balances. Using `deposit()` and `withdraw()` is safer because these methods check whether a transaction is valid before updating the balance.

3. What is the difference between a constructor and a setter?

A constructor is used when an object is first created. It gives the object its initial values. A setter is used to change a particular value after the object has already been created.

4. Can two customers have the same account holder name but different account numbers?

Yes. Two customers can have the same name, but each account should have its own unique account number. The account number is what helps distinguish one account from another.

5. How does encapsulation help protect a bank account?

Encapsulation protects the account by keeping its data private and controlling how it can be accessed or changed. For example, the balance cannot be changed directly. It can only be updated through methods that check the transaction first.
