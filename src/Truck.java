public class Truck extends Vehicle {
    private double loadCapacity;
    private double towingCapacity;

    public Truck(String manufacturer, int cylinders, Person owner, double loadCapacity, double towingCapacity) {
        super(manufacturer, cylinders, owner);
        this.loadCapacity = loadCapacity;
        this.towingCapacity = towingCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public double getTowingCapacity() {
        return towingCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    public void setTowingCapacity(double towingCapacity) {
        this.towingCapacity = towingCapacity;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof Truck)) return false;

        Truck other = (Truck) obj;

        return loadCapacity == other.loadCapacity && towingCapacity == other.towingCapacity;
    }

    @Override
    public String toString() {
        return super.toString() + ", Load Capacity: " + loadCapacity + " tons, Towing Capacity: " + towingCapacity + " tons";
    }
}