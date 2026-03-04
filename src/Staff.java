public class Staff extends Member {
    private int mID;
    private String name;

    public Staff(String mName, String mContact,
                 String mType, int mID, String name) {
        super(mName, mContact, mType);
        this.mID = mID;
        this.name = name;
    }
}
