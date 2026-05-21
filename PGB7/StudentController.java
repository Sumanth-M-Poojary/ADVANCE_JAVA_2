// StudentController.java  -> Controller Class

class StudentController {

    Student s;
    StudentView v;

    StudentController(Student s, StudentView v) {

        this.s = s;
        this.v = v;
    }

    void updateView() {

        s.calculate();

        v.display(s);
    }
}