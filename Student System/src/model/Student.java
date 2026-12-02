package model;


public class Student {

    private String studentID;
    private String lastName;
    private String firstName;
    private String middleName;
    private String address;
    private String contactNumber;
    private String college;

    public Student(String studentID, String lastName,
            String firstName, String middleName,
            String address, String contactNumber,
            String college) {

        this.studentID = studentID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.college = college;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getAddress() {
        return address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getCollege() {
        return college;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setCollege(String college) {
        this.college = college;
    }
}
