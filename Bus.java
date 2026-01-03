import java.time.Year;

public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(int id, String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        setPassengerCapacity(passengerCapacity);
    }

    public void setPassengerCapacity(int passengerCapacity) {
        if (passengerCapacity < 10 || passengerCapacity > 80) {
            throw new IllegalArgumentException("Passenger capacity must be between 10 and 80");
        }
        this.passengerCapacity = passengerCapacity;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(Year.now().getValue());
        double baseFee = getBasePrice() * 0.08;
        double ageFactor = (age <= 5) ? 1.0 : 1.5;
        double capacityFactor = passengerCapacity * 25;
        return (baseFee * ageFactor) + capacityFactor;
    }

    @Override
    public void performService() {
        System.out.println("Servicing Bus: " + getModel() + " - Inspecting transmission, suspension, and passenger safety features");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15000;
    }

    @Override
    public String toString() {
        return "Bus{" +
                "id=" + getId() +
                ", model='" + getModel() + '\'' +
                ", year=" + getYear() +
                ", basePrice=$" + String.format("%.2f", getBasePrice()) +
                ", passengerCapacity=" + passengerCapacity +
                '}';
    }
}