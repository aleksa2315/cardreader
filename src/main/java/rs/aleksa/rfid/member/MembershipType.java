package rs.aleksa.rfid.member;

import java.time.LocalDate;

public enum MembershipType {
    DAILY,
    WEEKLY,
    HALF_MONTH,
    MONTHLY;

    public LocalDate calculateEndDate(LocalDate startDate) {
        return switch (this) {
            case DAILY -> startDate.plusDays(1);
            case WEEKLY -> startDate.plusWeeks(1);
            case HALF_MONTH -> startDate.plusDays(15);
            case MONTHLY -> startDate.plusMonths(1);
        };
    }
}
