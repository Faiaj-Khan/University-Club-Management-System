package storage;

import model.Club;

/** Serialization file for Club records: data/clubs.dat */
public class ClubFile extends FileStorage<Club> {
    public ClubFile() { super("clubs.dat"); }
}
