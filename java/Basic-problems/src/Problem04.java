/*
    1. Seat exchange (swapping)
    Two students, Ram in seat 12 and Sita in seat 25, want to exchange seats.
    Swap the seat numbers without a third variable.

    Output: Ram: 25, Sita: 12
 */

public class Problem04
{
    int ram_seat_number = 12;
    int sita_seat_number = 25;

    public void swapSeats()
    {
        System.out.println("Before swap seats : Ram seat number = "+ram_seat_number+" And Sita seat number = "+sita_seat_number);
        ram_seat_number = ram_seat_number + sita_seat_number;
        sita_seat_number = ram_seat_number - sita_seat_number;
        ram_seat_number = ram_seat_number - sita_seat_number;
        System.out.println("After swap seats : Ram seat number = "+ram_seat_number+" And Sita seat number = "+sita_seat_number);
    }
}
