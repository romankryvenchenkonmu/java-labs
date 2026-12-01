package ua.javalabs.lab4;

import java.io.IOException;
import java.nio.file.Path;
import ua.javalabs.lab4.controller.DepartmentCreator;
import ua.javalabs.lab4.controller.FacultyCreator;
import ua.javalabs.lab4.controller.GroupCreator;
import ua.javalabs.lab4.controller.HumanCreator;
import ua.javalabs.lab4.controller.JsonManager;
import ua.javalabs.lab4.controller.StudentCreator;
import ua.javalabs.lab4.controller.UniversityCreator;
import ua.javalabs.lab4.model.Department;
import ua.javalabs.lab4.model.Faculty;
import ua.javalabs.lab4.model.Group;
import ua.javalabs.lab4.model.Sex;
import ua.javalabs.lab4.model.University;

/**
 * Лабораторна робота 4: точка входу в програму.
 */
public class Run {

    private static final Path JSON_FILE = Path.of("university.json");

    private final HumanCreator humanCreator = new HumanCreator();
    private final UniversityCreator universityCreator = new UniversityCreator(
            new FacultyCreator(new DepartmentCreator(
                    new GroupCreator(new StudentCreator()))));

    /**
     * Створює типовий університет, зберігає його у файл формату json
     * та відновлює з цього файлу.
     *
     * @param args аргументи командного рядка (не використовуються)
     * @throws IOException якщо не вдалося записати або прочитати файл
     */
    public static void main(String[] args) throws IOException {
        University university = new Run().createTypycalUniversity();
        JsonManager jsonManager = new JsonManager();
        jsonManager.writeToFile(university, JSON_FILE);
        University restored = jsonManager.readFromFile(JSON_FILE);

        System.out.println(restored);
        System.out.println("Записано у файл: " + JSON_FILE.toAbsolutePath());
        System.out.println("Відновлений університет дорівнює початковому: "
                + university.equals(restored));
    }

    /**
     * Створює типовий університет.
     *
     * @return університет з факультетом, кафедрою, групами та студентами
     */
    public University createTypycalUniversity() {
        University university = universityCreator.create(
                "Технічний університет",
                humanCreator.create("Коваленко", "Андрій", "Петрович",
                        Sex.MALE));

        Faculty faculty = universityCreator.addChild(university,
                "Інформаційних технологій",
                humanCreator.create("Мельник", "Ольга", "Іванівна",
                        Sex.FEMALE));

        FacultyCreator facultyCreator = universityCreator.getChildCreator();
        Department department = facultyCreator.addChild(faculty,
                "Системного аналізу",
                humanCreator.create("Бондаренко", "Сергій", "Олегович",
                        Sex.MALE));

        addFirstGroup(facultyCreator.getChildCreator(), department);
        addSecondGroup(facultyCreator.getChildCreator(), department);
        return university;
    }

    private void addFirstGroup(DepartmentCreator departmentCreator,
                               Department department) {
        Group group = departmentCreator.addChild(department, "СА-1",
                humanCreator.create("Ткаченко", "Ірина", "Василівна",
                        Sex.FEMALE));

        GroupCreator groupCreator = departmentCreator.getChildCreator();
        groupCreator.addStudent(group, "Шевчук", "Максим", "Ігорович",
                Sex.MALE);
        groupCreator.addStudent(group, "Кравець", "Анна", "Юріївна",
                Sex.FEMALE);
    }

    private void addSecondGroup(DepartmentCreator departmentCreator,
                                Department department) {
        Group group = departmentCreator.addChild(department, "СА-2",
                humanCreator.create("Олійник", "Дмитро", "Анатолійович",
                        Sex.MALE));

        GroupCreator groupCreator = departmentCreator.getChildCreator();
        groupCreator.addStudent(group, "Поліщук", "Марія", "Олександрівна",
                Sex.FEMALE);
        groupCreator.addStudent(group, "Савченко", "Богдан", "Віталійович",
                Sex.MALE);
    }
}
