package assignment;

class Person {
    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return name + "." + email;
    }

    public boolean equals(Object other) {
        Person p = (Person) other;
        return email.equals(p.email);
    }

    public int hashCode() {
        return email.hashCode();
    }
}
