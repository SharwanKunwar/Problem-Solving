/*
    9. Shop Billing System
    ## Question
    Write a Java program that reads a purchase and prints the final bill.

    ## Input
    Name (`String`), price (`double`), quantity (`int`), member `y/n` (`char`)

    Hari,250,4,y

    ## Output : Hari, To pay: Rs. 900.0

    ## Rules
    1. Price or quantity `0` or less: print `Invalid input`.
    2. Total = price × quantity.
    3. Member (`y` or `Y`) with total of 1000 or more: 10% off.
    4. Non-member with total of 2000 or more: 5% off.
    5. Below Rs. 500 after discount: add Rs. 100 delivery.
*/
public class Problem09
{
    String name = "Hari";
    double price = 250;
    int quantity = 4;
    char member = 'y';
    double total = price * quantity;
    double discount;

    void finalBill(){

        if(price <= 0 || quantity <= 0) {
            System.out.println("Invalid input");
            return;
        } else if((member == 'y' || member == 'Y') && total >= 1000){
            discount = total*0.10;
            total -= discount;
        }else if((member == 'n' || member == 'N') && total >= 2000){
            discount = total*0.05;
            total -= discount;
        }
        if(total < 500){
            total += 100;
        }


        System.out.println(name+", To pay : "+total);
    }

}
