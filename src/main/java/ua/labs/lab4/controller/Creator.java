package ua.labs.lab4.controller;

import ua.labs.lab4.model.Human;

/** Common contract of all creators. */
public interface Creator<T> {

    T create(String name, Human head);
}
