package rs.aleksa.rfid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AccessController {

    private final AccessDecisionService accessDecisionService;
    private final CardRegistryService cardRegistryService;

    public AccessController(AccessDecisionService accessDecisionService,
                            CardRegistryService cardRegistryService) {
        this.accessDecisionService = accessDecisionService;
        this.cardRegistryService = cardRegistryService;
    }

    @GetMapping("/test/ping")
    public Map<String, Object> ping() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("ok", true);
        response.put("service", "rfid-render-service");
        return response;
    }

    @GetMapping("/test/allowed-cards")
    public Object allowedCards() {
        return cardRegistryService.getAllowedCards();
    }

    @GetMapping("/healthz")
    public Map<String, Object> healthz() {
        return Map.of("ok", true);
    }

    @PostMapping("/access/check")
    public AccessCheckResponse check(@RequestBody AccessCheckRequest request) {
        if (request == null || request.getCardId() == null || request.getCardId().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cardId is required");
        }

        String cardId = request.getCardId().trim();
        int allowed = accessDecisionService.getAllowedFlag(cardId);

        return new AccessCheckResponse(cardId, allowed);
    }
}
