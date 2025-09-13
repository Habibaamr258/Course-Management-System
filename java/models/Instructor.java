package models;

public class Instructor extends User {
    public Instructor(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    @Override
    public String toString() {
        return id + "," + name + "," + email + "," + password;
    }
}