import java.util.HashMap;
import java.util.Map;

public class Grades {
    public static void main(String[] args) {
        Map<String, Double> studentGPA = new HashMap<>();

        studentGPA.put("Ayrton", 3.8);
        studentGPA.put("Michael", 2.9);
        studentGPA.put("Max", 3.5);
        studentGPA.put("Oscar", 4.0);
        studentGPA.put("Lewis", 3.2);

        double highestGPA = Double.MIN_VALUE;
        for (double gpa : studentGPA.values()) {
            if (gpa > highestGPA) {
                highestGPA = gpa;
            }
        }
        System.out.println("Student(s) with the highest GPA (" + highestGPA + "):");
        for (Map.Entry<String, Double> entry : studentGPA.entrySet()) {
            if (entry.getValue() == highestGPA) {
                System.out.println(entry.getKey());
            }
        }

        double totalGPA = 0.0;
        for (double gpa : studentGPA.values()) {
            totalGPA += gpa;
        }
        double averageGPA = totalGPA / studentGPA.size();
        System.out.println("Average GPA: " + averageGPA);

        int countBelowAverage = 0;
        for (double gpa : studentGPA.values()) {
            if (gpa < averageGPA) {
                countBelowAverage++;
            }
        }
        System.out.println("Number of students with GPA less than the average: " + countBelowAverage);
    }
}