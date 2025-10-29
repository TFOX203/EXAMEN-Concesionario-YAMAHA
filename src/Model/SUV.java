package Model;

public class SUV extends Vehicle {
    private int seats;

    public SUV(String id, String make, String model, int year, String plate, double dailyRate, int b) {
        super(id, make, model, year, plate, dailyRate);
        this.seats = b;
    }

    @Override
    public double calculatePrice(int days) {
        return getDailyRate() * days;
    }
}
