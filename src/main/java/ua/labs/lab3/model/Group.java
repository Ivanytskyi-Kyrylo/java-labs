package ua.labs.lab3.model;

/** Group consisting of student members. */
public class Group extends Unit<Student> {

    public Group(String name, Human head) {
        super(name, head);
    }
}
