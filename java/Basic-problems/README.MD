```
1. Store a student’s name, roll number, percentage, grade and pass status in suitable types, then print them.
2. Swap the values of two int variables using a third variable.
3. Convert 90 Celsius to Fahrenheit using F = C × 9 / 5 + 32.
```
```
4. Seat exchange (swapping)
Two students, Ram in seat 12 and Sita in seat 25, want to exchange seats. Swap the seat numbers without a third variable.
Output: Ram: 25, Sita: 12
```

```
5. Parking rule (even or odd)
A parking area allows even-numbered vehicles on even dates and odd-numbered vehicles on odd dates. Take a vehicle number and a date, and decide whether it can park.
Input: vehicle = 4527, date = 3
Output: Parking allowed
```

```
6. Highest bidder (largest of three)
Three people bid on a phone. Print the winner's name and bid. If the highest bids are equal, print Tie.
Input: A = 15000, B = 18500, C = 17000
Output: Winner: B, Rs. 18500
```

```
7. Mirror code (reverse a number)
A locker's unlock code is its 4-digit ID reversed. Ask the user for the code and check whether it is correct.
Input: ID = 4821, code = 1284
Output: Locker opened
```

```
8. Equal teams (prime check)
A coach wants to split players into equal teams, with at least 2 teams and at least 2 players in each. Decide whether it is possible.
Input: 13
Output: Not possible (13 is prime)
Input: 12
Output: Possible
```

```
9. Shop Billing System

## Question
Write a Java program that reads a purchase and prints the final bill.

## Input
Name (`String`), price (`double`), quantity (`int`), member `y/n` (`char`)


Hari
250
4
y


## Output

Hari, To pay: Rs. 900.0


## Rules
1. Price or quantity `0` or less: print `Invalid input`.
2. Total = price × quantity.
3. Member (`y` or `Y`) with total of 1000 or more: 10% off.
4. Non-member with total of 2000 or more: 5% off.
5. Below Rs. 500 after discount: add Rs. 100 delivery.
```

```
10. Electricity bill ⚡
    Input: units (int), senior citizen y/n (char)
    Rules: the first 100 units cost Rs. 8 each, and units above 100 cost Rs. 10 each. Senior citizens get 5% off.
    Test: 150, n → 1300.0 and 150, y → 1235.0
```

```
11. Movie ticket 🎬
    Input: age (int), number of tickets (int), student y/n (char)
    Rules: a ticket costs Rs. 300, and all tickets use the same age. Under 12, or 60 and above, pays half. Otherwise, students get 20% off.
    Test: 10, 3, n → 450.0 and 20, 2, y → 480.0
```

```
12. ATM withdrawal 🏧
    Input: balance (double), amount (int)
    Rules: the amount must be a multiple of 500, and at least Rs. 500 must stay in the account.
    Test: 5000, 2000 → 3000.0, 5000, 4800 → Invalid amount, 5000, 5000 → Insufficient balance
```

```
13. Exam result 📝
    Input: marks in three subjects (int), each from 0 to 100
    Rules: any mark below 40 means Fail. Otherwise, an average of 80 or more is Distinction, 60 or more is First Division, and anything lower is Pass.
    Test: 85, 90, 80 → Distinction and 90, 35, 80 → Fail

```


```
14. Taxi fare 🚕
    Input: distance in km (double), night ride y/n (char)
    Rules: the first 2 km cost Rs. 100 in total, then each extra km costs Rs. 50. Night rides cost 20% more.
    Test: 5, n → 250.0 and 5, y → 300.0
```