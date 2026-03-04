public class Member {
    protected String mName;
    protected String mContact;
    protected String mType;
    protected int mNoOfBooksIssued;

    public Member(String mName, String mContact, String mType) {
        this.mName = mName;
        this.mContact = mContact;
        this.mType = mType;
        this.mNoOfBooksIssued = 0;
    }

    public void addMember() {
        System.out.println("Member added: " + mName);
    }

    public int updateMember() {
        System.out.println("Member updated.");
        return 1;
    }

    public void issueBook(int bookID) {
        mNoOfBooksIssued++;
        System.out.println("Book issued to member: " + mName);
    }

    public void returnBook(int bookID) {
        mNoOfBooksIssued--;
        System.out.println("Book returned by member: " + mName);
    }

    public void registration() {
        System.out.println("Member registered.");
    }

    public int authentication(int mID) {
        System.out.println("Authentication successful.");
        return 1;
    }
}
