/*
    11. Movie ticket 🎬
    Input:  age (int), number of tickets (int), student y/n (char)
    Rules:  a ticket costs Rs. 300, and all tickets use the same age.
            Under 12, or 60 and above, pays half. Otherwise, students get 20% off.

    Test: 10, 3, n → 450.0 and 20, 2, y → 480.0
*/

public class Problem11
{
    int age = 10;
    int numberOfTickets = 3;
    char student = 'y';

    void finalCost()
    {
        double totalCost = numberOfTickets*300;

        if(age <= 0 || numberOfTickets <= 0) return;

        if(age < 12 || age >= 60){
            totalCost = totalCost/2;
        }else if(student == 'y' || student == 'Y'){
            totalCost -= totalCost*0.20;
        }
        System.out.println("Total Cost: "+totalCost);
    }
}
