import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //problem 1
        Person p = new Person("Valiyev Alisher", "123 Street", "555-1111", "alisher@mail.com");
        Student1 s = new Student1("Aliyev Vali", "456 Avenue", "555-2222", "anora@mail.com", Status.FRESHMAN);
        Employee e = new Employee("Bob Johnson", "789 Boulevard", "555-3333", "bob@mail.com", "Room 101", 50000, LocalDate.of(2020, 5, 10));
        Faculty f = new Faculty("Dr Pinto", "321 Lane", "555-4444", "pinto@mail.com", "Room 102", 80000, LocalDate.of(2015, 3, 1), "9AM-5PM", "Professor");
        Staff1 st = new Staff1("Shoira Turayeva", "654 Road", "555-5555", "shoira@mail.com", "Room 103", 40000, LocalDate.of(2018, 7, 15), "Manager");
        System.out.println(p);
        System.out.println(s);
        System.out.println(e);
        System.out.println(f);
        System.out.println(st);
        System.out.println();

        //problem 2
        Person owner1 = new Person("Valiyev Alisher", "123 Street", "555-1111", "alisher@mail.com");
        Person owner2 = new Person("Aliyev Vali", "789 Maple Street", "555-9876","aliyev@mail.com");
        Vehicle vehicle1 = new Vehicle("Toyota", 4, owner1);
        Vehicle vehicle2 = new Vehicle("Toyota", 4, owner2);
        System.out.println("Vehicle 1:");
        System.out.println(vehicle1);
        System.out.println("Vehicle 2:");
        System.out.println(vehicle2);
        System.out.println("Vehicles equal? " + vehicle1.equals(vehicle2));
        Truck truck1 = new Truck("Ford", 8, owner1, 5.5, 10.0);
        Truck truck2 = new Truck("Ford", 8, owner2, 5.5, 10.0);
        System.out.println("Truck 1:");
        System.out.println(truck1);
        System.out.println("Truck 2:");
        System.out.println(truck2);
        System.out.println("Trucks equal? " + truck1.equals(truck2));
        System.out.println();

        //problem 3
        Library library = new Library(1, "Central Library");
        System.out.println("Library Created: " + library.getName());
        Book book1 = new Book(101, "Java Programming", 25.5, "James Gosling", "Oracle");
        Book book2 = new Book(102, "Data Structures", 30.0, "Mark Allen", "McGraw Hill");
        book1.addBook();
        book2.addBook();
        Librarian librarian = new Librarian(1, "Ali", "998901234567");
        librarian.addLibrarian();
        librarian.login("admin", "1234");
        Student student = new Student("Anora", "998904300037", "Student", 555, "Anora");
        student.registration();
        student.addMember();
        Staff staff = new Staff("Mr. Karim", "998907777777", "Staff", 777, "Karim");
        staff.registration();
        staff.addMember();
        student.issueBook(101);
        staff.issueBook(102);
        book1.issueBook(101);
        book2.issueBook(102);
        student.returnBook(101);
        book1.returnBook(101);
        student.payFine();
        System.out.println("Testing completed successfully");
    }
}

