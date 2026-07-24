package org.example;

public interface Manage<T> {
    void add(T item);

    void display();

    void delete(int index);

    void update(int index, T item);
}
