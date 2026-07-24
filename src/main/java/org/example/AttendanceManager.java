package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class AttendanceManager implements Manage<Student> {
    private ArrayList<Student> students = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public int getSize() {
        return students.size();
    }

    public Student getStudent(int index) {
        if (index >= 0 && index < students.size()) {
            return students.get(index);
        }
        return null;
    }

    public int findIndexById(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void add(Student item) {
        students.add(item);
    }

    @Override
    public void display() {
        System.out.println("------------Danh sách sinh viên----------------");
        for (int i = 0; i < students.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + "Id: " + students.get(i).getId() + ", " + "Tên sinh viên: "
                            + students.get(i).getName());
        }
    }

    @Override
    public void delete(int index) {
        students.remove(index);
    }

    @Override
    public void update(int index, Student item) {
        students.set(index, item);
    }

}
