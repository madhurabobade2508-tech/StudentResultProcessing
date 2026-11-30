
public class ResultProcessor {

    public static void calculate(Student s) {
        s.total = 0;

        for (int mark : s.marks) {
            s.total += mark;
        }

        s.percentage = s.total / (double) s.marks.length;
        s.cgpa = s.percentage / 10.0;

        if (s.percentage >= 90)
            s.grade = "A+";
        else if (s.percentage >= 80)
            s.grade = "A";
        else if (s.percentage >= 70)
            s.grade = "B+";
        else if (s.percentage >= 60)
            s.grade = "B";
        else if (s.percentage >= 50)
            s.grade = "C";
        else if (s.percentage >= 40)
            s.grade = "D";
        else
            s.grade = "Fail";
    }
}
