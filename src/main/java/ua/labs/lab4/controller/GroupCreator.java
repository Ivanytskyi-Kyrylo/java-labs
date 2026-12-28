package ua.labs.lab4.controller;

import ua.labs.lab4.model.Group;
import ua.labs.lab4.model.Human;
import ua.labs.lab4.model.Sex;

/** Creates groups and enrols students. */
public class GroupCreator implements Creator<Group> {

    private final StudentCreator studentCreator = new StudentCreator();

    @Override
    public Group create(String name, Human head) {
        return new Group(name, head);
    }

    public void addStudent(Group group, String firstName, String lastName,
                           String patronymic, Sex sex) {
        group.add(studentCreator.create(firstName, lastName,
                patronymic, sex));
    }
}
