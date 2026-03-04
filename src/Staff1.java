import java.time.LocalDate;

public class Staff1 extends Employee {//problem 1
    private String title;

    public Staff1(String name, String address, String phone, String email, String office, double salary, LocalDate dateHired, String title) {
        super(name, address, phone, email, office, salary, dateHired);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Staff: " + getName() + " (" + title + ")";
    }

}
