package rs.aleksa.rfid;

import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class CardRegistryService {

    private final Set<String> allowedCards = new LinkedHashSet<>();

    @PostConstruct
    public void init() {
        try {
            ClassPathResource resource = new ClassPathResource("allowed-cards.txt");
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

                String line;
                while ((line = br.readLine()) != null) {
                    String trimmed = line.trim();
                    if (!trimmed.isEmpty() && !trimmed.startsWith("#")) {
                        allowedCards.add(trimmed);
                    }
                }
            }
        } catch (Exception ex) {
            throw new IllegalStateException("Greška pri učitavanju allowed-cards.txt", ex);
        }
    }

    public boolean isAllowed(String cardId) {
        if (cardId == null) {
            return false;
        }
        return allowedCards.contains(cardId.trim());
    }

    public Set<String> getAllowedCards() {
        return Collections.unmodifiableSet(allowedCards);
    }
}
