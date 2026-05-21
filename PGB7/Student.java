// Student.java  -> Model Class

class Student {

    int rollno;
    String name;
    int m1, m2, m3;
    int total;
    double per;
    char grade;

    Student(int r, String n, int a, int b, int c) {

        rollno = r;
        name = n;
        m1 = a;
        m2 = b;
        m3 = c;
    }

    void calculate() {

        total = m1 + m2 + m3;

        per = total / 3.0;

        if (per > 90)
            grade = 'A';

        else if (per >= 80)
            grade = 'B';

        else if (per >= 70)
            grade = 'C';

        else if (per >= 60)
            grade = 'D';

        else
            grade = 'E';
    }
}