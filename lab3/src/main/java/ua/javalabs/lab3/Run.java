package ua.javalabs.lab3;

import ua.javalabs.lab3.controller.DepartmentCreator;
import ua.javalabs.lab3.controller.FacultyCreator;
import ua.javalabs.lab3.controller.GroupCreator;
import ua.javalabs.lab3.controller.HumanCreator;
import ua.javalabs.lab3.controller.StudentCreator;
import ua.javalabs.lab3.controller.UniversityCreator;
import ua.javalabs.lab3.model.Department;
import ua.javalabs.lab3.model.Faculty;
import ua.javalabs.lab3.model.Group;
import ua.javalabs.lab3.model.Sex;
import ua.javalabs.lab3.model.University;

/**
 * Лабораторна робота 3: точка входу в програму.
 */
public class Run {

    private final HumanCreator humanCreator = new HumanCreator();
    private final UniversityCreator universityCreator = new UniversityCreator(
            new FacultyCreator(new DepartmentCreator(
                    new GroupCreator(new StudentCreator()))));

    /**
     * Створює типовий університет і виводить його структуру.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        University university = new Run().createTypycalUniversity();
        System.out.println(university);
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
