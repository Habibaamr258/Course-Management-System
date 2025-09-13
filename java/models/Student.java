package models;

public class Student extends User {
    public Student(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    @Override
    public String toString() {
        return id + "," + name + "," + email + "," + password;
    }
}

