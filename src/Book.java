public class Book {
    private int bookID;
    private String bookName;
    private double price;
    private String author;
    private String publication;

    public Book(int bookID, String bookName, double price,
                String author, String publication) {
        this.bookID = bookID;
        this.bookName = bookName;
        this.price = price;
        this.author = author;
        this.publication = publication;
    }

    public void addBook() {
        System.out.println("Book added: " + bookName);
    }

    public int updateBook() {
        System.out.println("Book updated.");
        return 1;
    }

    public void removeBook(int bookID) {
        System.out.println("Book removed with ID: " + bookID);
    }

    public void issueBook(int bookID) {
        System.out.println("Book issued with ID: " + bookID);
    }

    public void returnBook(int bookID) {
        System.out.println("Book returned with ID: " + bookID);
    }
}