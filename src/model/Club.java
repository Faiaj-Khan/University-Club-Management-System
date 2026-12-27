package model;

import enums.ClubCategory;
import java.io.Serializable;

public class Club implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String clubId, name, advisor;
    private final ClubCategory category;
    private final Date foundedDate;

    public Club(String clubId, String name, String advisor, ClubCategory category, Date foundedDate) {
        this.clubId = clubId; this.name = name; this.advisor = advisor;
        this.category = category; this.foundedDate = foundedDate;
    }
    public String getClubId() { return clubId; }
    public String getName() { return name; }
    public String getAdvisor() { return advisor; }
    public ClubCategory getCategory() { return category; }
    public Date getFoundedDate() { return foundedDate; }
    @Override public String toString() { return clubId + " - " + name; }
}
