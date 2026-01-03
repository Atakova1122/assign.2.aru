import java.time.Year;

public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(int id, String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        setNumberOfDoors(numberOfDoors);
    }

    public void setNumberOfDoors(int numberOfDoors) {
        if (numberOfDoors <= 0 || numberOfDoors > 8) {
            throw new IllegalArgumentException("Number of doors must be between 1 and 8");
        }
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(Year.now().getValue());
        double baseFee = getBasePrice() * 0.05;
        double ageFactor = (age <= 3) ? 1.0 : 1.2;
        double doorFactor = numberOfDoors * 50;
        return (baseFee * ageFactor) + doorFactor;
    }

    @Override
    public void performService() {
        System.out.println("Servicing Car: " + getModel() + " - Checking oil, filters, and brakes");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + getId() +
                ", model='" + getModel() + '\'' +
                ", year=" + getYear() +
                ", basePrice=$" + String.format("%.2f", getBasePrice()) +
                ", numberOfDoors=" + numberOfDoors +
                '}';
    }
}