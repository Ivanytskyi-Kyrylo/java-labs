package ua.labs.lab3.controller;

import ua.labs.lab3.model.Department;
import ua.labs.lab3.model.Group;
import ua.labs.lab3.model.Human;

/** Creates a department using the lower level creator. */
public class DepartmentCreator implements Creator<Department> {

    private final GroupCreator groupCreator = new GroupCreator();

    @Override
    public Department create(String name, Human head) {
        return new Department(name, head);
    }

    public Group addGroup(Department department, String name, Human head) {
        Group group = groupCreator.create(name, head);
        department.add(group);
        return group;
    }

    public GroupCreator getGroupCreator() {
        return groupCreator;
    }
}
