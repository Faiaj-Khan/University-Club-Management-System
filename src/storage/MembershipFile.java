package storage;

import model.Membership;

/** Serialization file for Membership records: data/memberships.dat */
public class MembershipFile extends FileStorage<Membership> {
    public MembershipFile() { super("memberships.dat"); }
}
