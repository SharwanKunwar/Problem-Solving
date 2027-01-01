/*
    7. Mirror code (reverse a number)
    A locker's unlock code is its 4-digit ID reversed. Ask the user for the code and check whether it is correct.

    Input: ID = 4821, code = 1284
    Output: Locker opened
 */

public class Problem07
{
    int id = 7971;
    int code = 1787;

    void mirrorCode()
    {
        StringBuilder reversedId = new StringBuilder();
        while(id != 0){
            int temp = id%10;
            reversedId.append(temp);
            id = id/10;
        }
        int result =  Integer.parseInt(reversedId.toString());

        if(result == code){
            System.out.println("Lock is opened.");
        }else{
            System.out.println("Lock is not opened.");
        }
    }

}
