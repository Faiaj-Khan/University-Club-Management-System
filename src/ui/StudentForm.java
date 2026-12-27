package ui;

import enums.Gender;
import model.Date;
import model.Student;
import storage.DataStore;
import javax.swing.*;

public class StudentForm extends BaseForm {
    private final JTextField id = Theme.field(), name = Theme.field(), email = Theme.field(), dept = Theme.field();
    private final JPanel genderPanel = new JPanel();
    private final ButtonGroup gender = radios(genderPanel, Gender.values());
    private final DatePicker birth = new DatePicker();

    public StudentForm(DataStore data) {
        super(data, "Student Records", "Student ID", "Name", "Email", "Department", "Gender", "Birth Date");
        input("Student ID", id); input("Full Name", name);
        input("Email", email); input("Department", dept);
        input("Gender", genderPanel); input("Birth Date", birth);
        action("Add Student", Theme.PRIMARY, this::addStudent);
        action("Delete", Theme.DANGER, this::deleteStudent);
        action("Clear", Theme.DARK, this::clear);
        refresh();
    }
    private void addStudent() {
        String sid = id.getText().trim(), n = name.getText().trim();
        String mail = email.getText().trim(), d = dept.getText().trim();
        if (sid.isEmpty() || n.isEmpty() || d.isEmpty()) { message("ID, name and department are required."); return; }
        if (!mail.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) { message("Enter a valid email address."); return; }
        if (data.findStudent(sid) != null) { message("This Student ID already exists."); return; }
        if (birth.getValue().compareTo(Date.today()) >= 0) { message("Birth date must be in the past."); return; }
        data.students.add(new Student(sid, n, mail, d,
                Gender.valueOf(gender.getSelection().getActionCommand()), birth.getValue()));
        data.saveStudents();
        clear();
        refresh();
    }
    private void deleteStudent() {
        String sid = selectedId();
        if (sid == null || !confirm("Delete this student and their memberships?")) return;
        data.students.removeIf(s -> s.getStudentId().equals(sid));
        data.memberships.removeIf(m -> m.getStudentId().equals(sid));
        data.saveStudents();
        data.saveMemberships();
        refresh();
    }
    private void clear() {
        for (JTextField f : new JTextField[]{id, name, email, dept}) f.setText("");
        reset(gender);
        birth.setValue(Date.today());
    }
    @Override public void refresh() {
        model.setRowCount(0);
        for (Student s : data.students)
            model.addRow(new Object[]{s.getStudentId(), s.getName(), s.getEmail(), s.getDepartment(),
                    s.getGender(), s.getBirthDate()});
    }
}
