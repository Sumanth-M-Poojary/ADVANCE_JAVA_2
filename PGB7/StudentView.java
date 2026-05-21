// StudentView.java  -> View Class

class StudentView {

    void display(Student s) {

        System.out.println("\nSTUDENT RESULT");

        System.out.println("Roll No : " + s.rollno);

        System.out.println("Name    : " + s.name);

        System.out.println("Total   : " + s.total);

        System.out.println("Percent : " + s.per);

        System.out.println("Grade   : " + s.grade);
    }
}