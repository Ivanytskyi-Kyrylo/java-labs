package ua.labs.lab4.model;

/** Department consisting of group members. */
public class Department extends Unit<Group> {

    public Department(String name, Human head) {
        super(name, head);
    }
}
