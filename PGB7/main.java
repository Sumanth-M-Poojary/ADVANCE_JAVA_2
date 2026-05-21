// Main.java

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int r = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String n = sc.nextLine();

        System.out.print("Enter Mark1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Mark2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Mark3: ");
        int m3 = sc.nextInt();

        Student s = new Student(r, n, m1, m2, m3);

        StudentView v = new StudentView();

        StudentController c =
                new StudentController(s, v);

        c.updateView();

        sc.close();
    }
}