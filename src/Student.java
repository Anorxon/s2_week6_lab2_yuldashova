public class Student extends Member {
    private int enrNo;
    private String name;

    public Student(String mName, String mContact,
                   String mType, int enrNo, String name) {
        super(mName, mContact, mType);
        this.enrNo = enrNo;
        this.name = name;
    }

    public int payFine() {
        System.out.println("Fine paid by student: " + name);
        return 1;
    }
}
