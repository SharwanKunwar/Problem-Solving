public class Problem02
{
    int a = 4, b = 2, temp;

    void before_swap(){
        System.out.println("Before swap a = "+a+" b = "+b);
    }
    void after_swap(){
        temp = a;
        a = b;
        b = temp;
        System.out.println("After swap a = "+a+" b = "+b);
    }
}
