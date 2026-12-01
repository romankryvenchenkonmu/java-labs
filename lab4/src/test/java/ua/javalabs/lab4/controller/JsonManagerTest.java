package ua.javalabs.lab4.controller;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.javalabs.lab4.model.Department;
import ua.javalabs.lab4.model.Faculty;
import ua.javalabs.lab4.model.Group;
import ua.javalabs.lab4.model.Human;
import ua.javalabs.lab4.model.Sex;
import ua.javalabs.lab4.model.University;

class JsonManagerTest {

    private static final int UNITS_PER_LEVEL = 2;

    private final HumanCreator humanCreator = new HumanCreator();
    private final UniversityCreator universityCreator = new UniversityCreator(
            new FacultyCreator(new DepartmentCreator(
                    new GroupCreator(new StudentCreator()))));

    @TempDir
    private Path tempDirectory;

    @Test
    void universityRestoredFromJsonFileEqualsOriginal() throws IOException {
        University oldUniversity = createUniversity();
        Path file = tempDirectory.resolve("university.json");
        JsonManager jsonManager = new JsonManager();

        jsonManager.writeToFile(oldUniversity, file);
        University newUniversity = jsonManager.readFromFile(file);

        assertNotSame(oldUniversity, newUniversity);
        assertTrue(oldUniversity.equals(newUniversity));
    }

    private University createUniversity() {
        University university = universityCreator.create("Університет",
                createHead("Ректор"));
        for (int i = 1; i <= UNITS_PER_LEVEL; i++) {
            addFaculty(university, String.valueOf(i));
        }
        return university;
    }

    private void addFaculty(University university, String number) {
        Faculty faculty = universityCreator.addChild(university,
                "Факультет " + number, createHead("Декан" + number));
        for (int i = 1; i <= UNITS_PER_LEVEL; i++) {
            addDepartment(faculty, number + "." + i);
        }
    }

    private void addDepartment(Faculty faculty, String number) {
        FacultyCreator facultyCreator = universityCreator.getChildCreator();
        Department department = facultyCreator.addChild(faculty,
                "Кафедра " + number, createHead("Завідувач" + number));
        for (int i = 1; i <= UNITS_PER_LEVEL; i++) {
            addGroup(department, number + "." + i);
        }
    }

    private void addGroup(Department department, String number) {
        DepartmentCreator departmentCreator = universityCreator
                .getChildCreator()
                .getChildCreator();
        Group group = departmentCreator.addChild(department,
                "Група " + number, createHead("Куратор" + number));
        GroupCreator groupCreator = departmentCreator.getChildCreator();
        for (int i = 1; i <= UNITS_PER_LEVEL; i++) {
            groupCreator.addStudent(group, "Студент" + number + "." + i,
                    "Ім'я", "По батькові", Sex.FEMALE);
        }
    }

    private Human createHead(String lastName) {
        return humanCreator.create(lastName, "Ім'я", "По батькові",
                Sex.MALE);
    }
}
