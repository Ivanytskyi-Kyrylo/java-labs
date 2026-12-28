package ua.labs.lab3.model;

/** University consisting of faculty members. */
public class University extends Unit<Faculty> {

    public University(String name, Human head) {
        super(name, head);
    }
}
