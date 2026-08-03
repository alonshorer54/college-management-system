package College_Project;

/*
 * Design Pattern: Factory Method (HW3).
 * Problem solved: CollegeUI used to build the concrete Lecturer subclass itself
 * with a switch-case, so the UI was coupled to the whole hierarchy and had to change
 * for every new degree type. Now the creation logic lives in one place, the UI only
 * asks the factory for "a lecturer" (SRP), and adding a new type requires changing
 * only the factory.
 */
public class LecturerFactory {

    public static Lecturer createLecturer(int lecturerID, String lecturerName, DegreeLvl lvlDegree,
                                          String degreeName, int salary, String department) throws Exception {
        if (lvlDegree == null) {
            throw new Exception("Degree level cannot be null");
        }
        switch (lvlDegree) {
            case BACHELOR:
            case MASTER:
                return new RegularLecturer(lecturerID, lecturerName, lvlDegree, degreeName, salary, department);
            case PHD:
                return new Doctor(lecturerID, lecturerName, lvlDegree, degreeName, salary, department);
            case PROFESSOR:
                return new Professor(lecturerID, lecturerName, lvlDegree, degreeName, salary, department);
            default:
                throw new Exception("Unknown degree level: " + lvlDegree);
        }
    }
}
