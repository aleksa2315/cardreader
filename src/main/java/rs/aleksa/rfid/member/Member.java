package rs.aleksa.rfid.member;

import java.time.LocalDate;
import java.util.UUID;

public class Member {
    private UUID id;
    private String fullName;
    private String cardId;
    private MembershipType membershipType;
    private LocalDate membershipStart;
    private LocalDate membershipEnd;

    public Member(UUID id, String fullName, String cardId, MembershipType membershipType, LocalDate membershipStart, LocalDate membershipEnd) {
        this.id = id;
        this.fullName = fullName;
        this.cardId = cardId;
        this.membershipType = membershipType;
        this.membershipStart = membershipStart;
        this.membershipEnd = membershipEnd;
    }

    public UUID getId() { return id; }
    public String getFullName() { return fullName; }
    public String getCardId() { return cardId; }
    public MembershipType getMembershipType() { return membershipType; }
    public LocalDate getMembershipStart() { return membershipStart; }
    public LocalDate getMembershipEnd() { return membershipEnd; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setCardId(String cardId) { this.cardId = cardId; }
    public void setMembershipType(MembershipType membershipType) { this.membershipType = membershipType; }
    public void setMembershipStart(LocalDate membershipStart) { this.membershipStart = membershipStart; }
    public void setMembershipEnd(LocalDate membershipEnd) { this.membershipEnd = membershipEnd; }
}
