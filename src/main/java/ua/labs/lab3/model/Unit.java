package ua.labs.lab3.model;

import java.util.ArrayList;
import java.util.List;

/** Base class of a university unit with a name, a head and members. */
public abstract class Unit<T> {

    private final String name;
    private final Human head;
    private final List<T> members = new ArrayList<>();

    protected Unit(String name, Human head) {
        this.name = name;
        this.head = head;
    }

    public String getName() {
        return name;
    }

    public Human getHead() {
        return head;
    }

    public List<T> getMembers() {
        return members;
    }

    public void add(T member) {
        members.add(member);
    }
}
