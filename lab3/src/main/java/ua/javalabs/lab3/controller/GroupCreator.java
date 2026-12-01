package ua.javalabs.lab3.controller;

import java.util.Objects;
import ua.javalabs.lab3.model.Group;
import ua.javalabs.lab3.model.Human;
import ua.javalabs.lab3.model.Sex;
import ua.javalabs.lab3.model.Student;

/**
 * Створювач груп, використовує створювач студентів.
 */
public class GroupCreator implements UnitCreator<Group> {

    private final StudentCreator studentCreator;

    public GroupCreator(StudentCreator studentCreator) {
        this.studentCreator = Objects.requireNonNull(studentCreator);
    }

    @Override
    public Group create(String name, Human head) {
        return new Group(name, head);
    }

    /**
     * Створює студента та зараховує його до групи.
     *
     * @param group      група
     * @param lastName   прізвище
     * @param firstName  ім'я
     * @param middleName по батькові
     * @param sex        стать
     * @return створений студент
     */
    public Student addStudent(Group group, String lastName, String firstName,
                              String middleName, Sex sex) {
        Student student = studentCreator.create(lastName, firstName,
                middleName, sex);
        group.addMember(student);
        return student;
    }
}
