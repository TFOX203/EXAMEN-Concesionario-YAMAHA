package Model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private String id;
    private Vehicle vehicle;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean returned = false;
    private double totalPrice = 0.0;
    private payment.Payment payment; // interfaz Payment

    public Rental(String id, Vehicle v, Customer c, LocalDate start, LocalDate end) {
        this.id = id; vehicle = v; customer = c; startDate = start; endDate = end;
    }

    public long getDurationDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    public void calculateTotal() {
        int days = (int) getDurationDays();
        totalPrice = vehicle.calculatePrice(days);
    }

    public double getTotalPrice(){ return totalPrice; }
    public void setPayment(payment.Payment p){ payment = p; }
    public void markReturned() { returned = true; vehicle.setAvailable(true); }
    public String toString(){ return id + " -> " + vehicle + " cliente: " + customer; }
}
