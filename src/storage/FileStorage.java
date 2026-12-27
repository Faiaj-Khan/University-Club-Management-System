package storage;

import java.io.*;
import java.util.ArrayList;

/** Object serialization for one .dat file. */
public class FileStorage<T> {
    private final File file;

    public FileStorage(String fileName) {
        new File("data").mkdirs();
        file = new File("data", fileName);
    }
    @SuppressWarnings("unchecked")
    public ArrayList<T> load() {
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<T>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Cannot read " + file, e);
        }
    }
    public void save(ArrayList<T> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(list);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot save " + file, e);
        }
    }
}
