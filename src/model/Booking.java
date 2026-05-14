package model;

import java.util.*;

public class Booking {

    private final int CAPACITY = 60;
    private final int WAITING_LIMIT = 10;

    private List<Passenger> confirmedList = new ArrayList<>();
    private Queue<Passenger> waitingList = new LinkedList<>();

    // BOOK TICKET
    public String bookSeat(Passenger p) {

        if (confirmedList.size() < CAPACITY) {
            confirmedList.add(p);
            return "Confirmed Seat";
        }
        else if (waitingList.size() < WAITING_LIMIT) {
            waitingList.add(p);
            return "Added to Waiting List";
        }
        else {
            return "No Seats Available";
        }
    }

    // CANCEL TICKET
    public boolean cancelSeat(int passengerId) {

        Iterator<Passenger> itr = confirmedList.iterator();

        while (itr.hasNext()) {
            Passenger p = itr.next();

            if (p.getPassengerId() == passengerId) {
                itr.remove();

                // Move waiting → confirmed
                if (!waitingList.isEmpty()) {
                    confirmedList.add(waitingList.poll());
                }
                return true;
            }
        }
        return false;
    }

    public int availableSeats() {
        return CAPACITY - confirmedList.size();
    }

    public int waitingSeats() {
        return WAITING_LIMIT - waitingList.size();
    }

    public List<Passenger> getConfirmedList() {
        return confirmedList;
    }
}