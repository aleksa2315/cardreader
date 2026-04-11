package rs.aleksa.rfid;

public class AccessCheckResponse {

    private String cardId;
    private int allowed;

    public AccessCheckResponse(String cardId, int allowed) {
        this.cardId = cardId;
        this.allowed = allowed;
    }

    public String getCardId() {
        return cardId;
    }

    public int getAllowed() {
        return allowed;
    }
}
