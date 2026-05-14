package service;

public class Ticket {

    public static void printTicket(int id, String name, String coach, String status) {

        System.out.println("\n------ TICKET ------");
        System.out.println("Passenger ID : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Coach Type   : " + coach);
        System.out.println("Status       : " + status);
        System.out.println("--------------------\n");
    }
}