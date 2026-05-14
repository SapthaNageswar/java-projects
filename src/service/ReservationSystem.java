package service;

import model.*;

import java.util.Scanner;

public class ReservationSystem {

    Train train = new Train();
    Scanner sc = new Scanner(System.in);

    // BOOKING MODULE
    public void bookTicket() {

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.println("Coach Type (AC / NONAC / SEATER): ");
        String coach = sc.next().toUpperCase();

        Passenger p = new Passenger(name, coach);
        String result = "";

        switch (coach) {
            case "AC":
                result = train.ac.bookSeat(p);
                break;

            case "NONAC":
                result = train.nonAc.bookSeat(p);
                break;

            case "SEATER":
                result = train.seater.bookSeat(p);
                break;

            default:
                System.out.println("Invalid Coach!");
                return;
        }

        Ticket.printTicket(p.getPassengerId(), name, coach, result);
    }

    // AVAILABILITY MODULE
    public void checkAvailability() {

        System.out.println("\nSeat Availability");

        System.out.println("AC Available: " + train.ac.availableSeats());
        System.out.println("AC Waiting : " + train.ac.waitingSeats());

        System.out.println("NONAC Available: " + train.nonAc.availableSeats());
        System.out.println("NONAC Waiting : " + train.nonAc.waitingSeats());

        System.out.println("SEATER Available: " + train.seater.availableSeats());
        System.out.println("SEATER Waiting : " + train.seater.waitingSeats());
    }

    // CANCELLATION MODULE
    public void cancelTicket() {

        System.out.print("Enter Passenger ID: ");
        int id = sc.nextInt();

        if (train.ac.cancelSeat(id) ||
            train.nonAc.cancelSeat(id) ||
            train.seater.cancelSeat(id)) {

            System.out.println("Ticket Cancelled Successfully");
        }
        else {
            System.out.println("Passenger Not Found");
        }
    }

    // PREPARE CHART
    public void prepareChart() {

        System.out.println("\n--- FINAL CHART ---");

        System.out.println("\nAC PASSENGERS:");
        train.ac.getConfirmedList()
                .forEach(p -> System.out.println(p.getPassengerId() + " - " + p.getName()));

        System.out.println("\nNONAC PASSENGERS:");
        train.nonAc.getConfirmedList()
                .forEach(p -> System.out.println(p.getPassengerId() + " - " + p.getName()));

        System.out.println("\nSEATER PASSENGERS:");
        train.seater.getConfirmedList()
                .forEach(p -> System.out.println(p.getPassengerId() + " - " + p.getName()));
    }
}