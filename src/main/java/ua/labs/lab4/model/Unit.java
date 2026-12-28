package ua.labs.lab4.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Unit<?> unit = (Unit<?>) other;
        return Objects.equals(name, unit.name)
                && Objects.equals(head, unit.head)
                && members.equals(unit.members);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, head, members);
    }
}
