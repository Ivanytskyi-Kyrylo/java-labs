package ua.labs.lab4.model;

/** Faculty consisting of department members. */
public class Faculty extends Unit<Department> {

    public Faculty(String name, Human head) {
        super(name, head);
    }
}
