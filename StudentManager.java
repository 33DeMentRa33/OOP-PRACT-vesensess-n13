import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StudentManager {
    public static void main(String[] args) {

        List<String> studentsList = new ArrayList<>();
        studentsList.add("Иван Иванов");
        studentsList.add("Мария Петрова");
        studentsList.add("Алексей Сидоров");
        studentsList.add("Иван Иванов");
        studentsList.add("Елена Смирнова");

        System.out.println("Список студентов");
        for (String student : studentsList) {
            System.out.println(student);
        }
        System.out.println("Общее количество записей: " + studentsList.size());
        System.out.println();

        Set<String> studentsSet = new HashSet<>(studentsList);


        System.out.println("Уникальные студенты");
        for (String student : studentsSet) {
            System.out.println(student);
        }
        System.out.println("Количество уникальных студентов: " + studentsSet.size());
        System.out.println();

        Map<String, Integer> studentGrades = new HashMap<>();


        for (String student : studentsSet) {

            int grade = 60 + (int) (Math.random() * 41);
            studentGrades.put(student, grade);
        }


        System.out.println("Итоговые баллы студентов");
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            System.out.printf("%-20s : %3d баллов%n", entry.getKey(), entry.getValue());
        }
        System.out.println("Общее количество студентов в словаре: " + studentGrades.size());
    }
}