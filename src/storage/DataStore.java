package storage;

import model.Student;
import model.Club;
import model.Membership;
import java.util.ArrayList;

/** Keeps records in three separate files using object serialization. */
public class DataStore {
    private final StudentFile studentFile = new StudentFile();
    private final ClubFile clubFile = new ClubFile();
    private final MembershipFile membershipFile = new MembershipFile();

    public final ArrayList<Student> students = studentFile.load();
    public final ArrayList<Club> clubs = clubFile.load();
    public final ArrayList<Membership> memberships = membershipFile.load();

    public void saveStudents() { studentFile.save(students); }
    public void saveClubs() { clubFile.save(clubs); }
    public void saveMemberships() { membershipFile.save(memberships); }

    public Student findStudent(String id) {
        for (Student s : students) if (s.getStudentId().equalsIgnoreCase(id)) return s;
        return null;
    }
    public Club findClub(String id) {
        for (Club c : clubs) if (c.getClubId().equalsIgnoreCase(id)) return c;
        return null;
    }
    public int nextMembershipId() {
        int max = 0;
        for (Membership m : memberships) max = Math.max(max, m.getMembershipId());
        return max + 1;
    }
}
