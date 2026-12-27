package storage;

import model.Student;

/** Serialization file for Student records: data/students.dat */
public class StudentFile extends FileStorage<Student> {
    public StudentFile() { super("students.dat"); }
}
