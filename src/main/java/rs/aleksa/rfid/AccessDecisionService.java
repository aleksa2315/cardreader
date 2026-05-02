package rs.aleksa.rfid;

import org.springframework.stereotype.Service;

@Service
public class AccessDecisionService {

    private final CardRegistryService cardRegistryService;

    public AccessDecisionService(CardRegistryService cardRegistryService) {
        this.cardRegistryService = cardRegistryService;
    }

    public int getAllowedFlag(String cardId) {
        return cardRegistryService.isAllowed(cardId) ? 1 : 0;
    }
}
