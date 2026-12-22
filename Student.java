public class Student {

    String name;
    int[] marks = new int[5];
    int total;
    double average;
    String grade;
    String result;

    Student(String name, int[] marks) {

        this.name = name;
        this.marks = marks;

        calculateResult();
    }

    void calculateResult() {

        total = 0;

        for (int mark : marks) {
            total += mark;
        }

        average = total / 5.0;

        if (average >= 80)
            grade = "A";
        else if (average >= 60)
            grade = "B";
        else if (average >= 40)
            grade = "C";
        else
            grade = "D";

        result = (average >= 40) ? "PASS" : "FAIL";
    }
}
