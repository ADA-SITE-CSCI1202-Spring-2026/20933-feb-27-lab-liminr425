public class Person {

    private String firstName;
    private String lastName;
    private String gend;

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gend = gender;
    }

    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getGender() {
        return gend;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setGender(String gender) {
        this.gend = gender;
    }


    public String toString() {
        return firstName + " " + lastName + ", Gender: " + gend;
    }

    public boolean equals(Person p) {
        return this.firstName.equals(p.firstName) &&
                this.lastName.equals(p.lastName) &&
                this.gend.equals(p.gend);
    }
}