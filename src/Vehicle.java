public class Vehicle {
    private String manufacturer;
    private int cylinders;
    private Person owner;

    public Vehicle(String manufacturer, int cylinders, Person owner) {
        this.manufacturer = manufacturer;
        this.cylinders = cylinders;
        this.owner = owner;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getCylinders() {
        return cylinders;
    }

    public Person getOwner() {
        return owner;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setCylinders(int cylinders) {
        this.cylinders = cylinders;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vehicle)) return false;

        Vehicle other = (Vehicle) obj;

        return manufacturer.equals(other.manufacturer) && cylinders == other.cylinders && owner.equals(other.owner);
    }

    @Override
    public String toString() {
        return "Manufacturer: " + manufacturer + ", Cylinders: " + cylinders + ", " + owner;
    }
}