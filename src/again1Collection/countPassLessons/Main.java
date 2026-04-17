package again1Collection.countPassLessons;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        Student student1 = new Student("Иван", "ИВМиИТ", 3);
        Student student2 = new Student("Егор", "ИВМиИТ", 2);
        Student student3 = new Student("Лиля", "ИТИС", 1);
        Student student4 = new Student("Кирилл", "ИМО", 5);

        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);

        Map<String, List<Student>> grouped = groupByFacultyAndYear(students);

        for (Map.Entry<String, List<Student>> entry : grouped.entrySet()) {
            System.out.println("Ключ: " + entry.getKey());
            for (Student s : entry.getValue()) {
                System.out.println("  - " + s.getName() + " (" + s.getFaculty() + ", " + s.getYear() + " курс)");
            }
        }

        System.out.println("\nДобавление нового студента");
        Student newStudent = new Student("Алексей", "ИТИС", 1);
        addStudent(students, newStudent);
        System.out.println("Студент добавлен. Всего студентов: " + students.size());

        System.out.println("\nУдаление студента ");
        removeStudent(students, student2);
        System.out.println("После удаления. Всего студентов: " + students.size());

        System.out.println("\nПоиск студента: ");
        List<Student> found = findAllStudents(students, "ИВМиИТ", 3);
        for (Student s : found) {
            System.out.println("Найден: " + s.getName());
        }

        System.out.println("\nВывод всех студентов с группировкой: ");
        printAllGroupedStudent(students);
    }

    public static Map<String, List<Student>> groupByFacultyAndYear(List<Student> students) {
        Map<String, List<Student>> grouped = new HashMap<>();

        for (Student student : students) {
            String key = student.getFaculty() + "_" + student.getYear();

            if (!grouped.containsKey(key)) {
                grouped.put(key, new ArrayList<>());
            }

            grouped.get(key).add(student);
        }

        return grouped;
    }

    public static void addStudent(List<Student> students, Student student) {
        if (students.contains(student)) {
            System.out.println("Такой студент уже есть!");
        } else {
            students.add(student);
        }
    }

    public static void removeStudent(List<Student> students, Student student) {
        if (students.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            Iterator<Student> iterator = students.iterator();

            while (iterator.hasNext()) {
                Student student1 = iterator.next();
                if (student1.getFaculty().equals(student.getFaculty())
                        && student1.getName().equals(student.getName()) && student1.getYear() == student.getYear()) {
                    iterator.remove();
                    System.out.println("Удалён студент: " + student1.getName());
                }
            }
        }
    }

    public static List<Student> findAllStudents(List<Student> students, String faculty, int year) {
        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getFaculty().equals(faculty) && student.getYear() == year) {
                result.add(student);
            }
        }
        return result;
    }

    public static void printAllGroupedStudent(List<Student> students) {
        Map<String, Map<Integer, List<Student>>> groupedStudent = new HashMap<>();

        for (Student student : students) {
            String faculty = student.getFaculty();
            int year = student.getYear();

            if (groupedStudent.containsKey(faculty)) {
                Map<Integer, List<Student>> allStudents = groupedStudent.get(faculty);
                if (allStudents.containsKey(year)) {
                    List<Student> studentList = allStudents.get(year);
                    studentList.add(student);
                } else {
                    List<Student> newList = new ArrayList<>();
                    newList.add(student);
                    allStudents.put(year, newList);
                }
            } else {
                Map<Integer, List<Student>> integerListMap = new HashMap<>();
                List<Student> studentList = new ArrayList<>();
                studentList.add(student);
                integerListMap.put(year,studentList);
                groupedStudent.put(faculty, integerListMap);
            }
        }

        for (Map.Entry<String, Map<Integer, List<Student>>> entry : groupedStudent.entrySet()) {
            String faculty = entry.getKey();
            Map<Integer, List<Student>> listMap = entry.getValue();
            System.out.println("Факультет: " + faculty);

            for (Map.Entry<Integer, List<Student>> courseEntry : listMap.entrySet()) {
                int year = courseEntry.getKey();
                List<Student> studentList = courseEntry.getValue();
                System.out.println("Курс: " + year);

                for (Student student : studentList) {
                    String name = student.getName();
                    System.out.println("Имя: " + name);
                }
            }
        }
    }
}
