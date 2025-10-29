package service;

import java.util.ArrayList;
import java.util.List;

import Model.Customer;
import Model.Rental;
import Model.Vehicle;

public class FleetManager {
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addVehicle(Vehicle v){ vehicles.add(v); }
    public void addCustomer(Customer c){ customers.add(c); }
    public List<Vehicle> listAvailable(){
        List<Vehicle> out = new ArrayList<>();
        for(Vehicle v : vehicles) if(v.isAvailable()) out.add(v);
        return out;
    }

    public Rental createRental(String rentalId, String vehicleId, String customerId, java.time.LocalDate start, java.time.LocalDate end){
        Vehicle v = vehicles.stream().filter(x->x.getId().equals(vehicleId) && x.isAvailable()).findFirst().orElse(null);
        Customer c = customers.stream().filter(x->x.getId().equals(customerId)).findFirst().orElse(null);
        if(v==null || c==null) return null;
        Rental r = new Rental(rentalId, v, c, start, end);
        v.setAvailable(false);
        r.calculateTotal();
        rentals.add(r);
        return r;
    }

    public List<Rental> listRentals(){ return rentals; }
}
