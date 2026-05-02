package rs.aleksa.rfid.member;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static org.springframework.http.HttpStatus.*;

@Service
public class MemberService {
    private final Map<UUID, Member> members = new ConcurrentHashMap<>();

    public MemberDtos.MemberResponse create(MemberDtos.CreateMemberRequest request) {
        validateCreate(request);
        if (findByCardId(request.cardId()).isPresent()) {
            throw new ResponseStatusException(CONFLICT, "Card already assigned");
        }
        LocalDate start = request.membershipStart() == null ? LocalDate.now() : request.membershipStart();
        LocalDate end = request.membershipType().calculateEndDate(start);
        Member member = new Member(UUID.randomUUID(), request.fullName().trim(), request.cardId().trim(), request.membershipType(), start, end);
        members.put(member.getId(), member);
        return toResponse(member);
    }

    public List<MemberDtos.MemberResponse> getAll() {
        return members.values().stream().sorted(Comparator.comparing(Member::getFullName)).map(this::toResponse).toList();
    }

    public void delete(UUID id) { members.remove(id); }

    public MemberDtos.MemberResponse update(UUID id, MemberDtos.UpdateMemberRequest request) {
        Member member = members.get(id);
        if (member == null) throw new ResponseStatusException(NOT_FOUND, "Member not found");
        if (request.fullName() != null && !request.fullName().isBlank()) member.setFullName(request.fullName().trim());
        if (request.membershipType() != null) member.setMembershipType(request.membershipType());
        LocalDate start = request.membershipStart() != null ? request.membershipStart() : member.getMembershipStart();
        member.setMembershipStart(start);
        member.setMembershipEnd(member.getMembershipType().calculateEndDate(start));
        return toResponse(member);
    }

    public boolean hasActiveMembership(String cardId) {
        LocalDate today = LocalDate.now();
        return findByCardId(cardId).map(m -> !today.isBefore(m.getMembershipStart()) && today.isBefore(m.getMembershipEnd())).orElse(false);
    }

    private Optional<Member> findByCardId(String cardId) {
        if (cardId == null) return Optional.empty();
        return members.values().stream().filter(m -> m.getCardId().equals(cardId.trim())).findFirst();
    }

    private MemberDtos.MemberResponse toResponse(Member member) {
        LocalDate today = LocalDate.now();
        boolean active = !today.isBefore(member.getMembershipStart()) && today.isBefore(member.getMembershipEnd());
        return new MemberDtos.MemberResponse(member.getId(), member.getFullName(), member.getCardId(), member.getMembershipType(), member.getMembershipStart(), member.getMembershipEnd(), active);
    }

    private void validateCreate(MemberDtos.CreateMemberRequest request) {
        if (request == null || request.fullName() == null || request.fullName().isBlank() || request.cardId() == null || request.cardId().isBlank() || request.membershipType() == null) {
            throw new ResponseStatusException(BAD_REQUEST, "fullName, cardId and membershipType are required");
        }
    }
}
