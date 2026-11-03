class Person {
    String name, CNIC, phoneNo;

    Person(String name, String CNIC, String phoneNo) {
        this.name = name;
        this.CNIC = CNIC;
        this.phoneNo = phoneNo;
    }

    public String toString() {
        return name + " | " + CNIC + " | " + phoneNo;
    }
}