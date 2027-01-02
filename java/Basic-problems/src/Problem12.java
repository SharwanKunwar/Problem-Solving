/*
    12. ATM withdrawal 🏧
    Input: balance (double), amount (int)
    Rules: the amount must be a multiple of 500, and at least Rs. 500 must stay in the account.

    Test: 5000, 2000 → 3000.0, 5000, 4800 → Invalid amount, 5000, 5000 → Insufficient balance
*/

public class Problem12
{
    double balance = 5000;
    int amount = 2000;

    void withdrawal()
    {
        if(balance <= 0 || amount <= 0 || amount%500 != 0){
            System.out.println("Invalid amount");
            return;
        }else if(balance-amount < 500){
            System.out.println("Insufficient balance");
            return;
        }

        balance -= amount;
        System.out.println("You have " + balance + " left.");
    }
}
