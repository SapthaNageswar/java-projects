package model;

public class Passenger {

    private static int idCounter = 1;

    private int passengerId;
    private String name;
    private String coachType;

    public Passenger(String name, String coachType) {
        this.passengerId = idCounter++;
        this.name = name;
        this.coachType = coachType;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getCoachType() {
        return coachType;
    }
}