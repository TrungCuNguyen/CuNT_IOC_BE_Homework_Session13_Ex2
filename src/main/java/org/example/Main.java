package org.example;

import java.util.Scanner;

public class Main {
    private static AttendanceManager attendanceManager = new AttendanceManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
        scanner.close();
    }

    public static void menu() {
        int choice;
        do {
            System.out.println("-----------Menu quản lý điểm danh sinh viên------------");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    attendanceManager.display();
                    break;
                case 5:
                    System.out.println("Thoát");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
                    break;
            }
        } while (choice != 5);
    }

    public static void addStudent() {
        System.out.println("Nhập id sinh viên: ");
        String id = scanner.nextLine();
        System.out.println("Nhập tên sinh viên: ");
        String name = scanner.nextLine();
        Student student = new Student(name, id);
        attendanceManager.add(student);
    }

    public static void deleteStudent() {
        System.out.println("Nhập id sinh viên cần xóa: ");
        String id = scanner.nextLine();
        int index = attendanceManager.findIndexById(id);
        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên");
        } else {
            attendanceManager.delete(index);
        }
    }

    public static void updateStudent() {
        System.out.println("Nhập id sinh viên cần sửa: ");
        String id = scanner.nextLine();
        int index = attendanceManager.findIndexById(id);
        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên");
        } else {
            System.out.println("Nhập tên sinh viên mới: ");
            String name = scanner.nextLine();
            Student student = new Student(name, id);
            attendanceManager.update(index, student);
        }
    }
}