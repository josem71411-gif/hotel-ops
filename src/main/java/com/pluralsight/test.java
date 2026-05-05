package com.pluralsight;

public class test {
    public static void main(String[] args) {

        //Testing room
        Room room1 = new Room(2, 150.00, false, false);
        System.out.println("Room 1");
        System.out.println("Avaliable: " + room1.isAvailable());
        System.out.println();

        Room room2 = new Room(1,100,true,false);
        System.out.println("ROOM 2");
        System.out.println("Available: "+ room2.isAvailable());
        System.out.println();

        Room room3 = new Room(2, 150.00, false, true);
        System.out.println("ROOM 3");
        System.out.println("Available: " +room3.isAvailable());
        System.out.println();

        Room room4 = new Room(3, 200.00, true, true);
        System.out.println("ROOM 4");
        System.out.println("Available: "+room4.isAvailable());
        System.out.println();

        //Testing Reservation

        Reservation reservation = new Reservation("King", 3, true);
        System.out.println("RESERVATION TEST");
        System.out.println("Room type: "+reservation.getRoomType());
        System.out.println("Price per night: $" + reservation.getPrice());
        System.out.println("Total: $" + reservation.getReservationTotal());


    }
}
