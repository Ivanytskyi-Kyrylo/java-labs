package ua.labs.lab3.controller;

import ua.labs.lab3.model.Human;

/** Common contract of all creators. */
public interface Creator<T> {

    T create(String name, Human head);
}
