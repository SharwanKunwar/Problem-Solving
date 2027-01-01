import java.util.Scanner;

/*
    2. Parking rule (even or odd)
    A parking area allows even-numbered vehicles on even dates and odd-numbered vehicles on odd dates.
    Take a vehicle number and a date, and decide whether it can park.

    Input: vehicle = 4527, date = 3
    Output: Parking allowed
 */
public class Problem05
{
    int vehicle;
    int date;

    public void takeInput()
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter vehicle number: ");
        this.vehicle = input.nextInt();
        System.out.print("Enter date: ");
        this.date = input.nextInt();
    }
    public void canPark()
    {
        if(vehicle%2 == 0 && date%2 == 0 || vehicle%2 != 0 && date%2 != 0){  // shorter form : vehicle%2 == date%2
            System.out.println("Parking Allowed.");
        }else{
            System.out.println("Parking Not Allowed.");
        }
    }
}
