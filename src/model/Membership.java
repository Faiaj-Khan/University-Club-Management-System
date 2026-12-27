package model;

import enums.RequestStatus;
import java.io.Serializable;

/** Link entity between Student and Club (also a join request). */
public class Membership implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int membershipId;
    private final String studentId, clubId;
    private final Date requestDate;
    private RequestStatus status = RequestStatus.PENDING;

    public Membership(int membershipId, String studentId, String clubId, Date requestDate) {
        this.membershipId = membershipId; this.studentId = studentId;
        this.clubId = clubId; this.requestDate = requestDate;
    }
    public int getMembershipId() { return membershipId; }
    public String getStudentId() { return studentId; }
    public String getClubId() { return clubId; }
    public Date getRequestDate() { return requestDate; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
}
