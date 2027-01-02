/*
    10. Electricity bill ⚡
    Input: units (int), senior citizen y/n (char)
    Rules: the first 100 units cost Rs. 8 each, and units above 100 cost Rs. 10 each. Senior citizens get 5% off.
    Test: 150, n → 1300.0 and 150, y → 1235.0
*/


public class Problem10
{
    int unit = 150;
    char seniorCitizen = 'y';
    double totalBill;


    void calculateElectricityBill(){

        if(unit <= 100 ){
            totalBill = (unit*8);
        } else {
            totalBill = (100*8)+(unit-100)*10;
        }

        if(seniorCitizen == 'y' || seniorCitizen == 'Y'){
            totalBill -= totalBill*0.05;
        }
        System.out.println("Total Cost: " + totalBill);
    }
}