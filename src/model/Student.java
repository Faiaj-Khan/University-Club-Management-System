package model;

import enums.Gender;
public class Student extends Person {
    private static final long serialVersionUID = 1L;
    private final String studentId;
    private final String department;
    private final Gender gender;
    private final Date birthDate;

    public Student(String studentId, String name, String email, String department, Gender gender, Date birthDate) {
        super(name, email);
        this.studentId = studentId; this.department = department;
        this.gender = gender; this.birthDate = birthDate;
    }
    public String getStudentId() { return studentId; }
    public String getDepartment() { return department; }
    public Gender getGender() { return gender; }
    public Date getBirthDate() { return birthDate; }
    @Override public String toString() { return studentId + " - " + getName(); }
}
