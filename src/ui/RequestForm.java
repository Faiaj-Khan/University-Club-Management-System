package ui;

import enums.RequestStatus;
import model.Student;
import model.Club;
import model.Membership;
import storage.DataStore;
import javax.swing.*;
import java.awt.FlowLayout;

public class RequestForm extends BaseForm {
    private final JComboBox<Student> student = new JComboBox<>();
    private final JComboBox<Club> club = new JComboBox<>();
    private final DatePicker date = new DatePicker();
    private final JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final ButtonGroup status;

    public RequestForm(DataStore data) {
        super(data, "Join Requests & Memberships", "Request ID", "Student", "Club", "Date", "Status");
        status = radios(statusPanel, new RequestStatus[]{RequestStatus.APPROVED, RequestStatus.REJECTED});
        input("Student", student); input("Club", club);
        input("Request Date", date); input("Decision", statusPanel);
        action("Send Join Request", Theme.PRIMARY, this::send);
        action("Apply Decision", Theme.DARK, this::decide);
        action("Delete", Theme.DANGER, this::delete);
        refresh();
    }
    private void send() {
        Student s = (Student) student.getSelectedItem();
        Club c = (Club) club.getSelectedItem();
        if (s == null || c == null) { message("Add at least one student and one club first."); return; }
        boolean exists = data.memberships.stream().anyMatch(m -> m.getStudentId().equals(s.getStudentId())
                && m.getClubId().equals(c.getClubId()) && m.getStatus() != RequestStatus.REJECTED);
        if (exists) { message("A pending or approved request already exists."); return; }
        data.memberships.add(new Membership(data.nextMembershipId(), s.getStudentId(), c.getClubId(), date.getValue()));
        data.saveMemberships();
        refresh();
        message("Join request sent. Status: PENDING");
    }
    private void decide() {
        String id = selectedId();
        if (id == null) return;
        for (Membership m : data.memberships)
            if (m.getMembershipId() == Integer.parseInt(id))
                m.setStatus(RequestStatus.valueOf(status.getSelection().getActionCommand()));
        data.saveMemberships();
        refresh();
    }
    private void delete() {
        String id = selectedId();
        if (id == null || !confirm("Delete this record?")) return;
        data.memberships.removeIf(m -> m.getMembershipId() == Integer.parseInt(id));
        data.saveMemberships();
        refresh();
    }
    @Override public void refresh() {
        student.removeAllItems();
        club.removeAllItems();
        data.students.forEach(student::addItem);
        data.clubs.forEach(club::addItem);
        model.setRowCount(0);
        for (Membership m : data.memberships)
            model.addRow(new Object[]{m.getMembershipId(), data.findStudent(m.getStudentId()),
                    data.findClub(m.getClubId()), m.getRequestDate(), m.getStatus()});
    }
}
