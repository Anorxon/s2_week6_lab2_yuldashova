public class Student1 extends Person{//problem 1
    private String status;

    public Student1(String name, String address, String phone, String email, String status) {
        super(name, address, phone, email);
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Student: " + getName() + " (" + status + ")";
    }
}