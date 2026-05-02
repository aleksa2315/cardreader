package rs.aleksa.rfid;

import org.springframework.stereotype.Service;
import rs.aleksa.rfid.member.MemberService;

@Service
public class AccessDecisionService {

    private final CardRegistryService cardRegistryService;
    private final MemberService memberService;

    public AccessDecisionService(CardRegistryService cardRegistryService, MemberService memberService) {
        this.cardRegistryService = cardRegistryService;
        this.memberService = memberService;
    }

    public int getAllowedFlag(String cardId) {
        return (cardRegistryService.isAllowed(cardId) || memberService.hasActiveMembership(cardId)) ? 1 : 0;
    }
}
