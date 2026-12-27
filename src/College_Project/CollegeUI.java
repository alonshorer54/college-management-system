package College_Project;

import java.util.Scanner;


public class CollegeUI {
    private CollegeFacade facade;
    private Scanner scan;

    public CollegeUI(CollegeFacade facade, Scanner scan) {
        this.facade = facade;
        this.scan = scan;
    }

    public void run() {
        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = readInt();
            handleChoice(choice);
        }
    }

    private void printMenu() {
        System.out.println("0  - Exit");
        System.out.println("1  - Adding a lecturer to the college");
        System.out.println("2  - Adding a committee to the college");
        System.out.println("3  - Adding a committee member");
        System.out.println("4  - Committee Chairman Update");
        System.out.println("5  - Removing a member from a committee");
        System.out.println("6  - Adding a study department");
        System.out.println("7  - Showing the average salaries of all lecturers at the college");
        System.out.println("8  - Displaying the average salaries of all lecturers belonging to a specific department");
        System.out.println("9  - Displaying the full details of all lecturers");
        System.out.println("10 - Displaying the full details of all committees");
        System.out.println("11 - Add lecturer to the department");
        System.out.println("12 - Compare number of articles between doctor and professor");
        System.out.println("13 - Compare between 2 committees");
        System.out.println("14 - Copy committee");
        System.out.println("15 - Print all lecturers sorted by criteria");
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scan.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a whole number: ");
            }
        }
    }

    private DegreeLvl readDegreeLvl() {
        while (true) {
            try {
                return DegreeLvl.valueOf(scan.nextLine().trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.print("Please enter BACHELOR, MASTER, PHD or PROFESSOR: ");
            }
        }
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 0:
                break;
            case 1:
                handleAddLecturer();
                break;
            case 2:
                handleAddCommittee();
                break;
            case 3:
                handleAddCommitteeMember();
                break;
            case 4:
                handleChangeChairman();
                break;
            case 5:
                handleRemoveCommitteeMember();
                break;
            case 6:
                handleAddDepartment();
                break;
            case 7:
                handleShowAverageSalary();
                break;
            case 8:
                handleShowDepartmentAverageSalary();
                break;
            case 9:
                handleShowAllLecturers();
                break;
            case 10:
                handleShowAllCommittees();
                break;
            case 11:
                handleAddLecturerToDepartment();
                break;
            case 12:
                handleDocVsProf();
                break;
            case 13:
                handleCompareCommittees();
                break;
            case 14:
                handleCopyCommittee();
                break;
            case 15:
                handleSortedLecturers();
                break;
            default:
                System.out.println("Invalid choice, Please try again");
                break;
        }
    }

    private void handleAddLecturer() {
        System.out.print("Enter lecturer ID: ");
        int id = readInt();

        System.out.print("Enter lecturer name: ");
        String name = scan.nextLine();

        System.out.print("Enter degree level (BACHELOR, MASTER, PHD, PROFESSOR): ");
        DegreeLvl lvl = readDegreeLvl();

        System.out.print("Enter degree name: ");
        String degreeName = scan.nextLine();

        System.out.print("Enter salary: ");
        int salary = readInt();

        while (true) {
            try {
                Lecturer lecturer = facade.addLecturer(id, name, lvl, degreeName, salary);

                if (lvl == DegreeLvl.PROFESSOR) {
                    Professor prof = (Professor) lecturer;
                    System.out.print("Enter the ProfessorshipInstitution: ");
                    String institution = scan.nextLine();
                    prof.setProfessorshipInstitution(institution);
                }

                if (lvl == DegreeLvl.PROFESSOR || lvl == DegreeLvl.PHD) {
                    int addMoreArticles = -1;
                    while (addMoreArticles != 0) {
                        System.out.println("do you wish to add articles?");
                        System.out.println("0 - No");
                        System.out.println("1 - Yes");
                        addMoreArticles = readInt();
                        if (addMoreArticles != 0) {
                            System.out.print("Enter the name of the article: ");
                            String article = scan.nextLine();
                            if (lecturer instanceof Publishable) {
                                ((Publishable) lecturer).addArticles(article);
                            }
                        }
                    }
                }
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Please enter a different name:");
                name = scan.nextLine();
            }
        }
        System.out.println("Lecturer added successfully");
    }

    private void handleAddCommittee() {
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        System.out.println("what is the name of the chairman?");
        String chairman = scan.nextLine();
        System.out.println("what is the type of degree the lecturer should have, number between 1 - 4 include?");
        int number = readInt();
        while (number < 1 || number > 4) {
            System.out.println("what is the type of degree the lecturer should have, number between 1 - 4 include?");
            number = readInt();
        }
        DegreeLvl degree;
        switch (number) {
            case 1:
                degree = DegreeLvl.BACHELOR;
                break;
            case 2:
                degree = DegreeLvl.MASTER;
                break;
            case 3:
                degree = DegreeLvl.PHD;
                break;
            case 4:
                degree = DegreeLvl.PROFESSOR;
                break;
            default:
                System.out.println("the number of degree you gave is not ok");
                return;
        }
        try {
            facade.addCommittee(committeeName, chairman, degree);
            System.out.println("committee added successfully");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleAddCommitteeMember() {
        System.out.println("what is the name of the lecturer?");
        String lecturer = scan.nextLine();
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        try {
            facade.addLecturerToCommittee(lecturer, committeeName);
            System.out.println("lecturer added successfully to the committee");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleChangeChairman() {
        System.out.println("what is the name of the new chairman?");
        String chairman = scan.nextLine();
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        try {
            facade.changeChairman(chairman, committeeName);
            System.out.println("chairman changed successfully to the committee");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleRemoveCommitteeMember() {
        System.out.println("what is the name of the lecturer?");
        String lecturer = scan.nextLine();
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        try {
            facade.removeLecturerFromCommittee(lecturer, committeeName);
            System.out.println("lecturer removed successfully from the committee");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleAddDepartment() {
        System.out.println("what is the name of the Department?");
        String departmentName = scan.nextLine();
        System.out.println("what is the number of students in the department?");
        int numberOfStudents = readInt();
        while (true) {
            try {
                facade.addDepartment(departmentName, numberOfStudents);
                System.out.println("department added successfully");
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("give me a new name for Department:");
                departmentName = scan.nextLine();
            }
        }
    }

    private void handleShowAverageSalary() {
        System.out.println("the avg salary in the college is : " + facade.getAverageSalary());
    }

    private void handleShowDepartmentAverageSalary() {
        System.out.println("Enter department that you want the avg salary of:");
        String departmentName = scan.nextLine();
        System.out.println(facade.getAverageSalary(departmentName));
    }

    private void handleShowAllLecturers() {
        System.out.println(facade.getAllLecturersDetails());
    }

    private void handleShowAllCommittees() {
        System.out.println(facade.getAllCommitteeDetails());
    }

    private void handleAddLecturerToDepartment() {
        System.out.println("what is the name of the lecturer?");
        String lecturer = scan.nextLine();
        System.out.println("what is the name of the department?");
        String departmentName = scan.nextLine();
        try {
            facade.assignLecturerToDepartment(lecturer, departmentName);
            System.out.println("the lecturer added successfully to the department");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleDocVsProf() {
        System.out.println("give me a doctor: ");
        String doc = scan.nextLine();
        System.out.println("give me a professor: ");
        String prof = scan.nextLine();
        System.out.println(facade.docVsProf(doc, prof));
    }

    private void handleCompareCommittees() {
        System.out.println("give me first committee:");
        String c1 = scan.nextLine();
        System.out.println("give me the second committee:");
        String c2 = scan.nextLine();
        System.out.println("1 - compare by number of staff");
        System.out.println("2 - compare by number of articles who written by committee members");
        int compareCommitteeBy = readInt();
        System.out.println(facade.compareCommittees(c1, c2, compareCommitteeBy));
    }

    private void handleCopyCommittee() {
        System.out.println("give me the committee you want to copy:");
        String committeeToCopy = scan.nextLine();
        try {
            facade.copyCommittee(committeeToCopy);
            System.out.println("A new committee was created that is a copy of the committee you entered");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleSortedLecturers() {
        System.out.println("Choose sorting criteria for lecturers:");
        System.out.println("1 - By Name");
        System.out.println("2 - By Salary");
        int sortChoice = readInt();

        if (sortChoice == 1) {
            System.out.println(facade.getSortedLecturers(new LecturerNameComparator()));
        } else if (sortChoice == 2) {
            System.out.println(facade.getSortedLecturers(new LecturerSalaryComparator()));
        } else {
            System.out.println("Invalid sorting criteria.");
        }
    }
}
