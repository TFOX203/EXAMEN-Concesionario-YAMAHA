package Model;

public class Sedan extends Vehicle {
    private int seats;

    public Sedan(String id, String make, String model, int year, String plate, double dailyRate, int seats) {
        super(id, make, model, year, plate, dailyRate);
        this.seats = seats;
    }

    @Override
    public double calculatePrice(int days) {
        return getDailyRate() * days;
    }
}
