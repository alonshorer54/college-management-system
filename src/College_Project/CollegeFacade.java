package College_Project;

import java.util.Comparator;

/*
 * Design Pattern: Facade (HW3).
 * Problem solved: the UI had to know several subsystem classes (College,
 * LecturerFactory, DataManager) and to run multi-step flows by itself, for
 * example: creating a lecturer with the factory and then registering it, or
 * the three-step flow of assigning a lecturer to a department. The facade
 * exposes one simple entry point per use case and hides the whole subsystem,
 * so the UI depends on this single class only.
 */
public class CollegeFacade {

    private College college;

    // ======================== System Lifecycle ========================

    public boolean loadCollege() {
        college = DataManager.getInstance().load();
        return college != null;
    }

    public void createCollege(String collegeName) {
        college = new College(collegeName);
    }

    public void saveCollege() {
        DataManager.getInstance().save(college);
    }

    // ======================== Multi-Step Use Cases ========================

    public Lecturer addLecturer(int lecturerID, String lecturerName, DegreeLvl lvlDegree,
                                String degreeName, int salary) throws Exception {
        Lecturer lecturer = LecturerFactory.createLecturer(lecturerID, lecturerName, lvlDegree, degreeName, salary, null);
        college.addLecturer(lecturer);
        return lecturer;
    }

    public void assignLecturerToDepartment(String lecturerName, String departmentName) throws Exception {
        college.validateDepartmentExists(departmentName);
        college.addLecturerToDepartment(lecturerName, departmentName);
        college.setLecturerDepartment(lecturerName, departmentName);
    }

    // ======================== Committee Use Cases ========================

    public void addCommittee(String committeeName, String chairmanName, DegreeLvl degree) throws Exception {
        college.addCommittee(committeeName, chairmanName, degree);
    }

    public void addLecturerToCommittee(String lecturerName, String committeeName) throws Exception {
        college.addLecturerToCommittee(lecturerName, committeeName);
    }

    public void changeChairman(String chairmanName, String committeeName) throws Exception {
        college.changeChairman(chairmanName, committeeName);
    }

    public void removeLecturerFromCommittee(String lecturerName, String committeeName) throws Exception {
        college.removeLecturerFromCommittee(lecturerName, committeeName);
    }

    public void copyCommittee(String committeeToCopy) throws Exception {
        college.copyCommittee(committeeToCopy);
    }

    // ======================== Department Use Cases ========================

    public void addDepartment(String departmentName, int amountOfStudents) throws Exception {
        college.addDepartment(departmentName, amountOfStudents);
    }

    // ======================== Reports & Queries ========================

    public double getAverageSalary() {
        return college.getAverageSalary();
    }

    public double getAverageSalary(String departmentName) {
        return college.getAverageSalary(departmentName);
    }

    public String getAllLecturersDetails() {
        return college.getAllLecturersDetails();
    }

    public String getAllCommitteeDetails() {
        return college.getAllCommitteeDetails();
    }

    public String getSortedLecturers(Comparator<Lecturer> comparator) {
        return college.getSortedLecturers(comparator);
    }

    public String docVsProf(String docName, String profName) {
        return college.docVsProf(docName, profName);
    }

    public String compareCommittees(String first, String second, int howToCompare) {
        return college.compareCommittees(first, second, howToCompare);
    }
}
