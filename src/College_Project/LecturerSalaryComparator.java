package College_Project;

import java.io.Serializable;
import java.util.Comparator;

public class LecturerSalaryComparator implements Comparator<Lecturer>, Serializable {
    @Override
    public int compare(Lecturer l1, Lecturer l2) {
        int bySalary = Integer.compare(l2.getSalary(), l1.getSalary());
        // The sorted report uses a TreeSet, which drops elements that compare as equal
        return bySalary != 0 ? bySalary : l1.getLecturerName().compareTo(l2.getLecturerName());
    }
}

