/*
    3. Highest bidder (largest of three)
    Three people bid on a phone. Print the winner's name and bid. If the highest bids are equal, print Tie.

    Input: A = 15000, B = 18500, C = 17000
    Output: Winner: B, Rs. 18500
 */

public class Problem06
{
    int a = 15000, b = 18500, c = 17000;


    void highestBidder()
    {
        if(a > b && a > c) {
            System.out.println("Highest bidder is A with bid value = " + a);
        }else if(b > a && b > c){
            System.out.println("Highest bidder is B with bid value = " + b);
        }else if(c > a && c > b){
            System.out.println("Highest bidder is C with bid value = " + c);
        }else{
            System.out.println("Tie !!!");
        }
    }
}
