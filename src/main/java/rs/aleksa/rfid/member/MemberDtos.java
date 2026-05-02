package rs.aleksa.rfid.member;

import java.time.LocalDate;
import java.util.UUID;

public class MemberDtos {
    public record CreateMemberRequest(String fullName, String cardId, MembershipType membershipType, LocalDate membershipStart) {}
    public record UpdateMemberRequest(String fullName, MembershipType membershipType, LocalDate membershipStart) {}
    public record MemberResponse(UUID id, String fullName, String cardId, MembershipType membershipType,
                                 LocalDate membershipStart, LocalDate membershipEnd, boolean active) {}
}
