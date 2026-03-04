public class Librarian {
    private int id;
    private String name;
    private String contactNo;

    public Librarian(int id, String name, String contactNo) {
        this.id = id;
        this.name = name;
        this.contactNo = contactNo;
    }

    public void addLibrarian() {
        System.out.println("Librarian added: " + name);
    }

    public int updateInfo() {
        System.out.println("Librarian info updated.");
        return 1;
    }

    public int removeLibrarian(int id) {
        System.out.println("Librarian removed with ID: " + id);
        return 1;
    }

    public int login(String uname, String pass) {
        System.out.println("Login successful.");
        return 1;
    }
}
