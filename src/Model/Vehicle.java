package Model;

public abstract class Vehicle {
    private String id;
    private String make;
    private String model;
    private int year;
    private String plate;
    private double dailyRate;
    private boolean available = true;

    public Vehicle(String id, String make, String model, int year, String plate, double dailyRate) {
        this.id = id; this.make = make; this.model = model; this.year = year;
        this.plate = plate; this.dailyRate = dailyRate;
    }

    // getters y setters
    public String getId(){return id;}
    public boolean isAvailable(){return available;}
    public void setAvailable(boolean available){this.available = available;}
    public double getDailyRate(){return dailyRate;}

    public abstract double calculatePrice(int days);

    @Override
    public String toString(){
        return id + " - " + make + " " + model + " ("+year+") - €" + dailyRate + "/día - " + (available? "Disponible":"Alquilado");
    }
}
